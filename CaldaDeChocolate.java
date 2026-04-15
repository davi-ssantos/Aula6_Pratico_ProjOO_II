// Complemento: Calda de Chocolate
public class CaldaDeChocolate extends DecoradorBebida {

    public CaldaDeChocolate(Bebida bebida) {

        super(bebida);
    }

    @Override
    public String getDescricao() {

        return bebida.getDescricao() + ", Calda de Chocolate";
    }

    @Override
    public double getCusto() {

        return bebida.getCusto() + 2.00;
    }
}
