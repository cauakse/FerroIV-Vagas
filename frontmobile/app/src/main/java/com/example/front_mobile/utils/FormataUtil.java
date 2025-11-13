package com.example.front_mobile.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/**
 * formatação e validação de campos
 */
public class FormataUtil {
    public static TextWatcher mascaraCpf(final EditText editText) {
        return new TextWatcher() {
            boolean isUpdating;
            String old = "";

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (isUpdating) {
                    isUpdating = false;
                    return;
                }

                String str = unmask(s.toString());
                String mascara = "";

                if (str.length() > 11) {
                    str = str.substring(0, 11);
                }

                int i = 0;
                for (char m : "###.###.###-##".toCharArray()) {
                    if (m != '#' && str.length() > old.length()) {
                        mascara += m;
                        continue;
                    }
                    try {
                        mascara += str.charAt(i);
                    } catch (Exception e) {
                        break;
                    }
                    i++;
                }

                isUpdating = true;
                editText.setText(mascara);
                editText.setSelection(mascara.length());
            }

            @Override
            public void afterTextChanged(Editable s) {
                old = s.toString();
            }
        };
    }

    public static TextWatcher mascaraTelefone(final EditText editText) {
        return new TextWatcher() {
            boolean isUpdating;
            String old = "";

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (isUpdating) {
                    isUpdating = false;
                    return;
                }

                String str = unmask(s.toString());
                String mascara = "";

                if (str.length() > 11) {
                    str = str.substring(0, 11);
                }

                int i = 0;
                String formato = str.length() <= 10 ? "(##) ####-####" : "(##) #####-####";
                
                for (char m : formato.toCharArray()) {
                    if (m != '#' && str.length() > old.length()) {
                        mascara += m;
                        continue;
                    }
                    try {
                        mascara += str.charAt(i);
                    } catch (Exception e) {
                        break;
                    }
                    i++;
                }

                isUpdating = true;
                editText.setText(mascara);
                editText.setSelection(mascara.length());
            }

            @Override
            public void afterTextChanged(Editable s) {
                old = s.toString();
            }
        };
    }

    public static String unmask(String s) {
        return s.replaceAll("[^0-9]", "");
    }

    public static boolean validaCpf(String cpf) {
        cpf = unmask(cpf);

        if (cpf.length() != 11) {
            return false;
        }

        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        try {
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += Character.getNumericValue(cpf.charAt(i)) * (10 - i);
            }
            int primeiroDigito = 11 - (soma % 11);
            if (primeiroDigito >= 10) primeiroDigito = 0;

            if (primeiroDigito != Character.getNumericValue(cpf.charAt(9))) {
                return false;
            }

            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += Character.getNumericValue(cpf.charAt(i)) * (11 - i);
            }
            int segundoDigito = 11 - (soma % 11);
            if (segundoDigito >= 10) segundoDigito = 0;

            return segundoDigito == Character.getNumericValue(cpf.charAt(10));

        } catch (Exception e) {
            return false;
        }
    }

    public static boolean validaEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        return email.matches(emailPattern);
    }

    public static boolean validaTelefone(String telefone) {
        String telefoneNumeros = unmask(telefone);
        return telefoneNumeros.length() >= 10 && telefoneNumeros.length() <= 11;
    }

    public static boolean validaNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        return nome.trim().split("\\s+").length >= 2; // nome e sobrenome
    }
}

