package com.obliprabu.lunchpick

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

/** Everything the app remembers, kept on this phone only. */
class Store(context: Context) {
    private val prefs = context.getSharedPreferences("lunchpick", Context.MODE_PRIVATE)

    /** True once someone has signed in or chosen to continue without an account. */
    var entered: Boolean
        get() = prefs.getBoolean("entered", false)
        set(value) = prefs.edit().putBoolean("entered", value).apply()

    var setUp: Boolean
        get() = prefs.getBoolean("setUp", false)
        set(value) = prefs.edit().putBoolean("setUp", value).apply()

    var diet: Diet
        get() = Diet.entries.firstOrNull { it.name == prefs.getString("diet", null) } ?: Diet.EVERYTHING
        set(value) = prefs.edit().putString("diet", value.name).apply()

    var glutenFree: Boolean
        get() = prefs.getBoolean("glutenFree", false)
        set(value) = prefs.edit().putBoolean("glutenFree", value).apply()

    /** An AppCompatDelegate night mode; "follow the phone" until someone chooses. */
    var theme: Int
        get() = prefs.getInt("theme", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        set(value) = prefs.edit().putInt("theme", value).apply()

    /** The hardest dish wanted today: 1 when tired, 3 when happy to cook. */
    var effort: Int
        get() = prefs.getInt("effort", 3)
        set(value) = prefs.edit().putInt("effort", value).apply()

    var cuisine: Cuisine
        get() = Cuisine.entries.firstOrNull { it.name == prefs.getString("cuisine", null) } ?: Cuisine.ANY
        set(value) = prefs.edit().putString("cuisine", value.name).apply()

    var meal: Meal
        get() = Meal.entries.firstOrNull { it.name == prefs.getString("meal", null) } ?: Meal.LUNCH
        set(value) = prefs.edit().putString("meal", value.name).apply()

    fun set(key: String): Set<String> = prefs.getStringSet(key, emptySet()).orEmpty().toSet()

    fun toggle(key: String, id: String) {
        val values = set(key).toMutableSet()
        if (!values.remove(id)) values.add(id)
        prefs.edit().putStringSet(key, values).apply()
    }

    val rules get() = Rules(diet, set("blockedFoods"), set("blockedAllergens"))
}
