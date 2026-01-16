package com.xworkz.xworkzModule.dao;

import com.xworkz.xworkzModule.entity.TraineeEntity;

public interface TraineeDAO {
    public boolean save(TraineeEntity entity);

    public TraineeEntity findByEmail(String email , String pwd);
}
