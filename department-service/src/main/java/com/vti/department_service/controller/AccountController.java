package com.vti.department_service.controller;

import com.vti.department_service.dto.AccountDTO;
import com.vti.department_service.entity.Account;
import com.vti.department_service.service.IAccountService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "api/v1/account")
public class AccountController {
    private final IAccountService acService;
    private final ModelMapper modelMapper;
    @GetMapping
    public List<AccountDTO> getListAccount() {
        List<Account> accounts = acService.getListAccounts();

        List<AccountDTO> listAccountDTO = modelMapper.map (
                accounts,new TypeToken<List<AccountDTO>>() {}.getType()
        );
        return listAccountDTO;
    }
}
