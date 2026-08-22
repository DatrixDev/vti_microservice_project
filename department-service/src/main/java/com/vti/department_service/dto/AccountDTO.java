package com.vti.department_service.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
public class AccountDTO {
     private int id;
     private String username;
     private String departmentName;


}
