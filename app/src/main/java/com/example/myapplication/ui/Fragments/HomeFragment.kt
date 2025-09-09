package com.example.myapplication.ui.Fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation
import androidx.recyclerview.widget.GridLayoutManager
import com.example.myapplication.Adapter.notesAdapter
import com.example.myapplication.R
import com.example.myapplication.Viewmodel.NotesViewmode
import com.example.myapplication.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {

    lateinit var binding:FragmentHomeBinding
    private val viewmodel: NotesViewmode by viewModels {
        NotesViewmode.Factory(requireActivity().application)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        viewmodel.getNotes().observe(viewLifecycleOwner,{noteslist->
            binding.RecyclerNotes.adapter=notesAdapter(requireContext(),noteslist)
            binding.RecyclerNotes.layoutManager=GridLayoutManager(requireContext(),2)
        })

        binding= FragmentHomeBinding.inflate(layoutInflater,container,false)



        binding.AddButton.setOnClickListener{
            Navigation.findNavController(it).navigate(R.id.action_homeFragment_to_createNotesFragment)
        }



        return binding.root
    }

}