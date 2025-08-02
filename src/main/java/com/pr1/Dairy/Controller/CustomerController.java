package com.pr1.Dairy.Controller;

import com.pr1.Dairy.Model.Customer;
import com.pr1.Dairy.Service.CustomerServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    public CustomerServiceInterface customerServiceInterface;

    @PostMapping("/saveCustomer")
    public Customer saveCustomer(@RequestBody Customer customer)
    {
       return customerServiceInterface.saveCustomer(customer);
    }

    @GetMapping("/{customerId}")
    public Customer getCustomerById(@PathVariable int customerId)
    {
        return customerServiceInterface.getCustomerById(customerId);
    }

    @DeleteMapping("/{customerId}")
    public java.lang.String deleteCustomerById(@PathVariable int customerId)
    {
        boolean deleted = customerServiceInterface.deleteCustomerById(customerId);

        if (deleted)
        {
            return "Customer is deleted successfully.";
        }
        else
        {
            return "Customer not found.";
        }
    }

    @PutMapping("/{customerId}")
    public Customer updateCustomer(@PathVariable int customerId,@RequestBody Customer updatedCustomer)
    {
       Customer customer = customerServiceInterface.updateCustomer(customerId,updatedCustomer);
       if(customer != null)
       {
           return customer;
       }
       else
       {
           return null;
       }
    }


}
