package com.app.shoesapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.app.shoesapp.R
import com.app.shoesapp.model.CartRepository
import com.app.shoesapp.model.Item
import com.app.shoesapp.presenter.ProductDetailContract
import com.app.shoesapp.presenter.ProductDetailPresenter
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide

class ProductDetailFragment : Fragment(), ProductDetailContract.View {

    private lateinit var imgProductDetail: ImageView
    private lateinit var tvProductNameDetail: TextView
    private lateinit var tvProductPriceDetail: TextView
    private lateinit var btnAddToCart: Button
    private lateinit var presenter: ProductDetailContract.Presenter

    private var currentItem: Item? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cartRepository = CartRepository(requireContext())
        presenter = ProductDetailPresenter(cartRepository)
        presenter.attachView(this)

        initViews(view)

        arguments?.getParcelable<Item>("product")?.let { item ->
            currentItem = item
            presenter.loadProductDetails(item)
        }
    }

    private fun initViews(view: View) {
        imgProductDetail = view.findViewById(R.id.imgProductDetail)
        tvProductNameDetail = view.findViewById(R.id.tvProductNameDetail)
        tvProductPriceDetail = view.findViewById(R.id.tvProductPriceDetail)
        btnAddToCart = view.findViewById(R.id.btnAddToCart)

        btnAddToCart.setOnClickListener {
            currentItem?.let { item ->
                presenter.addToCart(item)
            }
        }
    }

    override fun showProductDetails(item: Item) {
        tvProductNameDetail.text = item.nombre
        tvProductPriceDetail.text = String.format("$%.2f", item.precio)

        Glide.with(requireContext())
            .load(item.urlImagen)
            .placeholder(R.drawable.ic_shoe_placeholder)
            .error(R.drawable.ic_shoe_placeholder)
            .centerCrop()
            .into(imgProductDetail)
    }

    override fun showAddedToCartSuccess() {
        Toast.makeText(
            requireContext(),
            "Producto agregado al carrito",
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
    }

    override fun navigateBack() {
        findNavController().navigateUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detachView()
    }
}