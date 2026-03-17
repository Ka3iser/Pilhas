import com.ebac.pilhas.Pilhas;

public class Main {
    public static void main(String[] args) {

        Pilhas pilha = new Pilhas(3);

        pilha.empilhar("Darksouls 1");
        pilha.empilhar("Darksouls 2");
        pilha.empilhar(21);
        pilha.empilhar(27.83);

        pilha.MostrarPilha();

        pilha.Desempilhar();
        pilha.Desempilhar();
        pilha.Desempilhar();
        pilha.Desempilhar();
        pilha.Desempilhar();


    }
}
