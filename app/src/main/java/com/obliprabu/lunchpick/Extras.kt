package com.obliprabu.lunchpick

import android.media.RingtoneManager
import android.os.SystemClock
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.view.WindowManager
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

// Kids, ratings, the week plan, the shopping list and recipe timers.

private fun MainActivity.confirm(message: String, yes: String, action: () -> Unit) {
    AlertDialog.Builder(this).setMessage(message).setNegativeButton("Cancel", null)
        .setPositiveButton(yes) { _, _ -> action() }.show()
}

private fun MainActivity.askName(title: String, current: String, save: (String) -> Unit) {
    val box = TextInputLayout(this).apply {
        hint = "Kid's first name"
        setPadding(dp(24), dp(8), dp(24), 0)
    }
    val input = TextInputEditText(box.context).apply { setText(current) }
    box.addView(input)
    AlertDialog.Builder(this).setTitle(title).setView(box).setNegativeButton("Cancel", null)
        .setPositiveButton("Save") { _, _ ->
            input.text.toString().trim().take(20).takeIf { it.isNotEmpty() }?.let(save)
        }
        .show()
}

/** Whose answers are showing. Only appears once there is more than one kid. */
fun MainActivity.kidPicker(page: LinearLayout) {
    if (store.kids.size < 2) return
    page.add(chips(store.kids.map { it.toString() to "🧒 ${store.name(it)}" }, setOf(store.kid.toString())) {
        store.kid = it.toInt()
        shown = null
        render()
    }, 8)
}

fun MainActivity.kidsCard(page: LinearLayout) {
    page.add(card {
        addView(text("Kids", 24f, bold = true))
        add(text("Each kid has their own diet, allergies and favorites.", 17f, color = R.color.ink_soft), 4)
        kidPicker(this)
        val id = store.kid
        add(plainButton("Rename ${store.name(id)}") {
            askName("Rename", store.name(id)) { store.rename(id, it); render() }
        }, 8, WRAP_CONTENT)
        add(plainButton("Add a kid") {
            askName("Add a kid", "") {
                store.addKid(it)
                shown = null
                render()
                toast("Now set $it's diet and allergies below.")
            }
        }, 4, WRAP_CONTENT)
        if (store.kids.size > 1) {
            add(plainButton("Remove ${store.name(id)}") {
                confirm("Remove ${store.name(id)} and everything saved for them?", "Remove") {
                    store.removeKid(id)
                    shown = null
                    render()
                }
            }, 4, WRAP_CONTENT)
        }
    }, 12)
}

/** The buttons under a dish for rating it, planning it and shopping for it. */
fun MainActivity.dishExtras(card: LinearLayout, dish: Dish, missing: List<String>?) = card.run {
    val rating = store.rating(dish.name)
    add(text("Did ${store.name(store.kid)} like it?", 15f, color = R.color.ink_soft), 10)
    add(chips(listOf("yes" to "👍 Liked it", "no" to "👎 Didn't"), setOfNotNull(rating?.let { if (it) "yes" else "no" })) {
        store.rate(dish.name, it == "yes")
        render()
    }, 2)
    if (Meal.LUNCH.id in dish.meals) {
        add(plainButton("Add to my week") {
            AlertDialog.Builder(context).setTitle("Which day?")
                .setItems(LunchPicker.DAYS.toTypedArray()) { _, day ->
                    store.plan(LunchPicker.DAYS[day], dish.name)
                    toast("Planned for ${LunchPicker.DAYS[day]}.")
                }
                .show()
        }, 6, WRAP_CONTENT)
    }
    if (!missing.isNullOrEmpty()) {
        add(plainButton("Add missing to shopping list") {
            store.put("shopping", store.set("shopping") + missing)
            store.put("bought", store.set("bought") - missing.toSet())
            toast("Added to your shopping list.")
        }, 6, WRAP_CONTENT)
    }
}

fun MainActivity.askIfTheyLikedIt(dish: Dish) {
    AlertDialog.Builder(this)
        .setTitle("Did ${store.name(store.kid)} like it?")
        .setPositiveButton("👍 Yes") { _, _ -> if (store.rating(dish.name) != true) store.rate(dish.name, true) }
        .setNegativeButton("👎 No") { _, _ -> if (store.rating(dish.name) != false) store.rate(dish.name, false) }
        .setNeutralButton("Not sure yet", null)
        .show()
}

