package com.app.shoesapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.shoesapp.R
import com.app.shoesapp.adapter.CartAdapter
import com.app.shoesapp.model.CartRepository
import com.app.shoesapp.presenter.CartContract
import com.app.shoesapp.presenter.CartPresenter
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.app.shoesapp.model.Item

class CartFragment : Fragment(), CartContract.View {

    private lateinit var recyclerViewCart: RecyclerView
    private lateinit var cartAdapter: CartAdapter
    private lateinit var tvTotal: TextView
    private lateinit var tvEmptyCart: TextView
    private lateinit var btnClearCart: Button
    private lateinit var presenter: CartContract.Presenter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cartRepository = CartRepository(requireContext())
        presenter = CartPresenter(cartRepository)
        presenter.attachView(this)

        initViews(view)
        setupRecyclerView()
        presenter.loadCartItems()
    }

    private fun initViews(view: View) {
        recyclerViewCart = view.findViewById(R.id.recyclerViewCart)
        tvTotal = view.findViewById(R.id.tvTotal)
        tvEmptyCart = view.findViewById(R.id.tvEmptyCart)
        btnClearCart = view.findViewById(R.id.btnClearCart)

        btnClearCart.setOnClickListener {
            showClearCartConfirmation()
        }
    }

    private fun setupRecyclerView() {
        recyclerViewCart.layoutManager = LinearLayoutManager(requireContext())
        cartAdapter = CartAdapter(emptyList()) { item ->
            presenter.removeFromCart(item)
        }
        recyclerViewCart.adapter = cartAdapter
    }

    private fun showClearCartConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Vaciar Carrito")
            .setMessage("¿Estás seguro de que deseas vaciar todo el carrito?")
            .setPositiveButton("Sí") { _, _ ->
                presenter.clearCart()
            }
            .setNegativeButton("No", null)
            .show()
    }

    override fun showCartItems(items: List<Item>) {
        cartAdapter.updateItems(items)
        recyclerViewCart.visibility = View.VISIBLE
        tvEmptyCart.visibility = View.GONE
        btnClearCart.visibility = View.VISIBLE
    }

    override fun showTotal(total: Double) {
        tvTotal.text = String.format("Total: $%.2f", total)
    }

    override fun showEmptyCart() {
        recyclerViewCart.visibility = View.GONE
        tvEmptyCart.visibility = View.VISIBLE
        btnClearCart.visibility = View.GONE
        tvTotal.text = String.format("Total: $%.2f", 0.0)
    }

    override fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
    }

    override fun updateCartView() {
        presenter.loadCartItems()
    }

    override fun onResume() {
        super.onResume()
        presenter.loadCartItems()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detachView()
    }
}