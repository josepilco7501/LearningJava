public class enumChatGPT {
    enum EstadoPedido {
        NUEVO("El pedido ha sido creado"),
        PROCESANDO("El pedido está en proceso"),
        ENVIADO("El pedido fue enviado"),
        ENTREGADO("El pedido fue entregado");

        private String descripcion;

        // Constructor privado (siempre lo es en enums)
        EstadoPedido(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }


        public static void main(String[] args) {
            EstadoPedido estado = EstadoPedido.ENVIADO;

            System.out.println("Estado: " + estado);
            System.out.println("Descripción: " + estado.getDescripcion());
        }


}
