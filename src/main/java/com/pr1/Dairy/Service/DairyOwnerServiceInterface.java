package com.pr1.Dairy.Service;

import com.pr1.Dairy.Model.DairyOwner;

public interface DairyOwnerServiceInterface {
    DairyOwner saveDairyOwner(DairyOwner dairyOwner);

    DairyOwner getDairyOwnerById(int id);

    boolean deleteDairyOwnerById(int id);

    DairyOwner updateDairyOwner(int id, DairyOwner updatedairyOwner);
}
