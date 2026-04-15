// Decorador base — todos os complementos herdam daqui
// Implementando bebida, pode ser tratado igual qualquer bebida
public abstract class DecoradorBebida implements Bebida {

    // Guarda a bebida que vai ganhar complementos
    protected Bebida bebida;

    public DecoradorBebida(Bebida bebida) {

        this.bebida = bebida;
    }

    // As subclasses sobrescrevem a descrição adicionando os complementos
    @Override
    public String getDescricao() {

        return bebida.getDescricao();
    }

    @Override
    public double getCusto() {

        return bebida.getCusto();
    }
}
