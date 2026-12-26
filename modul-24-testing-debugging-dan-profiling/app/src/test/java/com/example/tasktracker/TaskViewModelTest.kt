package com.example.tasktracker

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class TaskViewModelTest {
    private lateinit var viewModel: TaskViewModel

    @Before
    fun setUp() {
        viewModel = TaskViewModel()   // ViewModel baru untuk setiap test
    }

    @Test
    fun addTask_validTitle_addsTaskAndClearsInput() {
        viewModel.onTitleChange("Read chapter 5")
        viewModel.addTask()
        val state = viewModel.uiState.value
        assertEquals(1, state.tasks.size)
        assertEquals("Read chapter 5", state.tasks[0].title)
        assertEquals("", state.title)
    }

    @Test
    fun addTask_blankTitle_showsError() {
        viewModel.onTitleChange("   ")
        viewModel.addTask()
        val state = viewModel.uiState.value
        assertTrue(state.tasks.isEmpty())
        assertEquals("Title cannot be empty", state.errorMessage)
    }

    @Test
    fun toggleTask_marksTaskAsDone() {
        viewModel.onTitleChange("Read chapter 5")
        viewModel.addTask()
        val id = viewModel.uiState.value.tasks[0].id
        viewModel.toggleTask(id)
        assertTrue(viewModel.uiState.value.tasks[0].isDone)
    }
}
