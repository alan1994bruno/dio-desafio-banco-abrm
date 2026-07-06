package com.system.model.interfaces;

public interface IClient {

    IAccount getSavingsAccount();

    IAccount getCheckingAccount();

    String getAccountClient();

    String getAmount();
}
