import java.util.Arrays;
import java.util.List;

abstract class Validador {
    protected Validador proximo;

    public void setProximo(Validador proximo) {
        this.proximo = proximo;
    }

    public abstract boolean validar(String login, String senha);
}

class ValidadorLogin extends Validador {
    private List<String> loginsCadastrados = Arrays.asList("admin", "luis123", "usuario99");

    @Override
    public boolean validar(String login, String senha) {
        if (!loginsCadastrados.contains(login)) {
            System.out.println("Erro: Login nao cadastrado.");
            return false;
        }
        if (proximo != null) {
            return proximo.validar(login, senha);
        }
        return true;
    }
}

class ValidadorTamanhoMinimo extends Validador {
    @Override
    public boolean validar(String login, String senha) {
        if (senha.length() < 8) {
            System.out.println("Erro: A senha deve ter pelo menos 8 caracteres.");
            return false;
        }
        if (proximo != null) {
            return proximo.validar(login, senha);
        }
        return true;
    }
}

class ValidadorTamanhoMaximo extends Validador {
    @Override
    public boolean validar(String login, String senha) {
        if (senha.length() > 16) {
            System.out.println("Erro: A senha nao deve ter mais de 16 caracteres.");
            return false;
        }
        if (proximo != null) {
            return proximo.validar(login, senha);
        }
        return true;
    }
}

class ValidadorMaiusculo extends Validador {
    @Override
    public boolean validar(String login, String senha) {
        for (char c : senha.toCharArray()) {
            if (Character.isUpperCase(c)) {
                if (proximo != null) {
                    return proximo.validar(login, senha);
                }
                return true;
            }
        }
        System.out.println("Erro: A senha deve possuir pelo menos um caractere maiusculo.");
        return false;
    }
}

class ValidadorMinusculo extends Validador {
    @Override
    public boolean validar(String login, String senha) {
        for (char c : senha.toCharArray()) {
            if (Character.isLowerCase(c)) {
                if (proximo != null) {
                    return proximo.validar(login, senha);
                }
                return true;
            }
        }
        System.out.println("Erro: A senha deve possuir pelo menos um caractere minusculo.");
        return false;
    }
}

class ValidadorNumero extends Validador {
    @Override
    public boolean validar(String login, String senha) {
        for (char c : senha.toCharArray()) {
            if (Character.isDigit(c)) {
                if (proximo != null) {
                    return proximo.validar(login, senha);
                }
                return true;
            }
        }
        System.out.println("Erro: A senha deve possuir pelo menos um numero.");
        return false;
    }
}

class ValidadorEspecial extends Validador {
    @Override
    public boolean validar(String login, String senha) {
        String especiais = "@#$%&*";
        for (char c : senha.toCharArray()) {
            if (especiais.indexOf(c) != -1) {
                if (proximo != null) {
                    return proximo.validar(login, senha);
                }
                return true;
            }
        }
        System.out.println("Erro: A senha deve possuir pelo menos um caractere especial (@, #, $, %, &, *).");
        return false;
    }
}

class ValidadorSequenciaNumerica extends Validador {
    @Override
    public boolean validar(String login, String senha) {
        for (int i = 0; i < senha.length() - 2; i++) {
            char c1 = senha.charAt(i);
            char c2 = senha.charAt(i + 1);
            char c3 = senha.charAt(i + 2);

            if (Character.isDigit(c1) && Character.isDigit(c2) && Character.isDigit(c3)) {
                if (c2 == c1 + 1 && c3 == c2 + 1) {
                    System.out.println("Erro: A senha nao pode possuir 3 numeros consecutivos na sequencia.");
                    return false;
                }
            }
        }
        if (proximo != null) {
            return proximo.validar(login, senha);
        }
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        Validador loginVal = new ValidadorLogin();
        Validador tamMinVal = new ValidadorTamanhoMinimo();
        Validador tamMaxVal = new ValidadorTamanhoMaximo();
        Validador maiusculoVal = new ValidadorMaiusculo();
        Validador minusculoVal = new ValidadorMinusculo();
        Validador numeroVal = new ValidadorNumero();
        Validador especialVal = new ValidadorEspecial();
        Validador sequenciaVal = new ValidadorSequenciaNumerica();

        loginVal.setProximo(tamMinVal);
        tamMinVal.setProximo(tamMaxVal);
        tamMaxVal.setProximo(maiusculoVal);
        maiusculoVal.setProximo(minusculoVal);
        minusculoVal.setProximo(numeroVal);
        numeroVal.setProximo(especialVal);
        especialVal.setProximo(sequenciaVal);

        String loginInformado = "admin";
        String senhaInformada = "Abc159@x";

        System.out.println("Validando login: " + loginInformado + " com a senha: " + senhaInformada);
        boolean sucesso = loginVal.validar(loginInformado, senhaInformada);

        if (sucesso) {
            System.out.println("Sucesso: Login e senha validos!");
        } else {
            System.out.println("Falha: Credenciais invalidas.");
        }
    }
}