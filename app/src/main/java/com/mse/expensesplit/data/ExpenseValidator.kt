package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

object ExpenseValidator {
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors = ExpenseErrors(
        title = if (title.isBlank()) "Enter a title." else null,
        payer = if (payerId == null) "Choose who paid." else null,
        amount = if (amountText.isBlank()) "Enter an amount."
            else amountText.toLongOrNull()
                ?.takeIf { it <= 0 }
                ?.let { "The amount must be more than zero." },
        participants = if (participantIds.isEmpty()) "Choose at least one participant." else null
    )
}
