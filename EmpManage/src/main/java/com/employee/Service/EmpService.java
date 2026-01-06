package com.employee.Service;

import com.employee.DTO.EmpUpdate;
import com.employee.Entity.Emp;
import com.employee.Exception.EmpAlreadyExistsException;
import com.employee.Exception.NoSuchEmpExistsException;
import com.employee.Repo.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {
    @Autowired
  private EmpRepo repo;

    // For Add Employee
    public  String addEmp(Emp emp){
     Emp e=   repo.findByEname(emp.getEname()).orElse(null);
     if(e!=null)
     {
         throw  new EmpAlreadyExistsException("Emp with name "+e.getEname()+"Already Exits");
     }
      repo.save(emp);
     return "SuccessFully Inserted Employee Details";
    }

    //Get One employee
    public Emp getEmp(Integer id){
       Emp e= repo.findById(id).orElse(null);
        if(e==null)
        {
            throw  new NoSuchEmpExistsException("Emp with id "+id+"Not Exits");
        }
        return  e;

    }
    //Getting all employee
    public List<Emp> getallEmployee(){
        return  repo.findAll();
    }

    //For Update
    public  String updateEmp(EmpUpdate empUpdate, Integer id){
        Emp e= repo.findById(id).orElse(null);
        if(e==null)
        {
            throw  new NoSuchEmpExistsException("Emp with id "+id+"Not Exits");
        }
        if(empUpdate.getSal()==null && empUpdate.getEname()==null)
        {
            throw   new RuntimeException("empty employee object not allowed !");
        }

        if (empUpdate.getEname()!=null) {
            e.setEname(empUpdate.getEname());
        }
        if (empUpdate.getSal()!=null) {
            e.setSal(empUpdate.getSal());
        }
        repo.save(e);
        return "Employee Update Succesfully";
    }
    // Deletting Employee
    public  String deleteById(Integer id){
        Emp emp=getEmp(id);
        repo.deleteById(id);
        return  "Employee Deleted Successfully";
    }


}
