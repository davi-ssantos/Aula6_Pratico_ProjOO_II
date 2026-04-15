// Complemento: Chantilly
public class Chantilly extends DecoradorBebida {

    public Chantilly(Bebida bebida) {

        super(bebida);
    }

    @Override
    public String getDescricao() {

        return bebida.getDescricao() + ", Chantilly";
    }

    @Override
    public double getCusto() {

        return bebida.getCusto() + 1.50;
    }
}
