package com.vti.account_service.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class  DepartmentDTO {
    private String name;
    private String type;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Data createDate;

    private List<AccountDTO> accounts;
//
}
