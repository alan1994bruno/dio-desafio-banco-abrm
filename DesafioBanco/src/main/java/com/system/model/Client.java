package com.system.model;

import com.system.model.interfaces.IAccount;
import com.system.model.interfaces.IClient;
import java.util.Objects;

public final class Client implements IClient {
    private final String numberAccount;
    private final String name;
    private final String numberBankBranch;
    private final Account checkingBankAccount;
    private final Account savingsAccount;
    private final String password;

    public Client(final String numberBankBranch, final String numberAccount,final String name, final String password) {
        this.numberAccount = numberAccount;
        this.name = name;
        this.numberBankBranch = numberBankBranch;
        this.checkingBankAccount = new CheckingAccount();
        this.savingsAccount = new SavingsAccount();
        this.password = password;
    }

    @Override
    public IAccount getSavingsAccount() {
        return savingsAccount;
    }

    @Override
    public IAccount getCheckingAccount() {
        return checkingBankAccount;
    }

    @Override
    public String getAccountClient() {
        return numberAccount;
    }

    @Override
    public String getAmount() {
        return String.format("""
                Ola %s,
                Saldo da conta corrente: R$ %s
                Saldo da conta poupanca: R$ %s
                """,name,checkingBankAccount.getAmount(),savingsAccount.getAmount());
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(numberAccount, client.numberAccount) && Objects.equals(numberBankBranch, client.numberBankBranch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numberAccount, numberBankBranch);
    }

    public String getPassword(){
        return this.password;
    }
}
