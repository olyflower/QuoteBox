package com.example.quotebox.db

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromCategoriesList(categories: List<String>?): String? {
        if (categories == null) {
            return null
        }
        return gson.toJson(categories)
    }

    @TypeConverter
    fun toCategoriesList(categoriesString: String?): List<String>? {
        if (categoriesString == null) {
            return null
        }
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(categoriesString, listType)
    }
}