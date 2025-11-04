public abstract class absHandler {
    protected absHandler nextHandler;

    public void setNextHandle(absHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleRequest(double valor);

    // Nota: Este método private não é usado pelas subclasses,
    // já que elas definem seus próprios métodos canHandle().
    // Isso está funcional, mas em um design orientado a objetos
    // mais clássico, este método seria 'protected' e abstrato.
    private boolean canHandle(double valor) {
        return false;
    }
}