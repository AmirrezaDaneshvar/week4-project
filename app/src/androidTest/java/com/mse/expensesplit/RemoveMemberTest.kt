package com.mse.expensesplit

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.ui.screens.GroupScreen
import com.mse.expensesplit.ui.theme.ExpenseSplitTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RemoveMemberTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun removeMember_onlyWhenNotInAnyExpense() {
        val group = GroupStore.createGroup("Trip")
        val sara = GroupStore.addMember(group.id, "Sara")
        GroupStore.addMember(group.id, "Ali")
        GroupStore.addExpense(
            group.id,
            Expense(title = "Taxi", amount = 90000L, paidById = sara.id, participantIds = listOf(sara.id))
        )
        rule.setContent { ExpenseSplitTheme { GroupScreen(group.id) } }

        rule.onNodeWithTag("removeMember_Sara").assertDoesNotExist()
        rule.onNodeWithTag("removeMember_Ali").performScrollTo().performClick()

        rule.onNodeWithTag("memberList").assertTextEquals("Sara")
    }
}