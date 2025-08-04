package com.example.setup.util;

import com.example.setup.entity.Account;
import com.example.setup.repository.AccountRepository;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AccountUtil implements ApplicationContextAware {
    @Autowired
    static private AccountRepository accountRepository;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        accountRepository = applicationContext.getBean(AccountRepository.class);
    }


    public static Account getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return accountRepository.findAccountByEmail(email);
    }
}
