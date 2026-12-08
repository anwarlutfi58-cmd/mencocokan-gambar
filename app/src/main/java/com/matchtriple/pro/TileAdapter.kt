package com.matchtriple.pro

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.matchtriple.pro.databinding.ItemTileBinding

class TileAdapter(
    private val tiles: MutableList<Tile?>,
    private val cols: Int,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<TileAdapter.VH>() {

    class VH(val binding: ItemTileBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemTileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun getItemCount(): Int = tiles.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val tile = tiles[position]
        val img: ImageView = holder.binding.tileImage
        val question: ImageView = holder.binding.tileQuestion
        val badge: TextView = holder.binding.stackBadge

        if (tile == null) {
            img.visibility = View.GONE
            question.visibility = View.GONE
            badge.visibility = View.GONE
            holder.itemView.setOnClickListener(null)
            holder.itemView.isClickable = false
            holder.itemView.alpha = 0f
            holder.itemView.elevation = 0f
            return
        }

        holder.itemView.alpha = 1f
        holder.itemView.setOnClickListener { onClick(position) }

        if (tile.faceUp) {
            // Sudah dibuka: baru terlihat gambarnya.
            img.setImageResource(tile.imageRes)
            img.contentDescription = tile.name
            img.visibility = View.VISIBLE
            question.visibility = View.GONE
            holder.itemView.elevation = 6f
        } else {
            // Masih tertutup: hanya punggung kartu, tidak ada gambar/nama.
            img.visibility = View.GONE
            question.visibility = View.VISIBLE
            holder.itemView.elevation = if (tile.stackBelow > 0) 8f else 3f
        }

        if (tile.stackBelow > 0) {
            badge.visibility = View.VISIBLE
            badge.text = "+${tile.stackBelow}"
        } else {
            badge.visibility = View.GONE
        }
    }
}
