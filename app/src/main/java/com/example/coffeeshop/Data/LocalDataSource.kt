package com.example.coffeeshop.Data

import android.content.Context
import com.example.coffeeshop.Data.DAO.*
import com.example.coffeeshop.Data.Database.AppDatabase
import com.example.coffeeshop.Data.Entity.*
import com.example.coffeeshop.Domain.BannerModel
import com.example.coffeeshop.Domain.CategoryModel
import com.example.coffeeshop.Domain.ItemsModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class LocalDataSource(context: Context) {
    
    private val database = AppDatabase.getDatabase(context)
    
    private val bannerDAO: BannerDAO = database.bannerDAO()
    private val categoryDAO: CategoryDAO = database.categoryDAO()
    private val productDAO: ProductDAO = database.productDAO()
    
    // Banner
    suspend fun saveBanners(banners: List<BannerModel>) {
        withContext(Dispatchers.IO) {
            bannerDAO.deleteAllBanners()
            val entities = banners.map { it.toEntity() }
            bannerDAO.insertBanners(entities)
        }
    }
    
    fun getBanners(): Flow<List<BannerModel>> {
        return bannerDAO.getAllBanners().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun getAllBannersOnce(): List<BannerModel> = withContext(Dispatchers.IO) {
        bannerDAO.getAllBanners().map { entities ->
            entities.map { entity -> entity.toDomain() }
        }.firstOrNull() ?: emptyList()
    }
    
    // Category
    suspend fun saveCategories(categories: List<CategoryModel>) {
        withContext(Dispatchers.IO) {
            categoryDAO.deleteAllCategories()
            val entities = categories.map { it.toEntity() }
            categoryDAO.insertCategories(entities)
        }
    }
    
    fun getCategories(): Flow<List<CategoryModel>> {
        return categoryDAO.getAllCategories().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun getAllCategoriesOnce(): List<CategoryModel> = withContext(Dispatchers.IO) {
        categoryDAO.getAllCategories().map { entities ->
            entities.map { entity -> entity.toDomain() }
        }.firstOrNull() ?: emptyList()
    }
    
    // Popular Products
    suspend fun savePopularProducts(products: List<ItemsModel>, categoryId: String = "") {
        withContext(Dispatchers.IO) {
            products.forEach { product ->
                val entity = product.toEntity(
                    id = product.hashCode().toString(),
                    categoryId = categoryId,
                    isPopular = true
                )
                productDAO.insertProduct(entity)
            }
        }
    }
    
    fun getPopularProducts(): Flow<List<ItemsModel>> {
        return productDAO.getPopularProducts().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun getAllPopularProductsOnce(): List<ItemsModel> = withContext(Dispatchers.IO) {
        productDAO.getPopularProducts().map { entities ->
            entities.map { entity -> entity.toDomain() }
        }.firstOrNull() ?: emptyList()
    }
    
    // Products by Category
    suspend fun saveProductsByCategory(products: List<ItemsModel>, categoryId: String) {
        withContext(Dispatchers.IO) {
            productDAO.deleteProductsByCategory(categoryId)
            products.forEach { product ->
                val entity = product.toEntity(
                    id = product.hashCode().toString(),
                    categoryId = categoryId,
                    isPopular = false
                )
                productDAO.insertProduct(entity)
            }
        }
    }
    
    fun getProductsByCategory(categoryId: String): Flow<List<ItemsModel>> {
        return productDAO.getProductsByCategory(categoryId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun getAllProductsByCategoryOnce(categoryId: String): List<ItemsModel> = withContext(Dispatchers.IO) {
        productDAO.getProductsByCategory(categoryId).map { entities ->
            entities.map { entity -> entity.toDomain() }
        }.firstOrNull() ?: emptyList()
    }
}

