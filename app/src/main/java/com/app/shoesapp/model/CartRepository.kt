package com.app.shoesapp.model

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class CartRepository(context: Context) {
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences(
        CART_PREFS,
        Context.MODE_PRIVATE
    )
    private val gson = Gson()

    companion object {
        private const val CART_PREFS = "cart_preferences"
        private const val CART_ITEMS_KEY = "cart_items"
    }

    fun addToCart(item: Item) {
        val cartItems = getCartItems().toMutableList()
        cartItems.add(item)
        saveCartItems(cartItems)
    }

    fun removeFromCart(item: Item) {
        val cartItems = getCartItems().toMutableList()
        cartItems.remove(item)
        saveCartItems(cartItems)
    }

    fun clearCart() {
        sharedPreferences.edit().remove(CART_ITEMS_KEY).apply()
    }

    fun getCartItems(): List<Item> {
        val json = sharedPreferences.getString(CART_ITEMS_KEY, null)
        return if (json != null) {
            val type = object : TypeToken<List<Item>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } else {
            emptyList()
        }
    }

    fun getCartTotal(): Double {
        return getCartItems().sumOf { it.precio }
    }

    private fun saveCartItems(items: List<Item>) {
        val json = gson.toJson(items)
        sharedPreferences.edit().putString(CART_ITEMS_KEY, json).apply()
    }
}