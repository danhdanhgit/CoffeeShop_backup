package com.example.coffeeshop.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.coffeeshop.Domain.BannerModel

@Entity(tableName = "banners")
data class BannerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val url: String = ""
) {
    fun toDomain(): BannerModel = BannerModel(url = url)
}

fun BannerModel.toEntity(): BannerEntity = BannerEntity(url = url)

