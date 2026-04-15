// Montagem de bebidas combinando complementos de forma dinâmica
public class Main {

    public static void main(String[] args) {

        // Café Expresso sem complementos
        Bebida pedido1 = new CafeExpresso();
        System.out.println(pedido1.getDescricao() + " -> R$ " + pedido1.getCusto());

        // Cappuccino com Chantilly e Canela
        // Cada new adiciona um complemento a bebida em questão
        Bebida pedido2 = new CafeExpresso();
        pedido2 = new Chantilly(pedido2);
        pedido2 = new Canela(pedido2);
        System.out.println(pedido2.getDescricao() + " -> R$ " + pedido2.getCusto());

        // Chá com Leite
        Bebida pedido3 = new Cha();
        pedido3 = new Leite(pedido3);
        System.out.println(pedido3.getDescricao() + " -> R$ " + pedido3.getCusto());
    }
}
