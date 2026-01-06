package com.employee.Controller;

import com.employee.DTO.EmpUpdate;
import com.employee.Entity.Emp;

import com.employee.Service.EmpService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmpController {
    @Autowired
    private EmpService empService;

    @PostMapping("/add")
    public  String addEmp(@RequestBody @Valid Emp emp){
         return empService.addEmp(emp);
    }


    @GetMapping
    public List<Emp>  getallEmployee(){
        return  empService.getallEmployee();
    }


    @GetMapping("{empId}")
    public Emp getEmp(@PathVariable Integer empId){
        return  empService.getEmp(empId);

    }

    @PutMapping("/update/{empId}")
    public  String updateEmp( @Valid @RequestBody EmpUpdate empUpdate, @PathVariable Integer empId){
         return empService.updateEmp(empUpdate,empId);
    }

    @DeleteMapping("/delete/{id}")
    public  String deleteById(@PathVariable Integer empId){
        return  empService.deleteById(empId);
    }





}
