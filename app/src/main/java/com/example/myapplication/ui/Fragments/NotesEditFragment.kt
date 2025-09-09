package com.example.myapplication.ui.Fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.example.myapplication.Model.notes
import com.example.myapplication.R
import com.example.myapplication.Viewmodel.NotesViewmode
import com.example.myapplication.databinding.FragmentHomeBinding
import com.example.myapplication.databinding.FragmentNotesEditBinding
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


class NotesEditFragment : Fragment() {

    lateinit var binding: FragmentNotesEditBinding
    private val viewmodel: NotesViewmode by viewModels {
        NotesViewmode.Factory(requireActivity().application)
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val id=arguments?.getInt("id")

        val title = arguments?.getString("title")
        val subtitle = arguments?.getString("subtitle")
        val notes = arguments?.getString("notes")
        val date = arguments?.getString("date")




        binding= FragmentNotesEditBinding.inflate(layoutInflater,container,false)

        binding.NoteEdit.setText(notes)
        binding.TileEdit.setText(title)
        binding.SubtileEdit.setText(subtitle)
        binding.Donebutton.setOnClickListener {
            lifecycleScope.launch {
                updateNotes(id)  // pass only id if 'it' unused
                findNavController().navigate(R.id.action_notesEditFragment_to_homeFragment)
            }
        }

        return binding.root
    }
    private fun updateNotes(id:Int?) {
        val title=binding.TileEdit.text.toString()
        val subtitle=binding.SubtileEdit.text.toString()
        val EditedNote=binding.NoteEdit.text.toString()
        val current = LocalDateTime.now()

        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm:ss")
        val date = current.format(formatter)
        val data= notes(id,title,subtitle,date,EditedNote,"0")


            viewmodel.updateNotes(data)





    }



}