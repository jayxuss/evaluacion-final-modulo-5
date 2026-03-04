package com.app.shoesapp.presenter

import com.app.shoesapp.model.Item
import com.app.shoesapp.model.ProductRepository

class ProductPresenter : ProductContract.Presenter {
    private var view: ProductContract.View? = null
    private val productRepository = ProductRepository

    override fun attachView(view: ProductContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun loadProducts() {
        try {
            val products = productRepository.returnShoeList()
            view?.showProducts(products)
        } catch (e: Exception) {
            view?.showError("Error al cargar los productos: ${e.message}")
        }
    }

    override fun onProductClicked(item: Item) {
        view?.navigateToProductDetail(item)
    }
}