package com.example.mywishlistapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mywishlistapp.data.Wish
import com.example.mywishlistapp.data.WishRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WishViewModel(private val wishRepo: WishRepo) : ViewModel() {
  var wishTitleState by mutableStateOf(value = "")
  var wishDescriptionState by mutableStateOf(value = "")

  fun onWishTitleChanged(newString: String) {
    wishTitleState = newString
  }

  fun onWishDescriptionChanged(newString: String) {
    wishDescriptionState = newString
  }

  lateinit var getAllWishes: Flow<List<Wish>>

  init {
    viewModelScope.launch {
      getAllWishes = wishRepo.getAllWish()
    }
  }

  fun addWish(wish: Wish) {
    viewModelScope.launch(context = Dispatchers.IO) {
      wishRepo.addWish(wish)
    }
  }

  fun updateWish(wish: Wish) {
    viewModelScope.launch(context = Dispatchers.IO) {
      wishRepo.updateWish(wish)
    }
  }

  fun getWishById(id: Long): Flow<Wish> {
    return wishRepo.getWishById(id)
  }

  fun deleteWish(wish: Wish) {
    viewModelScope.launch(context = Dispatchers.IO) {
      wishRepo.deleteWish(wish)
    }
  }
}
