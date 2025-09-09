package com.example.myapplication.Database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myapplication.Dao.notesDao
import com.example.myapplication.Model.notes


@Database(entities = [notes::class], version = 1,exportSchema = false)
abstract class NotesDatabase :RoomDatabase() {


    abstract fun myNotesDao():notesDao

    companion object
    {
        @Volatile
        var INSTANCE:NotesDatabase?=null
        fun getDatabaseInstance(context: Context):NotesDatabase{
            val tempDatabase= INSTANCE
            if(tempDatabase!=null)
            {
                return tempDatabase
            }else {
                synchronized(this){
                    val roomDatabaseInstance=
                        Room.databaseBuilder(
                            context,
                            NotesDatabase::class.java,
                            "Notes")
                            .allowMainThreadQueries().build()
                    INSTANCE=roomDatabaseInstance
                    return roomDatabaseInstance
                }

            }



        }
    }


}