package com.system.model;

import com.system.excpetions.WithoutFinancialResourcesException;
import com.system.model.interfaces.IAccount;

public abstract class Account implements IAccount {
    private double amount;


    @Override
    public void deposit(double value) {
        amount+=value;
    }

    @Override
    public void withdraw(double value) throws WithoutFinancialResourcesException {
        if(value>amount){
            throw new WithoutFinancialResourcesException("Sem recursos para fazer está operação!");
        }
        amount-=value;
    }

    @Override
    public void transfer(double value, IAccount account) throws WithoutFinancialResourcesException {
        withdraw(value);
        account.deposit(value);
    }

    public double getAmount() {
        return amount;
    }
}
