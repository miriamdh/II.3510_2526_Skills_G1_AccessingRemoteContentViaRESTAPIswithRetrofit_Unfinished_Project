package fr.isep.mida.g12_unfinishedproject

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter : RecyclerView.Adapter<PostAdapter.VH>() {

    private val data = mutableListOf<Post>()

    fun submit(list: List<Post>) {
        // TODO: data.clear(); data.addAll(list); notifyDataSetChanged()
        throw UnsupportedOperationException("TODO: implémenter submit()")
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        // TODO: inflater R.layout.item_post et retourner VH(v)
        throw UnsupportedOperationException("TODO: implémenter onCreateViewHolder()")
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        // TODO: binder holder.title et holder.body avec data[position]
        throw UnsupportedOperationException("TODO: implémenter onBindViewHolder()")
    }

    override fun getItemCount(): Int = data.size

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // TODO: val title: TextView = itemView.findViewById(R.id.title)
        // TODO: val body: TextView  = itemView.findViewById(R.id.body)
        val title: TextView? = null
        val body: TextView? = null
    }
}
