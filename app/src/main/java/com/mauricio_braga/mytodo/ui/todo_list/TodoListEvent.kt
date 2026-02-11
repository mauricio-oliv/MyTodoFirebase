package com.mauricio_braga.mytodo.ui.todo_list

import com.mauricio_braga.mytodo.data.Todo

sealed class TodoListEvent {
    data class OnDeleteTodoClick (val todo: Todo) : TodoListEvent()
    data class OnCompletedChange (val todo: Todo, val isCompleted: Boolean) : TodoListEvent()
    object OnUndoDeleteClick : TodoListEvent()
    data class OnTodoClick (val todo: Todo) : TodoListEvent()
    object OnAddTodoClick  : TodoListEvent()

}
