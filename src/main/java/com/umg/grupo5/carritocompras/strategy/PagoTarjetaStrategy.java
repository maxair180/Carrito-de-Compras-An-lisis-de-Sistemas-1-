package com.umg.grupo5.carritocompras.strategy;

public class PagoTarjetaStrategy implements EstrategiaPago {
    private String nombreTitular;
    private String numeroTarjeta;

    public PagoTarjetaStrategy(String nombreTitular, String numeroTarjeta) {
        this.nombreTitular = nombreTitular;
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago de Q" + monto + " con Tarjeta de Crédito/Débito.");
        System.out.println("Validando tarjeta de: " + nombreTitular + " (Nro: ****-****-****-" + numeroTarjeta.substring(numeroTarjeta.length() - 4) + ")");
        // Simulamos que la transacción fue exitosa
        System.out.println("¡Pago con Tarjeta aprobado con éxito!");
        return true;
    }
}