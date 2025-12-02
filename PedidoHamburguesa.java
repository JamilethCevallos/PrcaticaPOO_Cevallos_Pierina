public class PedidoHamburguesa extends Pedido implements OperacionesPedido {

    private boolean comboCompleto;
    private int nivelPicante;
    private final double COSTO_DELIVERY = 2.80;

    public PedidoHamburguesa(String cliente, String direccion, double precioBase,
                             boolean comboCompleto, int nivelPicante, boolean delivery) {

        super(cliente, direccion, precioBase, TipoComida.HAMBURGUESA, delivery);
        this.comboCompleto = comboCompleto;
        this.nivelPicante = nivelPicante;
    }

    @Override
    public void mostrarDetallesEspeciales() {
        System.out.println("---- Detalles de Hamburguesa ----");
        System.out.println("Combo completo: " + (comboCompleto ? "Sí" : "No"));
        System.out.println("Nivel de picante: " + nivelPicante);
    }

    @Override
    public void mostrarResumenPedido() {
        System.out.println("Pedido de: " + getCliente());
        System.out.println("Dirección: " + getDireccion());
        System.out.println("Tipo: Hamburguesa");
    }

    @Override
    public double calcularCostoTotal() {
        double costo = getPrecioBase();
        if (comboCompleto) costo += 2.00;
        if (isDelivery()) costo += COSTO_DELIVERY;
        return costo;
    }

    @Override
    public int estimarTiempoEntrega() {
        int tiempo = 15;
        if (isDelivery()) tiempo += 10;
        return tiempo;
    }
}
