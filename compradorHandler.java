public class compradorHandler extends absHandler {

    @Override
    public void handleRequest(double valor) {
        if (this.canHandle(valor)) {
            System.out.println("Compra autorizada para o Comprador");
        } else if (nextHandler != null) {
            // Garante que não haverá NullPointerException se a cadeia for mal configurada
            nextHandler.handleRequest(valor);
        }
    }

    private boolean canHandle(double valor) {
        return (valor <= 1000);
    }
}