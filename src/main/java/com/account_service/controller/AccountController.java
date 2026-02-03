package com.account_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.account_service.entity.Account;
import com.account_service.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	
	@Autowired
	AccountService accountService;
	
	@GetMapping("/{customerId}")
	public Account getAccount(@PathVariable("customerId")  Long customerId) {
		return accountService.getAccountByCustomerId(customerId);
	}
	

}
