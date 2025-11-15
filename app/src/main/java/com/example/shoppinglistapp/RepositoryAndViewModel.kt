package com.example.shoppinglistapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ShoppingRepository(private val dao: ShoppingDao) {
    val allItems = dao.getAllItems()
    val importantItems = dao.getImportantItems()
    suspend fun insert(item: ShoppingItem) = dao.insertItem(item)
    suspend fun update(item: ShoppingItem) = dao.updateItem(item)
}

class ShoppingViewModel(app: Application) : AndroidViewModel(app) {
    private val repo: ShoppingRepository
    val allItems: LiveData<List<ShoppingItem>>
    val importantItems: LiveData<List<ShoppingItem>>

    init {
        val dao = ShoppingDatabase.getDatabase(app).dao()
        repo = ShoppingRepository(dao)
        allItems = repo.allItems.asLiveData()
        importantItems = repo.importantItems.asLiveData()
    }

    fun addItem(name: String, date: String) = viewModelScope.launch {
        repo.insert(ShoppingItem(name = name, date = date))
    }

    fun toggleImportant(item: ShoppingItem) = viewModelScope.launch {
        repo.update(item.copy(important = !item.important))
    }
}
