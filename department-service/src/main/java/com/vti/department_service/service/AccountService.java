package com.vti.department_service.service;

import com.vti.department_service.entity.Account;
import com.vti.department_service.repository.IAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService{

    private final IAccountRepository acRepository;
    @Override
    public List<Account> getListAccounts() {
        return acRepository.findAll();
    }

}
