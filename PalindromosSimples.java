public class PalindromosSimples {
    public String eliminarTexto(String s) {
        return s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    public String eliminarNumeros(String s) {
        return s.replaceAll("[^0-9]", "");
    }

    public boolean ePalindromo(String s) {
        if (s.isEmpty()) {
            return false;
        }

        ProgramaPalindromo dq = new ProgramaPalindromo();
        
        for (char c : s.toCharArray()) {
            dq.adicionarFim(c);
        }

        while (dq.tamanho() > 1) {
            if (dq.removeInicio() != dq.removeFim()){
                return false;
            }
        }
        return true;
    }

    public boolean palindromoDado(String dado) {
        String numeros = eliminarNumeros(dado);
        return ePalindromo(numeros);
    }
}
