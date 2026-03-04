package com.app.shoesapp.presenter

import com.app.shoesapp.model.Item

interface ProductDetailContract {
    interface View {
        fun showProductDetails(item: Item)
        fun showAddedToCartSuccess()
        fun showError(message: String)
        fun navigateBack()
    }

    interface Presenter {
        fun loadProductDetails(item: Item)
        fun addToCart(item: Item)
        fun attachView(view: View)
        fun detachView()
    }
}