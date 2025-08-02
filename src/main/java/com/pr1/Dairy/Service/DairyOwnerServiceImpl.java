package com.pr1.Dairy.Service;

import com.pr1.Dairy.Model.DairyOwner;
import com.pr1.Dairy.Repository.DairyOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DairyOwnerServiceImpl implements DairyOwnerServiceInterface{

    @Autowired
    public DairyOwnerRepository dairyOwnerRepository;


    @Override
    public DairyOwner saveDairyOwner(DairyOwner dairyOwner)
    {
        return dairyOwnerRepository.save(dairyOwner);
    }

    @Override
    public DairyOwner getDairyOwnerById(int id)
    {
        return dairyOwnerRepository.findById(id).orElse(null);
    }

    @Override
    public boolean deleteDairyOwnerById(int id)
    {
        if(dairyOwnerRepository.existsById(id))
        {
            dairyOwnerRepository.deleteById(id);
            return true;
        }
        else
        {
            return false;
        }
    }

    @Override
    public DairyOwner updateDairyOwner(int id, DairyOwner updatedairyOwner)
    {
      DairyOwner existingDairyOwner = dairyOwnerRepository.findById(id).orElse(null);
      if(existingDairyOwner != null)
      {
          existingDairyOwner.setDate(updatedairyOwner.getDate());
          existingDairyOwner.setTodaysCollection(updatedairyOwner.getTodaysCollection());
          existingDairyOwner.setMilkOrderAmount(updatedairyOwner.getMilkOrderAmount());
          existingDairyOwner.setCustomerName(updatedairyOwner.getCustomerName());
          existingDairyOwner.setAddress(updatedairyOwner.getAddress());
          return dairyOwnerRepository.save(existingDairyOwner);
      }
      else
      {
          return null;
      }
    }

}
