package com.example.coffeeshop.Data.Database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.coffeeshop.Data.DAO.BannerDAO
import com.example.coffeeshop.Data.DAO.CategoryDAO
import com.example.coffeeshop.Data.DAO.ProductDAO
import com.example.coffeeshop.Data.Entity.BannerEntity
import com.example.coffeeshop.Data.Entity.CategoryEntity
import com.example.coffeeshop.Data.Entity.ProductEntity

@Database(
    entities = [BannerEntity::class, CategoryEntity::class, ProductEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun bannerDAO(): BannerDAO
    abstract fun categoryDAO(): CategoryDAO
    abstract fun productDAO(): ProductDAO
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "coffeeshop_database"
                )
                    .fallbackToDestructiveMigration() // Delete DB on version change
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

