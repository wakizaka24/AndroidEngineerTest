package com.example.userdirectory.data.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Persists the set of favorite user ids in SharedPreferences.
 */
@Singleton
class FavoritesStore @Inject constructor(
    @ApplicationContext context: Context,
) {
    private val prefs = context.getSharedPreferences("favorites", Context.MODE_PRIVATE)

    fun getFavoriteIds(): Set<Int> {
        val stored = prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
        return stored.mapNotNull { it.toIntOrNull() }.toSet()
    }

    @Synchronized
    fun toggle(userId: Int) {
        val current = prefs.getStringSet(KEY_FAVORITES, emptySet()).orEmpty().toMutableSet()
        if (current.contains(userId.toString())) {
            current.remove(userId.toString())
        } else {
            current.add(userId.toString())
        }
        prefs.edit().putStringSet(KEY_FAVORITES, current).apply()
    }

    fun isFavorite(userId: Int): Boolean {
        val current = prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
        return current.contains(userId.toString())
    }

    companion object {
        private const val KEY_FAVORITES = "favorite_user_ids"
    }
}
