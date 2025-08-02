package com.pr1.Dairy.Service;

import com.pr1.Dairy.Model.Farmer;

public interface FarmerServiceInterface {
    Farmer saveFarmer(Farmer farmer);

    Farmer getFarmerById(int farmerId);

    boolean deleteFarmerById(int farmerId);

    Farmer updateFarmer(int farmerId, Farmer updatedFarmer);
}
