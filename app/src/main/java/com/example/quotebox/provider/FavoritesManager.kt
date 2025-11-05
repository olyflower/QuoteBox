package com.example.quotebox.provider

import android.content.Context
import android.content.SharedPreferences
import com.example.quotebox.model.Quote
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.core.content.edit

object FavoritesManager {

    private const val PREFS_NAME = "favorites_prefs"
    private const val KEY_FAVORITES = "favorites_json"

    private lateinit var prefs: SharedPreferences
    private val gson = Gson()


    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun getFavorites(): List<Quote> {
        val json = prefs.getString(KEY_FAVORITES, null) ?: return emptyList()
        val type = object : TypeToken<List<Quote>>() {}.type
        return try {
            gson.fromJson(json, type) ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun addFavorite(quote: Quote): Boolean {
        val list = getFavorites().toMutableList()
        if (list.any { it.quote == quote.quote && it.author == quote.author }) return false
        list.add(quote)
        saveList(list)
        return true
    }

    fun removeFavorite(quote: Quote): Boolean {
        val list = getFavorites().toMutableList()
        val removed = list.removeAll { it.quote == quote.quote && it.author == quote.author }
        if (removed) saveList(list)
        return removed
    }

    private fun saveList(list: List<Quote>) {
        val json = gson.toJson(list)
        prefs.edit { putString(KEY_FAVORITES, json) }
    }
}
