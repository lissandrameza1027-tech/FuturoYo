package udg.cuvalles.futuroyo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MoodboardAdapter(
    private val items: MutableList<MoodboardItem>
) : RecyclerView.Adapter<MoodboardAdapter.MoodboardViewHolder>() {

    class MoodboardViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvPillar: TextView = itemView.findViewById(R.id.tv_moodboard_pillar)
        val tvTitle: TextView = itemView.findViewById(R.id.tv_moodboard_card_title)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_moodboard_card_desc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MoodboardViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_moodboard, parent, false)
        return MoodboardViewHolder(view)
    }

    override fun onBindViewHolder(holder: MoodboardViewHolder, position: Int) {
        val item = items[position]
        holder.tvPillar.text = item.pillar
        holder.tvTitle.text = item.title
        holder.tvDescription.text = item.description
    }

    override fun getItemCount(): Int = items.size

    fun addItem(newItem: MoodboardItem) {
        items.add(newItem)
        notifyItemInserted(items.size - 1)
    }
}