package com.example.mviroom.data.repository

import com.example.mviroom.data.local.CustomerDao
import com.example.mviroom.data.local.CustomerEntity
import com.example.mviroom.domain.model.Customer
import com.example.mviroom.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Created by H.Mousavioun on 12/2/2025
 */
class CustomerRepositoryImpl(
    private val dao: CustomerDao
) : CustomerRepository {

    override fun getCustomers(): Flow<List<Customer>> {
        return dao.getCustomers().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun addCustomer(customer: Customer) {
        dao.insertCustomer(customer.toEntity())
    }

    override suspend fun updateCustomer(customer: Customer) {
        dao.updateCustomer(customer.toEntity())
    }

    override suspend fun deleteCustomer(customer: Customer) {
        dao.deleteCustomer(customer.toEntity())
    }

    override suspend fun deleteAll() {
        dao.deleteAll()
    }

    // Mapping helpers
    private fun CustomerEntity.toDomain(): Customer =
        Customer(id = id, customerName = customerName, description = description)

    private fun Customer.toEntity(): CustomerEntity =
        CustomerEntity(id = id, customerName = customerName, description = description)
}
