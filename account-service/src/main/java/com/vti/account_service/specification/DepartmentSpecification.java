package com.vti.account_service.specification;

import com.vti.account_service.entity.Department;
import com.vti.account_service.form.DepartmentFilterForm;
import org.springframework.data.jpa.domain.Specification;

public class DepartmentSpecification {

    public static Specification<Department> buildWhere(String search, DepartmentFilterForm filterForm) {
        return (root, query, criteriaBuilder) -> {
            return null;
        };
    }
}