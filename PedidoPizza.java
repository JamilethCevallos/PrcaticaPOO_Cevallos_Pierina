import java.util.Arrays;

public class PedidoPizza extends Pedido implements OperacionesPedido {

    private String tamanio;
    private String[] ingredientesExtras;
    private final double COSTO_DELIVERY = 3.50;

    public PedidoPizza(String cliente, String direccion, double precioBase,
                       String tamanio, String[] ingredientesExtras, boolean delivery) {

        super(cliente, direccion, precioBase, TipoComida.PIZZA, delivery);
        this.tamanio = tamanio;
        this.ingredientesExtras = ingredientesExtras;
    }

    @Override
    public void mostrarDetallesEspeciales() {
        System.out.println("---- Detalles de Pizza ----");
        System.out.println("Tamaño: " + tamanio);
        System.out.println("Ingredientes extras: " + Arrays.toString(ingredientesExtras));
    }

    @Override
    public void mostrarResumenPedido() {
        System.out.println("Pedido de: " + getCliente());
        System.out.println("Dirección: " + getDireccion());
        System.out.println("Tipo: Pizza");
    }

    @Override
    public double calcularCostoTotal() {
        double costo = getPrecioBase();
        costo += ingredientesExtras.length * 0.80;

        if (isDelivery()) costo += COSTO_DELIVERY;

        return costo;
    }

    @Override
    public int estimarTiempoEntrega() {
        int tiempo = 25;
        if (isDelivery()) tiempo += 10;
        return tiempo;
    }
}
