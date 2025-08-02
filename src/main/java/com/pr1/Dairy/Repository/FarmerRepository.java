package com.pr1.Dairy.Repository;

import com.pr1.Dairy.Model.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FarmerRepository extends JpaRepository<Farmer, Integer> {
}
