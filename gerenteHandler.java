public class gerenteHandler extends absHandler {

    @Override
    public void handleRequest(double valor) {
        if (this.canHandle(valor)) {
            System.out.println("Compra autorizada para o Gerente");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(valor);
        }
    }

    private boolean canHandle(double valor) {
        // O limite do gerente deve ser maior que o do comprador
        // e menor que o do diretor (que aprova tudo)
        return (valor > 1000 && valor <= 50000);
    }
}