package com.devqube.drinktracker.update

import android.content.Context
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

/** Nowa wersja znaleziona w tle, gdy aplikacja jest zamknięta. Samo sprawdzanie robi [AppUpdater]. */
object UpdateNotice {
    private const val EVERY_MS = 6L * 60 * 60 * 1000

    /** Wersja, o której trzeba powiadomić, albo null. Pyta najwyżej co 6 h i zwraca każdą wersję raz. */
    suspend fun newVersion(context: Context): String? {
        val prefs = context.getSharedPreferences("drinktracker_update", Context.MODE_PRIVATE)
        val now = System.currentTimeMillis()
        if (now - prefs.getLong("checked_at", 0L) in 0 until EVERY_MS) return null
        val state = withTimeoutOrNull(60_000) { check(context) } ?: return null
        if (state.phase == AppUpdater.Phase.FAILED) return null
        prefs.edit().putLong("checked_at", now).apply()
        val version = state.release?.version ?: return null
        if (version == prefs.getString("notified", "")) return null
        prefs.edit().putString("notified", version).apply()
        return version
    }

    private suspend fun check(context: Context): AppUpdater.State = withContext(Dispatchers.Main) {
        val result = CompletableDeferred<AppUpdater.State>()
        AppUpdater.check(context)
        val listener = AppUpdater.Listener { if (!it.working()) result.complete(it) }
        AppUpdater.listen(listener)
        try { result.await() } finally { AppUpdater.unlisten(listener) }
    }
}
