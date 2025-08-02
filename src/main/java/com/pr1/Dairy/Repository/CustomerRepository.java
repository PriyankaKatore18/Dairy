package com.pr1.Dairy.Repository;

import com.pr1.Dairy.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
