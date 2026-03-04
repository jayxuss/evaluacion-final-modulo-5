package com.app.shoesapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.shoesapp.R
import com.app.shoesapp.adapter.ProductAdapter
import com.app.shoesapp.model.Item
import com.app.shoesapp.presenter.ProductContract
import com.app.shoesapp.presenter.ProductPresenter

class ProductListFragment : Fragment(), ProductContract.View {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private lateinit var presenter: ProductContract.Presenter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presenter = ProductPresenter()
        presenter.attachView(this)

        setupRecyclerView(view)
        presenter.loadProducts()
    }

    private fun setupRecyclerView(view: View) {
        recyclerView = view.findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        productAdapter = ProductAdapter(emptyList()) { item ->
            presenter.onProductClicked(item)
        }
        recyclerView.adapter = productAdapter
    }

    override fun showProducts(products: List<Item>) {
        productAdapter.updateProducts(products)
    }

    override fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
    }

    override fun navigateToProductDetail(item: Item) {
        val bundle = Bundle().apply {
            putParcelable("product", item)
        }
        findNavController().navigate(R.id.action_productList_to_productDetail, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detachView()
    }
}