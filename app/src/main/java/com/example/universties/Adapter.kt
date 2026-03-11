package com.example.universties

import android.app.Activity
import android.content.Intent
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView

class Adapter(val activity: Activity, val university: ArrayList<University>) :
    RecyclerView.Adapter<Adapter.MVH>() {
    class MVH(view: View) : RecyclerView.ViewHolder(view) {
        val parent: CardView = view.findViewById(R.id.parent)
        val tex: TextView = view.findViewById(R.id.tv)
        val image: ImageView=view.findViewById(R.id.iv)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Adapter.MVH {
        val view = activity.layoutInflater.inflate(R.layout.universities_list_item, parent, false)
        return MVH(view)
    }

    override fun onBindViewHolder(holder: Adapter.MVH, position: Int) {
        holder.image.setImageResource(university[position].pic)
        holder.tex.text=university[position].name
        holder.parent.setOnClickListener {
            val i= Intent(Intent.ACTION_DIAL,"tel:${university[position].number}".toUri())
            activity.startActivity(i)

        }
    }

    override fun getItemCount() = university.size
}