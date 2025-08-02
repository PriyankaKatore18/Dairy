package com.pr1.Dairy.Service;

import com.pr1.Dairy.Model.Customer;
import com.pr1.Dairy.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerServiceInterface{

    @Autowired
    public CustomerRepository customerRepository;

    @Override
    public Customer saveCustomer(Customer customer)
    {
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerById(int customerId) {
        return customerRepository.findById(customerId).orElse(null);
    }

    @Override
    public boolean deleteCustomerById(int customerId)
    {
       if (customerRepository.existsById(customerId))
       {
           customerRepository.deleteById(customerId);
           return true;
       }
       else
       {return false;

       }
    }

    @Override
    public Customer updateCustomer(int customerId, Customer updatedCustomer)
    {
        Customer existingCustomer = customerRepository.findById(customerId).orElse(null);
        if (existingCustomer != null)
        {
            existingCustomer.setCustomerName(updatedCustomer.getCustomerName());
            existingCustomer.setCustomerMobileNo(updatedCustomer.getCustomerMobileNo());
            existingCustomer.setCustomerAddress(updatedCustomer.getCustomerAddress());
            existingCustomer.setCustomerLocation(updatedCustomer.getCustomerLocation());
            existingCustomer.setDate(updatedCustomer.getDate());
            existingCustomer.setMilkDemand(updatedCustomer.getMilkDemand());
            existingCustomer.setTodaysOutstanding(updatedCustomer.getTodaysOutstanding());
            existingCustomer.setOverallOutstading(updatedCustomer.getOverallOutstading());
            return customerRepository.save(existingCustomer);
        }
        else
        {
            return null;
        }
    }

}
