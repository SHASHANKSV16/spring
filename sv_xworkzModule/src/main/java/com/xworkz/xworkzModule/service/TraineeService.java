package com.xworkz.xworkzModule.service;

import com.xworkz.xworkzModule.dto.LoginDto;
import com.xworkz.xworkzModule.dto.TraineeDto;

public interface TraineeService {
    public boolean validateAndSave(TraineeDto dto);

   public TraineeDto validateAndLogIn(LoginDto dto);
}
