package com.pr1.Dairy.Service;

import com.pr1.Dairy.Model.Farmer;
import com.pr1.Dairy.Repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FarmerServiceImpl implements FarmerServiceInterface{

    @Autowired
    public FarmerRepository farmerRepository;


    @Override
    public Farmer saveFarmer(Farmer farmer)
    {
        return farmerRepository.save(farmer);
    }

    @Override
    public Farmer getFarmerById(int farmerId) {
        return farmerRepository.findById(farmerId).orElse(null);
    }

    @Override
    public boolean deleteFarmerById(int farmerId)
    {
        if(farmerRepository.existsById(farmerId))
        {
            farmerRepository.deleteById(farmerId);
            return true;
        }
        else
        {
            return false;
        }
    }

    @Override
    public Farmer updateFarmer(int farmerId, Farmer updatedFarmer)
    {
        Farmer existingFarmer = farmerRepository.findById(farmerId).orElse(null);
        if (existingFarmer != null)
        {
            existingFarmer.setFarmerName(updatedFarmer.getFarmerName());
            existingFarmer.setFarmerMobileNo(updatedFarmer.getFarmerMobileNo());
            existingFarmer.setFarmerAddress(updatedFarmer.getFarmerAddress());
            existingFarmer.setDate(updatedFarmer.getDate());
            existingFarmer.setMilkDispatch(updatedFarmer.getMilkDispatch());
            existingFarmer.setTotalAmount(updatedFarmer.getTotalAmount());
            return farmerRepository.save(existingFarmer);
        }
        else
        {
            return null;
        }
    }
}
