package com.app.shoesapp.adapter

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.shoesapp.R
import android.widget.TextView
import android.widget.ImageView
import com.app.shoesapp.model.Item

class ProductAdapter(
    private var products: List<Item>,
    private val onProductClick: (Item) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgProduct: ImageView = itemView.findViewById(R.id.imgProduct)
        private val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
        private val tvProductPrice: TextView = itemView.findViewById(R.id.tvProductPrice)

        fun bind(item: Item) {
            tvProductName.text = item.nombre
            tvProductPrice.text = String.format("$%.2f", item.precio)

            Glide.with(itemView.context)
                .load(item.urlImagen)
                .placeholder(R.drawable.ic_shoe_placeholder)
                .error(R.drawable.ic_shoe_placeholder)
                .centerCrop()
                .into(imgProduct)

            itemView.setOnClickListener {
                onProductClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount(): Int = products.size

    fun updateProducts(newProducts: List<Item>) {
        products = newProducts
        notifyDataSetChanged()
    }
}