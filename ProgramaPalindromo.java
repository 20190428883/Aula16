public class ProgramaPalindromo {
    public class No {
        char dado;
        No ant, prox;
        No(char d) { 
            dado = d; 
        }
    }

    No ini, fim;

    public void adicionarInicio(char c) {
        No n = new No(c);
        if (ini == null) {
            ini = fim = n;
        }
        else { 
            n.prox = ini; 
            ini.ant = n; 
            ini = n; 
        }
    }

    public void adicionarFim(char c) {
        No n = new No(c);
        if (fim == null) {
            ini = fim = n;
        }
        else { 
            fim.prox = n; 
            n.ant = fim; 
            fim = n; 
        }
    }

    public char removeInicio() {
        char x = ini.dado;
        ini = ini.prox;
        if (ini != null) {
            ini.ant = null;
        }
        else fim = null;
        return x;
    }

    public char removeFim() {
        char x = fim.dado;
        fim = fim.ant;
        if (fim != null) {
            fim.prox = null;
        }
        else ini = null;
        return x;
    }

    public int tamanho() {
        int t = 0;
        for (No p = ini; p != null; p = p.prox) {
            t++;
        }
        return t;
    }
}



