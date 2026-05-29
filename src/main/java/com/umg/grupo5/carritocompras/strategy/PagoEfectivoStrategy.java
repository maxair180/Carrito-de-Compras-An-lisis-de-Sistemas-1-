package com.umg.grupo5.carritocompras.strategy;

public class PagoEfectivoStrategy implements EstrategiaPago {
    private String numeroBoleta;

    public PagoEfectivoStrategy(String numeroBoleta) {
        this.numeroBoleta = numeroBoleta;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago de Q" + monto + " mediante Transferencia/Efectivo.");
        System.out.println("Verificando el número de boleta/referencia: " + numeroBoleta);
        // Simulamos la validación del depósito
        System.out.println("¡Depósito verificado e ingresado al sistema!");
        return true;
    }
}