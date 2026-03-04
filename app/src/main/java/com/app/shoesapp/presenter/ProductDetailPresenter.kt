package com.app.shoesapp.presenter

import com.app.shoesapp.model.CartRepository
import com.app.shoesapp.model.Item

class ProductDetailPresenter(private val cartRepository: CartRepository) : ProductDetailContract.Presenter {

    private var view: ProductDetailContract.View? = null

    override fun attachView(view: ProductDetailContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun loadProductDetails(item: Item) {
        view?.showProductDetails(item)
    }

    override fun addToCart(item: Item) {
        try {
            cartRepository.addToCart(item)
            view?.showAddedToCartSuccess()
        } catch (e: Exception) {
            view?.showError("Error al agregar al carrito: ${e.message}")
        }
    }
}