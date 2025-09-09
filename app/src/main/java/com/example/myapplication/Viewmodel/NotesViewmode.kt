package com.example.myapplication.Viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.Dao.notesDao
import com.example.myapplication.Database.NotesDatabase
import com.example.myapplication.Model.notes
import com.example.myapplication.Reposatory.notesReposatory

class NotesViewmode(application: Application):AndroidViewModel(application) {
    val reposatory:notesReposatory
    init {
        val dao=NotesDatabase.getDatabaseInstance(application).myNotesDao()
        reposatory=notesReposatory(dao)

    }
    fun addNotes(notes: notes)
    {
        return reposatory.insertnotes(notes)
    }
    fun deleteNotes(id:Int)
    {
        reposatory.DeteteNotes(id)
    }

    fun updateNotes(notes: notes)
    {
        reposatory.UpdateNotes(notes)
    }
    fun getNotes():LiveData<List<notes>> = reposatory.getAllnotes()

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {

            if (modelClass.isAssignableFrom(NotesViewmode::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return NotesViewmode(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }

}