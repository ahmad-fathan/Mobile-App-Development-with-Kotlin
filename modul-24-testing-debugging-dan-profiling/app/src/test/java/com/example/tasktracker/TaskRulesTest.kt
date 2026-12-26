package com.example.tasktracker

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TaskRulesTest {

    @Test
    fun titleError_blankTitle_returnsMessage() {
        // Arrange
        val title = "   "
        // Act
        val result = TaskRules.titleError(title)
        // Assert
        assertEquals("Title cannot be empty", result)
    }

    @Test
    fun titleError_exactly30Characters_returnsNull() {
        val title = "a".repeat(30)          // tepat 30 karakter
        assertNull(TaskRules.titleError(title))
    }

    @Test
    fun titleError_31Characters_returnsTooLong() {
        val title = "a".repeat(31)          // satu karakter melewati batas
        val result = TaskRules.titleError(title)
        assertEquals("Title is too long", result)
    }

    @Test
    fun remainingCount_countsOnlyUnfinishedTasks() {
        val tasks = listOf(
            Task(1, "A"),
            Task(2, "B", isDone = true),
            Task(3, "C")
        )
        assertEquals(2, TaskRules.remainingCount(tasks))
    }
}
