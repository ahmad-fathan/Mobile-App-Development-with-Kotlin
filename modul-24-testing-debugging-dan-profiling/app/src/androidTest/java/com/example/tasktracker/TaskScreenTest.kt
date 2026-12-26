package com.example.tasktracker

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

class TaskScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun emptyList_showsEmptyMessage() {
        composeTestRule.setContent {
            TaskScreen(
                uiState = TaskUiState(),   // state tanpa tugas
                onTitleChange = {},
                onAddClick = {},
                onToggle = {}
            )
        }

        composeTestRule
            .onNodeWithText("No tasks yet")
            .assertIsDisplayed()
    }

    @Test
    fun typeTitleAndClickAdd_showsNewTask() {
        composeTestRule.setContent {
            TaskRoute(viewModel = TaskViewModel())
        }

        composeTestRule.onNodeWithTag("titleInput")
            .performTextInput("Read chapter 5")
        composeTestRule.onNodeWithText("Add")
            .performClick()

        composeTestRule.onNodeWithText("Read chapter 5")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("No tasks yet")
            .assertDoesNotExist()
    }
}
