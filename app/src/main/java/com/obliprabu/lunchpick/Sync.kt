package com.obliprabu.lunchpick

import android.content.Context
import android.content.SharedPreferences
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

/**
 * Keeps a signed-in family's kids and choices the same on every device, in
 * profiles/{uid}, which only that account can read. The newest save wins. iOS
 * does the same in Sync.swift.
 */
object Sync {
    private var listener: ListenerRegistration? = null
    private var watcher: SharedPreferences.OnSharedPreferenceChangeListener? = null
    private val later = Handler(Looper.getMainLooper())
    private var save: Runnable? = null

    fun start(context: Context, store: Store, changed: () -> Unit) {
        stop(store)
        if (FirebaseApp.getApps(context).isEmpty()) return
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val device = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID) ?: "android"
        val doc = FirebaseFirestore.getInstance().collection("profiles").document(uid)
        // What the account already holds, as far as this device knows. Null until it has answered.
        var known: Map<String, Any>? = null

        listener = doc.addSnapshotListener { found, _ ->
            if (found == null || found.metadata.hasPendingWrites()) return@addSnapshotListener
            val previous = store.prefs.getString("syncedUid", null)
            if (found.exists()) {
                if (found.getString("device") != device || previous != uid) {
                    val before = store.export()
                    @Suppress("UNCHECKED_CAST")
                    store.restore(found.get("data") as? Map<String, Any?> ?: emptyMap())
                    known = store.export()
                    store.prefs.edit().putString("syncedUid", uid).apply()
                    if (known != before) changed()
                } else if (known == null) {
                    known = store.export()
                }
            } else if (!found.metadata.isFromCache) {
                // A new account: give it this device's family, unless that family is someone else's.
                if (previous != null && previous != uid) {
                    store.forget()
                    changed()
                }
                known = store.export()
                write(doc, device, known!!)
                store.prefs.edit().putString("syncedUid", uid).apply()
            }
        }

        watcher = SharedPreferences.OnSharedPreferenceChangeListener { _, _ ->
            save?.let(later::removeCallbacks)
            save = Runnable {
                val now = store.export()
                if (known != null && now != known) {
                    known = now
                    write(doc, device, now)
                }
            }.also { later.postDelayed(it, 800) }
        }
        store.prefs.registerOnSharedPreferenceChangeListener(watcher)
    }

    private fun write(doc: DocumentReference, device: String, data: Map<String, Any>) {
        doc.set(mapOf("device" to device, "data" to data))
    }

    fun stop(store: Store) {
        listener?.remove()
        listener = null
        watcher?.let(store.prefs::unregisterOnSharedPreferenceChangeListener)
        watcher = null
        save?.let(later::removeCallbacks)
    }
}
