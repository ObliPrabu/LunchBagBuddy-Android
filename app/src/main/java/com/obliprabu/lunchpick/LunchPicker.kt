package com.obliprabu.lunchpick

data class Food(
    val id: String,
    val name: String,
    val group: String,
    val allergens: Set<String>,
    val kind: String,
    val emoji: String,
    /** About how much one kid needs; empty for foods the admin added. */
    val amount: String = "",
) {
    val hasGluten get() = "Gluten" in allergens

    /** What to call it. Gluten-free families see which things to buy specially. */
    fun label(glutenFree: Boolean) = if (glutenFree && hasGluten) "Gluten-free ${name.lowercase()}" else name
}

/** [effort]: 1 no cooking, 2 quick, 3 takes a while. */
data class Dish(val name: String, val needs: List<String>, val meals: Set<String>, val how: String, val effort: Int = 2)

enum class Diet(val title: String, val detail: String, val excluded: Set<String>) {
    EVERYTHING("Eats everything", "No food groups left out", emptySet()),
    VEGETARIAN("Vegetarian", "No meat or fish", setOf("meat", "fish")),
    VEGAN("Vegan", "No meat, fish, dairy or eggs", setOf("meat", "fish", "animal")),
}

enum class Meal(val id: String, val title: String) {
    BREAKFAST("breakfast", "Breakfast"),
    LUNCH("lunch", "Lunch"),
    SNACK("snack", "Snack"),
    DINNER("dinner", "Dinner"),
}

/** What this child must not be given. */
data class Rules(
    val diet: Diet = Diet.EVERYTHING,
    val blockedFoods: Set<String> = emptySet(),
    val blockedAllergens: Set<String> = emptySet(),
)

/** The instructions, one sentence to a step. */
val Dish.steps: List<String> get() = how.split(Regex("(?<=[.!?])\\s+")).map { it.trim() }.filter { it.isNotEmpty() }

/** A dish idea, plus the foods it needs that weren't picked. */
data class Idea(val dish: Dish, val missing: List<String>)

/**
 * The deciding part of the app, kept free of Android code so it can be unit
 * tested. iOS has the same rules in LunchPicker.swift - change both together.
 * Gluten-free is not a filter: every food with gluten has a gluten-free version
 * in shops, so the screens relabel those foods instead (see [Food.label]).
 */
object LunchPicker {
    const val MAX_MISSING = 2

    fun unsafeFoods(rules: Rules): Set<String> =
        Catalog.foods
            .filter {
                it.id in rules.blockedFoods || it.kind in rules.diet.excluded ||
                    it.allergens.any(rules.blockedAllergens::contains)
            }
            .map { it.id }
            .toSet()

    fun isSafe(dish: Dish, rules: Rules) = dish.needs.none(unsafeFoods(rules)::contains)

    /**
     * Another dish to make when [missing] foods turn out not to be at home: the
     * best one that needs none of them, or null if there isn't one.
     */
    fun another(current: Dish, missing: Set<String>, meal: Meal, have: Set<String>, rules: Rules, maxEffort: Int): Dish? =
        ideas(meal, have - missing, rules.copy(blockedFoods = rules.blockedFoods + missing), maxEffort)
            .firstOrNull { it.dish.name != current.name }
            ?.dish

    /**
     * Dishes for this meal that use at least one picked food, need at most
     * [MAX_MISSING] others, and contain nothing unsafe. The ones needing the
     * least extra shopping come first.
     */
    fun ideas(meal: Meal, picked: Set<String>, rules: Rules, maxEffort: Int = 3): List<Idea> {
        val unsafe = unsafeFoods(rules)
        val safePicked = picked - unsafe
        return Catalog.dishes
            .filter { meal.id in it.meals && it.effort <= maxEffort && it.needs.none(unsafe::contains) && it.needs.any(safePicked::contains) }
            .map { dish -> Idea(dish, dish.needs.filterNot(safePicked::contains)) }
            .filter { it.missing.size <= MAX_MISSING }
            .sortedWith(
                compareBy<Idea> { it.missing.size }
                    .thenByDescending { it.dish.needs.size - it.missing.size }
                    .thenBy { it.dish.name },
            )
    }
}
