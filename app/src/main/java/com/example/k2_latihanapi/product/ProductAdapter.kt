package com.example.k2_latihanapi.product

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.k2_latihanapi.databinding.ItemProductBinding
import com.example.k2_latihanapi.model.Product

class ProductAdapter(private val productList: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(android.view.LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun getItemCount(): Int = productList.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        holder.binding.tvProductName.text = product.name
        holder.binding.tvProductDescription.text = product.description ?: "Tidak ada deskripsi"

        val cleanPrice = product.price.toDoubleOrNull()?.toInt() ?: product.price
        holder.binding.tvProductPrice.text = "Rp $cleanPrice"

        Glide.with(holder.itemView.context)
            .load(product.image)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(holder.binding.imgProduct)
    }




}