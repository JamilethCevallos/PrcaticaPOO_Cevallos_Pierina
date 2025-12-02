import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<OperacionesPedido> pedidos = new ArrayList<>();

        pedidos.add(new PedidoPizza(
                "Jamileth Cevallos", "Codesa", 8.75,
                "Mediana", new String[]{"Queso extra", "Salami"}, true));

        pedidos.add(new PedidoHamburguesa(
                "Moises Alcivar", "Julio Estupiñan", 6.50,
                true, 3, false));

        pedidos.add(new PedidoHamburguesa(
                "Josue Cevallos", "Centro", 10,
                true, 2, true));

        pedidos.add(new PedidoPizza(
                "Mathias Freire", "Tolita", 5,
                "Pequeña", new String[]{"Salami extra", "Queso"}, false));



        for (OperacionesPedido p : pedidos) {
            p.mostrarResumenPedido();


            ((Pedido) p).mostrarDetallesEspeciales();

            System.out.println("Total del pedido: $" + p.calcularCostoTotal());
            System.out.println("Tiempo estimado de entrega: " + p.estimarTiempoEntrega() + " min");
            System.out.println("Deliviry: " + ((Pedido) p).isDelivery());
            System.out.println("----------------------------------");
        }
    }
}
