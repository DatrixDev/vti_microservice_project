package com.vti.department_service.form;

import com.vti.department_service.entity.Department;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
public class DepartmentFilterForm {
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date createdAt;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date minCreatedAt;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date maxCreateAt;

    private Integer minYear;
    private Department.DepartmentType type;

}
