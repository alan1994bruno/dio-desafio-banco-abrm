package com.system.model.interfaces;

import com.system.excpetions.WithoutFinancialResourcesException;

public interface IAccount {

    void deposit(double value);

    void withdraw(double value) throws WithoutFinancialResourcesException;

    void transfer(double value, IAccount account) throws WithoutFinancialResourcesException;

    double getAmount();

}
