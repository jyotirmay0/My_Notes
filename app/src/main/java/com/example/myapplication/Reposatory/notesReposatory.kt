package com.example.myapplication.Reposatory

import androidx.lifecycle.LiveData
import com.example.myapplication.Dao.notesDao
import com.example.myapplication.Model.notes

class notesReposatory(val dao: notesDao) {

    fun insertnotes(notes: notes){
         dao.insertNotes(notes)
    }
    fun getAllnotes():LiveData<List<notes>>{
        return dao.getNotes()
    }
    fun UpdateNotes(notes: notes)
    {
        dao.editNotes(notes)
    }
    fun  DeteteNotes( id:Int)
    {
        dao.deleteNotes(id)
    }

}