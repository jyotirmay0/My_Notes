package com.example.myapplication.ui.Fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import com.example.myapplication.Model.notes
import com.example.myapplication.R
import com.example.myapplication.Viewmodel.NotesViewmode
import com.example.myapplication.databinding.FragmentCreateNotesBinding
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


class CreateNotesFragment : Fragment() {

    lateinit var binding: FragmentCreateNotesBinding
    private val viewmodel: NotesViewmode by viewModels {
        NotesViewmode.Factory(requireActivity().application)
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {



        binding=FragmentCreateNotesBinding.inflate(layoutInflater,container,false)

        binding.Donebutton.setOnClickListener{
            createNotes(it)
            Navigation.findNavController(it).navigate(R.id.action_createNotesFragment_to_homeFragment)
        }
        return binding.root
    }

    private fun createNotes(it:View) {
        val title=binding.TileEdit.text.toString()
        val subtitle=binding.SubtileEdit.text.toString()
        val EditedNote=binding.NoteEdit.text.toString()
        val current = LocalDateTime.now()

        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm:ss")
        val date = current.format(formatter)
        val data=notes(null,title,subtitle,date,EditedNote,"0")

        lifecycleScope.launch{
              viewmodel.addNotes(data)
        }




    }


}