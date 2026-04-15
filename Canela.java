// Complemento: Canela
public class Canela extends DecoradorBebida {

    public Canela(Bebida bebida) {

        super(bebida);
    }

    @Override
    public String getDescricao() {

        return bebida.getDescricao() + ", Canela";
    }

    @Override
    public double getCusto() {

        return bebida.getCusto() + 0.50;
    }
}
