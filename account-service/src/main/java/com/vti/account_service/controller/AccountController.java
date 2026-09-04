package com.vti.account_service.controller;

import com.vti.account_service.dto.AccountDTO;
import com.vti.account_service.entity.Account;
import com.vti.account_service.service.IAccountService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "api/v1/accounts")
public class AccountController {
    @Value("${greeting.text}")
    private String greetingText;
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
    @GetMapping("/hello")
    public String hello(){
        return greetingText;
    }

    public Account getAccount(@PathVariable final int id) {
        Account account = acService.findAccountById(id);
    }
}
