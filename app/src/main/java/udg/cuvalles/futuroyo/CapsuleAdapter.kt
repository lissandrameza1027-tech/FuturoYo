package udg.cuvalles.futuroyo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class CapsuleAdapter(
    private val items: MutableList<CapsuleItem>,
    private val onCapsuleClicked: (CapsuleItem) -> Unit
) : RecyclerView.Adapter<CapsuleAdapter.CapsuleViewHolder>() {

    class CapsuleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvStatus: TextView = itemView.findViewById(R.id.tv_capsule_status)
        val tvDuration: TextView = itemView.findViewById(R.id.tv_capsule_duration)
        val tvMessage: TextView = itemView.findViewById(R.id.tv_capsule_message)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CapsuleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_capsule, parent, false)
        return CapsuleViewHolder(view)
    }

    override fun onBindViewHolder(holder: CapsuleViewHolder, position: Int) {
        val item = items[position]
        val context = holder.itemView.context

        holder.tvDuration.text = "${item.durationLabel} · ${item.dateInfo}"

        if (item.isUnlocked) {
            holder.tvStatus.text = "Abierta"
            holder.tvStatus.setBackgroundColor(ContextCompat.getColor(context, R.color.status_open))
            holder.tvMessage.text = item.message
        } else {
            holder.tvStatus.text = "Bloqueada"
            holder.tvStatus.setBackgroundColor(ContextCompat.getColor(context, R.color.status_locked))
            holder.tvMessage.text = "Carta sellada hasta cumplir su plazo."
        }

        holder.itemView.setOnClickListener {
            onCapsuleClicked(item)
        }
    }

    override fun getItemCount(): Int = items.size

    fun addItem(newItem: CapsuleItem) {
        items.add(0, newItem)
        notifyItemInserted(0)
    }
}