package com.vti.department_service.specification.department;

import com.vti.department_service.entity.Department;
import com.vti.department_service.form.DepartmentFilterForm;
import org.springframework.data.jpa.domain.Specification;

public class DepartmentSpecification {

    public static Specification<Department> buildWhere(String search, DepartmentFilterForm filterForm) {
        return (root, query, criteriaBuilder) -> {
            return null;
        };
    }
}