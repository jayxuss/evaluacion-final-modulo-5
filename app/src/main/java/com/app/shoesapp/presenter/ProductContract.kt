package com.app.shoesapp.presenter

import com.app.shoesapp.model.Item

interface ProductContract {
    interface View {
        fun showProducts(products: List<Item>)
        fun showError(message: String)
        fun navigateToProductDetail(item: Item)
    }

    interface Presenter {
        fun loadProducts()
        fun onProductClicked(item: Item)
        fun attachView(view: View)
        fun detachView()
    }
}