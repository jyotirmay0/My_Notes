package com.example.myapplication.Adapter

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.Model.notes
import com.example.myapplication.R
import com.example.myapplication.databinding.ItemNotesBinding
import com.example.myapplication.ui.Fragments.HomeFragment
import com.example.myapplication.ui.Fragments.NotesEditFragment


class notesAdapter(val context:Context,val noteslist:List<notes>):RecyclerView.Adapter<notesAdapter.NotesViewholder>() {
    class NotesViewholder(val binding: ItemNotesBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotesViewholder {
        return NotesViewholder(ItemNotesBinding.inflate(LayoutInflater.from(context),parent,false))
    }

    override fun getItemCount(): Int {
       return noteslist.size
    }

    override fun onBindViewHolder(holder: NotesViewholder, position: Int) {

        val value=noteslist[position]
        holder.binding.title.text=value.title
        holder.binding.subtitle.text=value.subtitle
        holder.binding.content.text=value.notes
        holder.binding.date.text=value.date
        val argbundle = Bundle()



        val fragment= HomeFragment()

        holder.binding.root.setOnClickListener {
            val bundle = Bundle().apply {

                value.id?.let { it1 -> putInt("id", it1) }
                putString("title", value.title)
                putString("subtitle", value.subtitle)
                putString("notes", value.notes)
                putString("date", value.date)
            }

            val editFragment = NotesEditFragment()
            editFragment.arguments = bundle

            // Now do fragment transaction
            val fragmentManager = (context as AppCompatActivity).supportFragmentManager
            fragmentManager.beginTransaction()
                .replace(R.id.fragmentContainerView, editFragment)
                .addToBackStack(null)
                .commit()
        }


    }
}