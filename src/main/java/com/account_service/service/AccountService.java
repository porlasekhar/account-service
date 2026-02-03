package com.account_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.account_service.entity.Account;

@Service
public class AccountService {
	
	private static List<Account> accounts = new ArrayList<>();
	
	static {
		Account a1 = new Account();
		a1.setAccountId(5001L);
		a1.setCustomerId(101L);
		a1.setAccountType("SAVINGS");
		a1.setBalance(60000.00);
		
		Account a2 = new Account();
		a2.setAccountId(5002L);
		a2.setCustomerId(102L);
		a2.setAccountType("CURRENT");
		a2.setBalance(30000.00);
		
		accounts.add(a1);
		accounts.add(a2);
		
	}
	
	public Account getAccountByCustomerId(Long customerId) {
		return accounts.stream().filter(a->a.getCustomerId().equals(customerId))
				.findFirst().orElseThrow(() -> new RuntimeException("Account Not Found"));
	}
	
	



}
