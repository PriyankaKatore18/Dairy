package com.pr1.Dairy.Controller;

import com.pr1.Dairy.Model.Farmer;
import com.pr1.Dairy.Service.FarmerServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/farmer")
public class FarmerController {

    @Autowired
    public FarmerServiceInterface farmerServiceInterface;

    @PostMapping("/saveFarmer")
    public Farmer saveFarmer(@RequestBody Farmer farmer)
    {
       return farmerServiceInterface.saveFarmer(farmer);
    }

    @GetMapping("/{farmerId}")
    public Farmer getFarmerBYId(@PathVariable int farmerId)
    {
        return farmerServiceInterface.getFarmerById(farmerId);
    }

    @DeleteMapping("/{farmerId}")
    public String deleteFarmerById(@PathVariable int farmerId)
    {
        boolean deleted = farmerServiceInterface.deleteFarmerById(farmerId);
        if(deleted)
        {
            return "Farmer is deleted successfully.";
        }
        else
        {
            return "Farmer Not Found.";
        }
    }

    @PutMapping("/{farmerId}")
    public Farmer updateFarmer(@PathVariable int farmerId,@RequestBody Farmer updatedFarmer)
    {
        Farmer farmer = farmerServiceInterface.updateFarmer(farmerId,updatedFarmer);
        if(farmer != null)
        {
            return farmer;
        }
        else
        {
            return null;
        }
    }


}
