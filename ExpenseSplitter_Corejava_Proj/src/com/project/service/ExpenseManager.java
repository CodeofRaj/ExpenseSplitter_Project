package com.project.service;

import java.util.ArrayList;

import java.util.List;
import java.util.Map;

import com.project.model.Expense;
import com.project.model.User;

public class ExpenseManager {
	private List<User> users = new ArrayList<>();
	private List<Expense> expenses = new ArrayList<>();
	private SplitCalculator calculator = new SplitCalculator();
	
	/////////////////////////////////////////////////////////////////////
	public void addUser(String name)
	{
		users.add(new User(name));
		
	}
	
	
	///////////////////////////////////////////////////////////////////
	public void addExpense(String username,double amount)
	{
		User paidBy = null;
		for(User u : users)
		{
			if(u.getName().equalsIgnoreCase(username))
			{
				paidBy = u;
				break;
				
			}
		}
		
		
		if (paidBy != null) {
            expenses.add(new Expense(paidBy,amount));
        } else {
            System.out.println("❌ User not found: " +username );
        }
    }
	
	
	/////////////////////////////////////////////
	public void showBalance()
	{
		Map<User, Double> balances = calculator.calulateBalance(users, expenses);
		System.out.println("\n 💰 Final Balances:");
		
		for(Map.Entry<User, Double> entry : balances.entrySet())
		{
			System.out.printf("%s : %.2f\n", entry.getKey().getName(),entry.getValue());
			
		}
		
		System.out.println("\n Settlement Suggestions:");
		suggestSettlements(balances);
		
	}
	
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	private void suggestSettlements(Map<User, Double> balances)
	{
		List<User> debtors = new ArrayList<>();
		List<User> creditors = new ArrayList<>();
		//store karnya sathi ke debator ani creditor che paise kiti  zale
		
		for(User u : balances.keySet())
		{
			double bal = balances.get(u);
			if(bal < 0) debtors.add(u);
			else if(bal > 0) creditors.add(u);
			
		}
		
		

        int i = 0, j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            User debtor = debtors.get(i);
            User creditor = creditors.get(j);

            double amount = Math.min(-balances.get(debtor), balances.get(creditor));

            System.out.printf("%s pays %.2f to %s\n",
                    debtor.getName(), amount, creditor.getName());

            balances.put(debtor, balances.get(debtor) + amount);
            balances.put(creditor, balances.get(creditor) - amount);

            if (balances.get(debtor) == 0) i++;
            if (balances.get(creditor) == 0) j++;
        }
    }
}
