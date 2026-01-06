package com.employee.Repo;

import com.employee.Entity.Emp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface EmpRepo extends JpaRepository<Emp,Integer> {
    public Optional<Emp> findByEname(String ename);
}