fun MainActivity.weekScreen(page: LinearLayout) {
    page.add(text("This week", 34f, bold = true))
    kidPicker(page)
    page.add(text("School lunches, Monday to Friday.", 17f, color = R.color.ink_soft), 4)
    page.add(primaryButton("Fill my week") {
        val fill = {
            val week = LunchPicker.planWeek(store.rules, store.set("usual"), store.set("liked"), store.set("disliked"))
            LunchPicker.DAYS.forEachIndexed { i, day -> store.plan(day, week.getOrNull(i)?.name) }
            render()
        }
        if (LunchPicker.DAYS.all { store.planned(it) == null }) fill()
        else confirm("Replace the whole week with new ideas?", "Replace", fill)
    }, 12)
    val needed = mutableSetOf<String>()
    for (day in LunchPicker.DAYS) {
        val dish = Catalog.dishes.firstOrNull { it.name == store.planned(day) }
        val safe = dish != null && LunchPicker.isSafe(dish, store.rules)
        if (safe) needed.addAll(dish!!.needs)
        page.add(card {
            addView(text(day, 15f, bold = true, color = R.color.brand))
            add(
                text(
                    when {
                        dish == null -> "Nothing planned"
                        !safe -> "⚠ ${dish.name} doesn't fit this profile anymore"
                        else -> dish.name
                    },
                    20f,
                    bold = dish != null,
                ),
                4,
            )
            if (safe) {
                add(plainButton("See the recipe") {
                    cooking = dish!!.name
                    ticked.clear()
                    returnTo = scroll?.scrollY ?: 0
                    render(toTop = true)
                }, 8, WRAP_CONTENT)
            }
            add(plainButton("Choose") {
                val choices = Catalog.dishes
                    .filter { Meal.LUNCH.id in it.meals && LunchPicker.isSafe(it, store.rules) }
                    .sortedWith(compareBy<Dish> { it.name in store.set("disliked") }.thenBy { it.name })
                AlertDialog.Builder(context).setTitle(day)
                    .setItems(choices.map { it.name }.toTypedArray()) { _, i ->
                        store.plan(day, choices[i].name)
                        render()
                    }
                    .show()
            }, 4, WRAP_CONTENT)
            if (dish != null) {
                add(plainButton("Remove") { store.plan(day, null); render() }, 4, WRAP_CONTENT)
            }
        }, 10)
    }
    if (needed.isNotEmpty()) {
        page.add(primaryButton("Add this week's food to shopping list") {
            store.put("shopping", store.set("shopping") + needed)
            store.put("bought", store.set("bought") - needed)
            toast("Added. Tick off what you already have.")
        }, 16)
    }
}

fun MainActivity.shoppingScreen(page: LinearLayout) {
    page.add(text("Shopping list", 34f, bold = true))
    val list = store.set("shopping")
    val bought = store.set("bought")
    page.add(primaryButton("Add foods") {
        val foods = Catalog.foods.filter { it.id !in list }
        val chosen = BooleanArray(foods.size)
        AlertDialog.Builder(this).setTitle("Add to the list")
            .setMultiChoiceItems(foods.map { "${it.emoji} ${it.name}" }.toTypedArray(), chosen) { _, i, on -> chosen[i] = on }
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Add") { _, _ ->
                store.put("shopping", list + foods.filterIndexed { i, _ -> chosen[i] }.map { it.id })
                render()
            }
            .show()
    }, 12)
    if (list.isEmpty()) {
        page.add(text("Nothing to buy. Add foods here, or from a dish or your week.", 17f, color = R.color.ink_soft), 12)
        return
    }
    page.add(card {
        for (food in Catalog.foods.filter { it.id in list }) {
            add(MaterialCheckBox(context).apply {
                text = "${food.emoji} ${food.label(store.glutenFree)}"
                textSize = 19f
                isChecked = food.id in bought
                alpha = if (food.id in bought) 0.5f else 1f
                setPadding(dp(8), dp(10), 0, dp(10))
                setOnCheckedChangeListener { _, _ -> store.toggle("bought", food.id); render() }
            }, 2)
        }
    }, 12)
    if (list.any { it in bought }) {
        page.add(plainButton("Clear ticked items") {
            store.put("shopping", list - bought)
            store.put("bought", emptySet())
            render()
        }, 12)
    }
}

// ---- timers ----

private fun timerLabel(millisLeft: Long): String {
    val seconds = (millisLeft + 999) / 1000
    return "⏱ %d:%02d  (tap to stop)".format(seconds / 60, seconds % 60)
}

/** A button under a step that names a time. One timer runs at a time, while the recipe is open. */
fun MainActivity.timerButton(into: LinearLayout, key: String, minutes: Int) {
    val idle = "⏱ Start $minutes min timer"
    lateinit var button: MaterialButton
    val tick = object : Runnable {
        override fun run() {
            if (timerKey != key || !button.isAttachedToWindow) return
            val left = timerEndsAt - SystemClock.elapsedRealtime()
            if (left > 0) {
                button.text = timerLabel(left)
                button.postDelayed(this, 250)
                return
            }
            stopTimer()
            button.text = idle
            RingtoneManager.getRingtone(this@timerButton, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))?.play()
            AlertDialog.Builder(this@timerButton).setTitle("Time's up!").setPositiveButton("OK", null).show()
        }
    }
    button = plainButton(idle) {
        if (timerKey == key) {
            stopTimer()
            button.text = idle
        } else {
            timerKey = key
            timerEndsAt = SystemClock.elapsedRealtime() + minutes * 60_000L
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            button.post(tick)
        }
    }
    into.add(button, 2, WRAP_CONTENT)
    // Carry on counting if the screen was redrawn while this timer was running.
    if (timerKey == key) button.post(tick)
}

fun MainActivity.stopTimer() {
    timerKey = null
    window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
}
