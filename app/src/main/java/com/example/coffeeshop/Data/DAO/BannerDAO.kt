package com.example.coffeeshop.Data.DAO

import androidx.room.*
import com.example.coffeeshop.Data.Entity.BannerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BannerDAO {
    
    @Query("SELECT * FROM banners ORDER BY id ASC")
    fun getAllBanners(): Flow<List<BannerEntity>>
    
    @Query("SELECT * FROM banners LIMIT 1")
    fun getFirstBanner(): Flow<BannerEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBanner(banner: BannerEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBanners(banners: List<BannerEntity>)
    
    @Update
    suspend fun updateBanner(banner: BannerEntity)
    
    @Delete
    suspend fun deleteBanner(banner: BannerEntity)
    
    @Query("DELETE FROM banners")
    suspend fun deleteAllBanners()
}

