package com.example.quotebox.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes_table")
data class Quote(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val quote: String,
    val author: String,
    val work: String? = null,
    val categories: List<String>? = null
)

//package com.example.quotebox.model
//
//data class Quote(
//    val quote: String,
//    val author: String,
//    val work: String? = null,
//    val categories: List<String>? = null
//)