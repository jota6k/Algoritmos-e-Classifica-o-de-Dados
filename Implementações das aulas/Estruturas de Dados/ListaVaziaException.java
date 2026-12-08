/** Lançada ao tentar remover/consultar elementos de uma estrutura vazia. */
public class ListaVaziaException extends RuntimeException {
    public ListaVaziaException(String mensagem) {
        super(mensagem);
    }
}
