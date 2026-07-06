package com.system.model;

import com.system.enums.AccountTypes;
import com.system.excpetions.*;
import com.system.util.SimpleSha256;
import com.system.util.Validator;

import java.util.HashMap;

public final class Bank {
    private HashMap<KeyAccount, Client> clients;
    private Client clientLogged;
    private final LoginSystem loginSystem;
    private final String AGENCY_NUMBER_ACCOUNT = "000-1";


    public Bank() {
        this.clients = new HashMap<>();
        loginSystem = new LoginSystem();
        clientLogged = null;
    }

    public Client getClient(KeyAccount keyAccount) {
        return this.clients.get(keyAccount);
    }

    public boolean isHaveClientSystem(KeyAccount keyAccount) {
        return this.clients.containsKey(keyAccount);
    }

    public boolean logIn(String numberAccount, String password) {
        KeyAccount keyAccount = new KeyAccount(AGENCY_NUMBER_ACCOUNT, numberAccount);
        if (isHaveClientSystem(keyAccount)) {
            Client clientTemp = getClient(keyAccount);
            if (loginSystem.isLogin(clientTemp.getPassword(), password)) {
                this.clientLogged = clientTemp;
                return true;
            }
        }
        return false;
    }

    public void registerClient(final String numberAccount, final String name, final String password) throws
            CustomerAlreadyExistsException, NumberAccountInvalidException, DataInvalidException {
        if (!Validator.validateAgencyNumber(numberAccount)) {
            throw new NumberAccountInvalidException("Conta deve seguir o padrao, de exemplo 000-0");
        }
        if(!Validator.validateName(name)){
            throw new DataInvalidException("Nome nao esta correto");
        }
        if(!Validator.validatePassword(password)){
            throw new DataInvalidException("Senha deve ser um numero de 6 digitos");
        }

        KeyAccount keyAccount = new KeyAccount(AGENCY_NUMBER_ACCOUNT, numberAccount);
        if (isHaveClientSystem(keyAccount)) {
            throw new CustomerAlreadyExistsException("Ja existe essa conta no sistema");
        }
        Client client = new Client(AGENCY_NUMBER_ACCOUNT, keyAccount.numberAccount(), name, SimpleSha256.hash(password));
        clients.put(keyAccount, client);
        System.out.printf("O sistema conta agora %s clientes \n", clients.size());
    }

    public void deposit(double value, AccountTypes accountTypes) throws NotLoggedException {
        if (this.clientLogged == null) {
            throw new NotLoggedException("Nao pode depositar se estiver deslogado");
        }
        switch (accountTypes) {
            case SAVINGSACCOUNT -> this.clientLogged.getSavingsAccount().deposit(value);
            case CHECKINGACCOUNT -> this.clientLogged.getCheckingAccount().deposit(value);
        }

    }

    public void withdraw(double value, AccountTypes accountTypes) throws NotLoggedException, WithoutFinancialResourcesException {
        if (this.clientLogged == null) {
            throw new NotLoggedException("Nao pode debitar se estiver deslogado");
        }
        switch (accountTypes) {
            case SAVINGSACCOUNT -> this.clientLogged.getSavingsAccount().withdraw(value);
            case CHECKINGACCOUNT -> this.clientLogged.getCheckingAccount().withdraw(value);
        }
    }

    public void transfer(String numberClientReceiver, AccountTypes accountTypesReceiver, AccountTypes accountTypesTransfer,
                         double value) throws NotFoundClientReceiverException, WithoutFinancialResourcesException, NotLoggedException {

        if(this.clientLogged==null){
            throw new NotLoggedException("Nao pode transferir se estiver deslogado");
        }
        KeyAccount keyAccountReceiver=new KeyAccount(AGENCY_NUMBER_ACCOUNT,numberClientReceiver);
        if(this.clientLogged.getAccountClient().equals(numberClientReceiver)){
            throw new NotFoundClientReceiverException("Nao pode transferir para si mesmo, deve ser para uma outra conta");
        }
        if(!isHaveClientSystem(keyAccountReceiver)){
            throw new NotFoundClientReceiverException("Nao pode transferir para uma conta inexistente");
        }
        Client clientReceiverTransfer= this.getClient(keyAccountReceiver);
        var accountReceiver = switch (accountTypesReceiver) {
            case SAVINGSACCOUNT -> clientReceiverTransfer.getSavingsAccount();
            case CHECKINGACCOUNT -> clientReceiverTransfer.getCheckingAccount();
        };
        var accountTransfer = switch (accountTypesTransfer) {
            case SAVINGSACCOUNT -> this.clientLogged.getSavingsAccount();
            case CHECKINGACCOUNT -> this.clientLogged.getCheckingAccount();
        };
        accountTransfer.transfer(value, accountReceiver);
    }

    public String getViewAmount() throws NotLoggedException {
        if (this.clientLogged == null) {
            throw new NotLoggedException("Nao pode ver dados bancarios se nao estiver logado!");
        }
        return this.clientLogged.getAmount();
    }

    public void exitClient() {
        this.clientLogged = null;
        System.out.println("Deslogado com sucesso!");
    }


}
