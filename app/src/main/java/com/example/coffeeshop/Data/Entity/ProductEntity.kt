package com.example.coffeeshop.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.coffeeshop.Domain.ItemsModel

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val picUrl: String = "", // Serialize ArrayList<String> to JSON string
    val price: Double = 0.0,
    val rating: Double = 0.0,
    val numberInCart: Int = 0,
    val extra: String = "",
    val categoryId: String = "",
    val isPopular: Boolean = false
) {
    fun toDomain(): ItemsModel = ItemsModel(
        title = title,
        description = description,
        picUrl = if (picUrl.isNotEmpty()) {
            // Simple deserialization - in production use Gson/Moshi
            picUrl.split("||").let { list ->
                ArrayList(list)
            }
        } else ArrayList(),
        price = price,
        rating = rating,
        numberInCart = numberInCart,
        extra = extra
    )
}

fun ItemsModel.toEntity(id: String, categoryId: String = "", isPopular: Boolean = false): ProductEntity {
    return ProductEntity(
        id = id,
        title = title,
        description = description,
        picUrl = picUrl.joinToString("||"), // Simple serialization
        price = price,
        rating = rating,
        numberInCart = numberInCart,
        extra = extra,
        categoryId = categoryId,
        isPopular = isPopular
    )
}

