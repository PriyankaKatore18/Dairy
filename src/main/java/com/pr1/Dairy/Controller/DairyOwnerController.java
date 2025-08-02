package com.pr1.Dairy.Controller;

import com.pr1.Dairy.Model.DairyOwner;
import com.pr1.Dairy.Service.DairyOwnerServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dairy_owner")
public class DairyOwnerController
{
    @Autowired
    public DairyOwnerServiceInterface dairyOwnerServiceInterface;

    @PostMapping("/saveDairyOwner")
    DairyOwner saveDairyOwner(@RequestBody DairyOwner dairyOwner)
    {
        return dairyOwnerServiceInterface.saveDairyOwner(dairyOwner);
    }

    @GetMapping("/{id}")
    DairyOwner getDairyOwnerById(@PathVariable int id)
    {
        return dairyOwnerServiceInterface.getDairyOwnerById(id);
    }

    @DeleteMapping("/{id}")
    String deleteDairyOwnerById(@PathVariable int id)
    {
        boolean deleted = dairyOwnerServiceInterface.deleteDairyOwnerById(id);
        if(deleted)
        {
            return "Dairy Owner deleted successfully.";
        }
        else
        {
            return "Dairy Owner not found.";
        }
    }

    @PutMapping("/{id}")
    public DairyOwner updateDairyOwner(@PathVariable int id,@RequestBody DairyOwner updatedairyOwner)
    {
        DairyOwner dairyOwner = dairyOwnerServiceInterface.updateDairyOwner(id,updatedairyOwner);
        if(dairyOwner != null)
        {
            return dairyOwner;
        }
        else
        {
            return null;
        }
    }
}
