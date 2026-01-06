package com.employee.DTO;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import lombok.Data;
;


@Data
public class EmpUpdate {
    @Size(min = 1,message = "Ename can't be empty")
    private String ename;
    @Min(value = 10000, message = "salary atleast 10000")
    private Double sal;
}
