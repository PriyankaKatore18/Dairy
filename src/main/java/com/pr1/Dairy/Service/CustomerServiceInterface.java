package com.pr1.Dairy.Service;

import com.pr1.Dairy.Model.Customer;

public interface CustomerServiceInterface {
    Customer saveCustomer(Customer customer);

    Customer getCustomerById(int customerId);

    boolean deleteCustomerById(int customerId);

    Customer updateCustomer(int customerId, Customer updatedCustomer);
}
