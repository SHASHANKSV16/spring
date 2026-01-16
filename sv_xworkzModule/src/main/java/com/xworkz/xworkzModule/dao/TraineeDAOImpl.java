package com.xworkz.xworkzModule.dao;

import com.xworkz.xworkzModule.entity.TraineeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

@Repository
public class TraineeDAOImpl implements TraineeDAO {
    @Autowired
    EntityManagerFactory managerFactory;

    @Override
    public boolean save(TraineeEntity entity) {
        EntityManager manager = managerFactory.createEntityManager();
        manager.getTransaction().begin();
        try {
            manager.persist(entity);
            manager.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }

    }

    @Override
    public TraineeEntity findByEmail(String email, String pwd) {
        EntityManager manager = managerFactory.createEntityManager();

        try {
            System.out.println("QUERY EMAIL: " + email);
            System.out.println("QUERY PWD  : " + pwd);

            TraineeEntity entity1 = (TraineeEntity) manager.createQuery("select sv from TraineeEntity sv Where sv.email=:emid and sv.password =:pwd").setParameter("emid", email).setParameter("pwd", pwd).getSingleResult();
            System.out.println(entity1);
            return entity1;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }finally {
            manager.close();
        }


    }
}
