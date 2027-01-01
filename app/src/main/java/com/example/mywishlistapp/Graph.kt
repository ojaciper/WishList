package com.example.mywishlistapp

import android.content.Context
import androidx.room.Room
import com.example.mywishlistapp.data.WishDataBase
import com.example.mywishlistapp.data.WishRepo

object Graph {
  lateinit var database: WishDataBase

  val wishRepository by lazy {
    WishRepo(wishDao = database.wishDao())
  }

  fun provide(context: Context) {
    database =
        Room.databaseBuilder(
                context,
                WishDataBase::class.java,
                "wishlist.db",
            )
            .build()
  }
}
