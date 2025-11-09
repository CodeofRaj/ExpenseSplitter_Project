package com.project.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.project.model.Expense;
import com.project.model.User;

public class SplitCalculator {

	
	public Map<User,Double> calulateBalance(List<User> users,List <Expense>expenses)
	{
		Map<User,Double> balances = new HashMap<>();
		
		//Initialize all balance as 0
		for(User user : users)
		{
			balances.put(user,0.0);
			
		}
		//total spent
		
		double total = 0;
		for(Expense e : expenses)
		{
			total = total + e.getAmount();
			
		}
		
		double share = total / users.size();
		///////////////////////////////////////////////////////////////////////////
		//update Balances
		for(Expense e : expenses)
		{
			User paidBy = e.getPaidby();
			balances.put(paidBy, balances.get(paidBy) + e.getAmount() - share);
			
		}
		return balances;
		
	}
}
