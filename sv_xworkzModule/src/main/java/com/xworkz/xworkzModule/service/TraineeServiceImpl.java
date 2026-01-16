package com.xworkz.xworkzModule.service;

import com.xworkz.xworkzModule.dao.TraineeDAO;
import com.xworkz.xworkzModule.dto.LoginDto;
import com.xworkz.xworkzModule.dto.TraineeDto;
import com.xworkz.xworkzModule.entity.TraineeEntity;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;

@Service
public class TraineeServiceImpl implements TraineeService{
    @Autowired
    TraineeDAO dao;

    @Override
    public boolean validateAndSave(TraineeDto dto) {
        TraineeEntity entity = new TraineeEntity();
        BeanUtils.copyProperties(dto,entity);

        return dao.save(entity);
    }

    @Override
    public TraineeDto validateAndLogIn(LoginDto dto) {
        TraineeEntity traineeEntity = dao.findByEmail(dto.getEmail(),dto.getPwd());
       if(traineeEntity != null) {
            TraineeDto dto1 = new TraineeDto();
            BeanUtils.copyProperties(traineeEntity, dto1);
            return dto1;
        }else return null;
    }
}
