    package com.example.stockkeeper

    import androidx.lifecycle.LiveData
    import androidx.room.*

    @Dao
    interface ProductDao {
        @Query("SELECT * FROM products")
        fun getAll(): LiveData<List<Product>>

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insert(product: Product)

        @Update
        suspend fun update(product: Product)

        @Delete
        suspend fun delete(product: Product)

        @Query("SELECT * FROM products WHERE estado = 'DISCONTINUED'")
        fun getDiscontinued(): LiveData<List<Product>>
    }