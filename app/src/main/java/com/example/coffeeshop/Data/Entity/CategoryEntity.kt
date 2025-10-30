package com.example.coffeeshop.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.coffeeshop.Domain.CategoryModel

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey
    val id: Int = 0,
    val title: String = ""
) {
    fun toDomain(): CategoryModel = CategoryModel(title = title, id = id)
}

fun CategoryModel.toEntity(): CategoryEntity = CategoryEntity(id = id, title = title)

