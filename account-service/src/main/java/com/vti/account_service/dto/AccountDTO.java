package com.vti.account_service.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AccountDTO {
     private int id;
     private String username;
     private String lastname;
     private String role;
     private String departmentName;
     private int departmentId;


}
