public class diretorHandler extends absHandler {

    @Override
    public void handleRequest(double valor) {
        if (this.canHandle(valor)) {
            System.out.println("Compra autorizada para o Diretor");
        }
        // É o fim da cadeia, então não há 'else' para
        // chamar nextHandler.handleRequest
    }

    private boolean canHandle(double valor) {
        // O diretor aprova qualquer valor que chega a ele
        // (neste caso, > 50000)
        return true;
    }
}