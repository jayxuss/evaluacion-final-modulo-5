package com.app.shoesapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.app.shoesapp.R
import com.app.shoesapp.model.Item
import com.bumptech.glide.Glide

class CartAdapter (
    private var cartItems: List<Item>,
    private val onRemoveClick: (Item) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgCartItem: ImageView = itemView.findViewById(R.id.imgCartItem)
        private val tvCartItemName: TextView = itemView.findViewById(R.id.tvCartItemName)
        private val tvCartItemPrice: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        private val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemove)

        fun bind(item: Item) {
            tvCartItemName.text = item.nombre
            tvCartItemPrice.text = String.format("$%.2f", item.precio)

            Glide.with(itemView.context)
                .load(item.urlImagen)
                .placeholder(R.drawable.ic_shoe_placeholder)
                .error(R.drawable.ic_shoe_placeholder)
                .centerCrop()
                .into(imgCartItem)

            btnRemove.setOnClickListener {
                onRemoveClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(cartItems[position])
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateItems(newItems: List<Item>) {
        cartItems = newItems
        notifyDataSetChanged()
    }
}