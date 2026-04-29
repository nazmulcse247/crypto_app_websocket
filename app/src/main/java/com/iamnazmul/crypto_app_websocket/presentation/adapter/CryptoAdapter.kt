package com.iamnazmul.crypto_app_websocket.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.iamnazmul.crypto_app_websocket.databinding.CryptoItemBinding
import com.iamnazmul.crypto_app_websocket.domain.model.CryptoModel
import com.iamnazmul.crypto_app_websocket.presentation.util.ShimmerState
import com.iamnazmul.crypto_app_websocket.presentation.util.loadImage
import com.iamnazmul.crypto_app_websocket.presentation.util.shimmer

class CryptoAdapter : RecyclerView.Adapter<CryptoAdapter.ViewHolder>() {
    class ViewHolder(val binding: CryptoItemBinding) : RecyclerView.ViewHolder(binding.root)

    private var onClick: ((cryptoModel: CryptoModel) -> Unit)? = null

    private val diffUtil = object : DiffUtil.ItemCallback<CryptoModel>() {
        override fun areItemsTheSame(
            oldItem: CryptoModel,
            newItem: CryptoModel
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: CryptoModel,
            newItem: CryptoModel
        ): Boolean {
            return oldItem.id == newItem.id && oldItem.price == newItem.price
        }

        override fun getChangePayload(oldItem: CryptoModel, newItem: CryptoModel): Any? {
            return if (oldItem.price != newItem.price) {
                val oldPrice = oldItem.price.toDoubleOrNull() ?: 0.0
                val newPrice = newItem.price.toDoubleOrNull() ?: 0.0
                if (newPrice > oldPrice) ShimmerState.UP else if (newPrice < oldPrice) ShimmerState.DOWN else ShimmerState.NOTR
            } else {
                null
            }
        }
    }

    private val differ = AsyncListDiffer(this, diffUtil)

    var cryptoList: List<CryptoModel>
        get() = differ.currentList
        set(value) = differ.submitList(value)

    override fun getItemCount(): Int {
        return cryptoList.size
    }

    fun setOnClick(func: ((cryptoModel: CryptoModel) -> Unit)) {
        onClick = func
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = CryptoItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: List<Any?>) {
        if (payloads.isNotEmpty()) {
            val binding = holder.binding
            val shimmerState = payloads[0] as ShimmerState

            val cryptoModel = cryptoList[position]
            binding.price.text = cryptoModel.price
            binding.title.text = cryptoModel.name
            binding.symbol.text = cryptoModel.symbolWithCurrency
            binding.change.text = cryptoModel.change
            binding.changePercentage.text = cryptoModel.changePercentage
            binding.icon.loadImage(cryptoModel.image)

            binding.price.shimmer(shimmerState)
        } else {
            onBindViewHolder(holder, position)
        }
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val binding = holder.binding
        val cryptoModel = cryptoList[position]

        holder.itemView.setOnClickListener {
            onClick?.invoke(cryptoModel)
        }
    }
}