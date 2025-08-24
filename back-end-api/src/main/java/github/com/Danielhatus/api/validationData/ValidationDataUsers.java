package github.com.Danielhatus.api.validationData;

import org.springframework.stereotype.Component;

@Component
public class ValidationDataUsers {

    public Boolean validationNullOrEmpty(String name,String password,String confirmPasword,String email){
        if (name != null && !name.isBlank()
                && password != null && !password.isBlank()
                && confirmPasword != null && !confirmPasword.isBlank()
                && email != null && !email.isBlank()) {
            return true;
        }
        else{
        return false;
        }

    }

    public Boolean validationIsEmailCorrect(String email) {
        // Remove todos os espaços
        String newEmail = email.replace(" ", "");

        // Arrays de caracteres válidos
        char[] alphabet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        char[] numbers = "0123456789".toCharArray();
        char[] especialCaracters = "!#$%&'*+/=?^_`{|}~-".toCharArray();

        int atIndex = newEmail.indexOf('@');

        // Verifica se existe exatamente um '@' e não está no início
        if (atIndex <= 0 || atIndex != newEmail.lastIndexOf('@')) {
            return false;
        }

        // Verifica que o domínio (após '@') tem pelo menos 2 caracteres
        if (newEmail.length() - atIndex <= 2) {
            return false;
        }

        // Verifica que o último caractere não é ponto
        if (newEmail.charAt(newEmail.length() - 1) == '.') {
            return false;
        }

        // Verifica o caractere antes do '@'
        char beforeAt = newEmail.charAt(atIndex - 1);
        boolean validBeforeAt = false;

        for (char c : alphabet) if (c == beforeAt) validBeforeAt = true;
        for (char c : numbers) if (c == beforeAt) validBeforeAt = true;
        for (char c : especialCaracters) if (c == beforeAt) validBeforeAt = true;

        if (!validBeforeAt) {
            return false;
        }

        return true; // passou por todas as verificações
    }

    public Boolean isValidName(String name) {
        name = name.trim();
        if (name.length() < 2 || name.length() > 50) return false;
        if (!name.matches("[a-zA-ZÀ-ÿ ]+")) return false;
        if (name.contains("  ")) return false; // evita espaços duplos
        return true;
    }

    public Boolean passwordIsValid(String password, String confirmPassword) {
        if (!password.equals(confirmPassword)) return false;
        if (password.length() < 8 || password.length() > 30) return false;
        return true;
    }

}
