package com.iamnazmul.crypto_app_websocket.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.iamnazmul.crypto_app_websocket.R
import com.iamnazmul.crypto_app_websocket.databinding.PagerItemBinding
import com.iamnazmul.crypto_app_websocket.presentation.util.AppConstants.ITEMS_PER_PAGE
import kotlin.math.ceil

class PagerAdapter(val size: Int) : RecyclerView.Adapter<PagerAdapter.ViewHolder>() {
    class ViewHolder(val binding: PagerItemBinding) : RecyclerView.ViewHolder(binding.root)

    private var selectedIndex = 0

    private var onClick: ((x: Int) -> Unit)? = null

    fun setOnClick(func: ((x: Int) -> Unit)) {
        onClick = func
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = PagerItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val pageNumber = position + 1
        holder.binding.pageNumber.text = pageNumber.toString()

        if (selectedIndex == position) {
            holder.itemView.setBackgroundResource(R.drawable.primary_bg)
            holder.binding.pageNumber.setTextColor(
                ContextCompat.getColor(
                    holder.binding.root.context,
                    R.color.white
                )
            )
        } else {
            holder.itemView.setBackgroundResource(R.drawable.card_bg)
            holder.binding.pageNumber.setTextColor(
                ContextCompat.getColor(
                    holder.binding.root.context,
                    R.color.white
                )
            )
        }

        holder.itemView.setOnClickListener {
            val previousIndex = selectedIndex
            selectedIndex = holder.adapterPosition

            notifyItemChanged(previousIndex)
            notifyItemChanged(selectedIndex)

            onClick?.invoke(position)
        }
    }

    override fun getItemCount(): Int {
        return ceil(size.toDouble() / ITEMS_PER_PAGE).toInt()
    }

}