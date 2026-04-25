package org.ted.bankapplication.controller;

import org.springframework.web.bind.annotation.*;
import org.ted.bankapplication.model.BankAccount;
import org.ted.bankapplication.repository.primary.BankAccountRepository;
import org.ted.bankapplication.service.AccountService;

import java.math.BigDecimal;

@RestController
@RequestMapping("/bank_account")
public class AccountController {

    private BankAccountRepository accountRepository;
    private AccountService accountService;

    public AccountController(BankAccountRepository accountRepository, AccountService accountService) {
        this.accountRepository = accountRepository;
        this.accountService = accountService;
    }

    @GetMapping("/{id}")
    public BankAccount getAccount(@PathVariable long id) {
        return accountRepository.findById(id).get();
    }

    @PostMapping
    public BankAccount createAccount(@RequestBody BankAccount account) {
        return accountRepository.save(account);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable long id) {
        accountRepository.deleteById(id);
    }

    @PatchMapping
    public BankAccount deposit(@RequestParam BankAccount account,@RequestParam BigDecimal amount) {
        return accountService.deposit(account, amount);
    }

    @PatchMapping
    public BankAccount withdraw(@RequestParam BankAccount account,@RequestParam  BigDecimal amount) {
        return accountService.withdraw(account, amount);
    }

    @PatchMapping
    public void transferMoney(@RequestParam BankAccount from,@RequestParam BankAccount to,@RequestParam BigDecimal amount) {
        accountService.transferMoney(from,to,amount);
    }
}
