package com.example.mviroom.presentation.customer

/**
 * Created by H.Mousavioun on 12/2/2025
 */
sealed class CustomerIntent {
    object LoadCustomers : CustomerIntent()

    data class AddCustomer(
        val name: String,
        val description: String
    ) : CustomerIntent()

    data class UpdateCustomer(
        val id: Long,
        val name: String,
        val description: String
    ) : CustomerIntent()

    data class DeleteCustomer(
        val id: Long
    ) : CustomerIntent()

    object DeleteAll : CustomerIntent()
}