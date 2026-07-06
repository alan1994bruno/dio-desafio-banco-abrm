package com.system.controller;

import com.system.excpetions.*;
import com.system.model.Bank;
import com.system.util.FormatNumber;

import java.math.BigDecimal;
import java.util.Scanner;

import static com.system.enums.AccountTypes.CHECKINGACCOUNT;
import static com.system.enums.AccountTypes.SAVINGSACCOUNT;

public class ControllerSystemBank {
    private final Bank bank = new Bank();
    Scanner inputSystem;


    public ControllerSystemBank(Scanner sc) {
        this.inputSystem = sc;
    }

    public void actionSystem() {
        try {
            System.out.println("""
                    (1)- Cadastrar no sistema!
                    (2)- Logar no Sistema!
                    (3)- Finalizar o Sistema!
                    """);
            int operation = inputSystem.nextInt();
            inputSystem.nextLine();
            switch (operation) {
                case 1 -> {
                    System.out.println("Informe seu nome:");
                    String name = inputSystem.nextLine();
                    //todo: no futuro pode aumentar as agências
                    //System.out.println("Informe o numero da agencia:");
                    //String numberBankBranch = inputSystem.nextLine();
                    System.out.println("Informe o numero do cliente:");
                    String numberClient = inputSystem.nextLine();
                    System.out.println("Informe a senha de 6 digitos numericos");
                    String password = inputSystem.nextLine();
                    bank.registerClient(numberClient, name, password);
                }
                case 2 -> {
                    //todo: no futuro pode aumentar as agências
                    //System.out.println("Informe o numero da agencia:");
                    //String numberBankBranch = inputSystem.nextLine();
                    System.out.println("Informe o numero do cliente:");
                    String numberClient = inputSystem.nextLine();
                    System.out.println("Informe a senha de 6 digitos numericos");
                    String password = inputSystem.nextLine();
                    if (bank.logIn(numberClient, password)) {
                        System.out.println("Voce entrou no sistema com sucesso!");
                        try {
                            actionSystemClient();
                        } catch (Exception e) {
                            System.out.println("Ocorreu uma falha no sistema! Tente novamente!");
                        }
                    } else {
                        System.out.println("Nao foi possivel fazer login");
                    }

                }
                case 4 -> {
                    System.out.println("O caixa está sendo desligado....");
                    System.exit(0);
                }
                default -> System.out.println("Opcao invalida");
            }
        } catch (NumberAccountInvalidException | CustomerAlreadyExistsException | DataInvalidException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado no sistema!");
        }

    }

    public void actionSystemClient() {
        try {
            boolean exit = true;
            while (exit) {

                System.out.println("""
                        (1)- Voce quer depositar!
                        (2)- Voce quer sacar!
                        (3)- Voce quer transfirir para outra conta?
                        (4)- Voce quer ver o saldo das contas?
                        (5)- Voce quer sair do sistema!
                        """);
                int operation = inputSystem.nextInt();
                inputSystem.nextLine();
                switch (operation) {
                    case 1 -> {
                        actionDeposit();
                    }
                    case 2 -> {
                        actionWithdraw();
                    }
                    case 3 -> {
                        actionTransfer();
                    }
                    case 4 -> {
                        actionViewAmount();
                    }
                    case 5 -> {
                        bank.exitClient();
                        exit = false;
                    }
                    default -> System.out.println("Entrada invalida!");
                }

            }
            actionSystem();
        } catch (NotFoundClientSystemException | NotFountBankBranchException | WithoutFinancialResourcesException |
                 NotFoundClientReceiverException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {

            System.out.println("Falha inesperada no sistema");
        }
    }


    private void actionDeposit() throws NotLoggedException {
        System.out.println("""
                (1)- Voce quer depositar em sua conta corrente!
                (2)- Voce quer depositar em sua conta poupanca!""");
        int accountType = inputSystem.nextInt();
        inputSystem.nextLine();
        System.out.println("Insira o valor do deposito!");
        BigDecimal value = inputSystem.nextBigDecimal();
        inputSystem.nextLine();
        switch (accountType) {
            case 1 -> {
                bank.deposit(FormatNumber.formatMoney(value), CHECKINGACCOUNT);
            }
            case 2 -> {
                bank.deposit(FormatNumber.formatMoney(value), SAVINGSACCOUNT);
            }
        }
        actionSystemClient();
    }


    private void actionWithdraw() throws WithoutFinancialResourcesException, NotLoggedException {
        System.out.println("""
                (1)- Você quer sacar de sua conta corrente!
                (2)- Você quer sacar de em sua conta poupança!""");
        int accountType = inputSystem.nextInt();
        inputSystem.nextLine();
        System.out.println("Insira o valor de retirada!");
        BigDecimal value = inputSystem.nextBigDecimal();
        inputSystem.nextLine();
        switch (accountType) {
            case 1 -> {
                bank.withdraw(FormatNumber.formatMoney(value), CHECKINGACCOUNT);
            }
            case 2 -> {
                bank.withdraw(FormatNumber.formatMoney(value), SAVINGSACCOUNT);
            }
        }
        actionSystemClient();
    }


    private void actionTransfer() throws NotFoundClientSystemException, NotFountBankBranchException, WithoutFinancialResourcesException, NotFoundClientReceiverException, NotLoggedException {
        System.out.println("""
                (1)- Voce quer transferir para uma conta corrente!
                (2)- Voce quer transferir para uma conta poupanca!""");
        int accountType = inputSystem.nextInt();
        inputSystem.nextLine();
        System.out.println("Insira o valor de transferencia!");
        BigDecimal value = inputSystem.nextBigDecimal();
        inputSystem.nextLine();
        //todo: futuramente expandir agências
        //System.out.println("Informe o numero da agencia de quem vai receber a transferencia:");
        //String numberBankBranch = inputSystem.nextLine();
        System.out.println("Informe o numero do cliente de quem vai receber a transferencia:");
        String numberClient = inputSystem.nextLine();
        System.out.println("""
                (1)- Voce quer retirar da sua conta corrente!
                (2)- Voce quer retirar da uma conta poupanca!
                """);
        int accountTypeClientCurrent = inputSystem.nextInt();
        inputSystem.nextLine();
        if (accountTypeClientCurrent < 1 || accountTypeClientCurrent > 2) {
            System.out.println("Nao existe esse tipo de conta, operacao invalidada!");
            actionSystemClient();
            return;
        }
        switch (accountType) {
            case 1 -> {
                bank.transfer(numberClient, CHECKINGACCOUNT, accountTypeClientCurrent == 1 ? CHECKINGACCOUNT : SAVINGSACCOUNT, FormatNumber.formatMoney(value));
            }
            case 2 -> {
                bank.transfer(numberClient, SAVINGSACCOUNT, accountTypeClientCurrent == 1 ? CHECKINGACCOUNT : SAVINGSACCOUNT, FormatNumber.formatMoney(value));
            }
        }
        actionSystemClient();
    }

    private void actionViewAmount() throws NotLoggedException {
        System.out.println(bank.getViewAmount());
        actionSystemClient();
    }
}
