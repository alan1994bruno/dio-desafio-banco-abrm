package com.system.util;



public final class SimpleSha256 {

    private SimpleSha256() {}

    //todo: cripotografar senha
    public static String hash(String password) {
        return password;
    }

    //todo: comparar hash de senhas
    public static boolean verify(String password, String storedHash) {
        return password.equals(storedHash);
    }
}
