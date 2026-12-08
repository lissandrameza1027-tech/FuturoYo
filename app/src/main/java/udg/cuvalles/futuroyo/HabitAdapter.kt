package udg.cuvalles.futuroyo

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class HabitAdapter(
    private val items: MutableList<HabitItem>,
    private val onToggleClick: (HabitItem) -> Unit,
    private val onDeleteClick: (HabitItem) -> Unit
) : RecyclerView.Adapter<HabitAdapter.HabitViewHolder>() {

    class HabitViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardHabit: MaterialCardView = itemView.findViewById(R.id.card_habit)
        val cbDone: CheckBox = itemView.findViewById(R.id.cb_habit_done)
        val tvTitle: TextView = itemView.findViewById(R.id.tv_habit_title)
        val tvPillar: TextView = itemView.findViewById(R.id.tv_habit_pillar)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btn_delete_habit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_habit, parent, false)
        return HabitViewHolder(view)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val item = items[position]
        val context = holder.itemView.context

        holder.cbDone.setOnCheckedChangeListener(null)
        holder.cbDone.isChecked = item.isCompleted
        holder.tvTitle.text = item.title
        holder.tvPillar.text = item.pillar

        if (item.isCompleted) {
            holder.cardHabit.setCardBackgroundColor(ContextCompat.getColor(context, R.color.bg_chip))
            holder.cardHabit.alpha = 0.65f
            holder.tvTitle.setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            holder.tvTitle.paintFlags = holder.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.cardHabit.setCardBackgroundColor(ContextCompat.getColor(context, R.color.bg_card))
            holder.cardHabit.alpha = 1.0f
            holder.tvTitle.setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            holder.tvTitle.paintFlags = holder.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        holder.cbDone.setOnClickListener {
            onToggleClick(item)
        }

        holder.itemView.setOnClickListener {
            onToggleClick(item)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
}