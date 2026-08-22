package com.vti.department_service.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class DepartmentDTO {
    private String name;
    private String type;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Data createDate;

    private List<AccountDTO> accounts;

//    @Data
//    @AllArgsConstructor
//    static class AccountDTO {
//        @JsonProperty("accountId")
//        private int id;
//        private String username;
//    }

}
