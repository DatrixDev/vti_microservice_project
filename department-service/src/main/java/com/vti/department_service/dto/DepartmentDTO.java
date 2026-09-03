package com.vti.department_service.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {
    private int id;
    private String name;
    private String type;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate;

    private List<AccountDTO> accounts;
//    }

}
