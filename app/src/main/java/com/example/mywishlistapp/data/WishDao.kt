package com.example.mywishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WishDao {
  @Insert(onConflict = OnConflictStrategy.IGNORE)
  abstract suspend fun addWish(wishEntity: Wish)

  @Update
  abstract suspend fun updateWish(wishEntity: Wish)

  @Delete
  abstract suspend fun deleteWish(wishEntity: Wish)

  @Query("SELECT * FROM `wish-table` WHERE id = :id ORDER BY `wish-title` ASC")
  abstract fun getWishById(id: Long): Flow<Wish>

  @Query("SELECT * FROM `wish-table` ORDER BY `wish-title` ASC")
  abstract fun getAllWishes(): Flow<List<Wish>>
}
