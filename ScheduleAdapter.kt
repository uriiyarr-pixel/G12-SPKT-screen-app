package com.screenapp.g12

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ScheduleAdapter(
    private val items: List<StudyItem>,
    private var nowMin: Int
) : RecyclerView.Adapter<ScheduleAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvIcon: TextView = view.findViewById(R.id.tvIcon)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
    }

    fun updateNowMin(newMin: Int) {
        nowMin = newMin
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_schedule, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvIcon.text = item.icon
        holder.tvName.text = item.name
        holder.tvTime.text = fmt(item.startMin) + " - " + fmt(item.endMin)

        when {
            nowMin >= item.endMin -> {
                holder.tvStatus.text = "ပြီးပြီ ✓"
                holder.itemView.setBackgroundColor(Color.parseColor("#F8F5F6"))
            }
            nowMin >= item.startMin && nowMin < item.endMin -> {
                holder.tvStatus.text = "လုပ်နေဆဲ"
                holder.itemView.setBackgroundColor(Color.parseColor("#FFF0F5"))
            }
            else -> {
                holder.tvStatus.text = "လာမည်"
                holder.itemView.setBackgroundColor(Color.parseColor("#FFFFFF"))
            }
        }
    }

    override fun getItemCount(): Int = items.size

    private fun fmt(m: Int): String = String.format("%02d:%02d", m / 60, m % 60)
}
