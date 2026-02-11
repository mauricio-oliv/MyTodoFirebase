package com.mauricio_braga.mytodo.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity (tableName = "todo_table")
data class Todo (
   @PrimaryKey (autoGenerate = true)
   val id: Int?,
    val title: String,
    val description: String?,
    val completed: Boolean,
    val userId: String // Novo campo para vincular ao usuário do Firebase
 )
