package com.app.shoesapp.presenter

import com.app.shoesapp.model.Item

interface CartContract {
    interface View {
        fun showCartItems(items: List<Item>)
        fun showTotal(total: Double)
        fun showEmptyCart()
        fun showError(message: String)
        fun updateCartView()
    }

    interface Presenter {
        fun loadCartItems()
        fun removeFromCart(item: Item)
        fun clearCart()
        fun getCartTotal()
        fun attachView(view: View)
        fun detachView()
    }
}