package com.app.shoesapp.presenter

import com.app.shoesapp.model.CartRepository
import com.app.shoesapp.model.Item

class CartPresenter(private val cartRepository: CartRepository) : CartContract.Presenter {

    private var view: CartContract.View? = null

    override fun attachView(view: CartContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun loadCartItems() {
        try {
            val items = cartRepository.getCartItems()
            if (items.isEmpty()) {
                view?.showEmptyCart()
            } else {
                view?.showCartItems(items)
            }
            getCartTotal()
        } catch (e: Exception) {
            view?.showError("Error al cargar el carrito: ${e.message}")
        }
    }

    override fun removeFromCart(item: Item) {
        try {
            cartRepository.removeFromCart(item)
            loadCartItems()
            view?.updateCartView()
        } catch (e: Exception) {
            view?.showError("Error al eliminar el producto: ${e.message}")
        }
    }

    override fun clearCart() {
        try {
            cartRepository.clearCart()
            view?.showEmptyCart()
            view?.showTotal(0.0)
            view?.updateCartView()
        } catch (e: Exception) {
            view?.showError("Error al vaciar el carrito: ${e.message}")
        }
    }

    override fun getCartTotal() {
        val total = cartRepository.getCartTotal()
        view?.showTotal(total)
    }
}