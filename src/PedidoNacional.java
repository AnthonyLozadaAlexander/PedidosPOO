/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class PedidoNacional extends Pedido {
    private String provincia;
    private double IvaPorcentaje;
    private double descuentoPorcentaje;
    
    
    public PedidoNacional(){
        
    }

    public PedidoNacional(String provincia, double IvaPorcentaje, double descuentoPorcentaje) {
        this.provincia = provincia;
        this.IvaPorcentaje = IvaPorcentaje;
        this.descuentoPorcentaje = descuentoPorcentaje;
    }

    public PedidoNacional(String provincia, double IvaPorcentaje, double descuentoPorcentaje, String cliente, String fecha, Double subtotal) {
        super(cliente, fecha, subtotal);
        this.provincia = provincia;
        this.IvaPorcentaje = IvaPorcentaje;
        this.descuentoPorcentaje = descuentoPorcentaje;
    }

    public double getIvaPorcentaje() {
        return IvaPorcentaje;
    }

    public void setIvaPorcentaje(double IvaPorcentaje) {
        this.IvaPorcentaje = IvaPorcentaje;
    }
    
    
    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public double getDescuentoPorcentaje() {
        return descuentoPorcentaje;
    }

    public void setDescuentoPorcentaje(double descuentoPorcentaje) {
        if(descuentoPorcentaje < 0){
            this.descuentoPorcentaje = 0;
        }
        this.descuentoPorcentaje = descuentoPorcentaje / 100;
    }
    
    public double calcularDescuento(){
        return getSubtotal() * getDescuentoPorcentaje();
    }
    
    public double calcularBase(){
        return getSubtotal() - calcularDescuento();
    }
    
    public double calcularIVA(){
        return calcularBase() * getIvaPorcentaje();
    }
    
    public double calcularTotal(){
        double subtotal = getSubtotal();
        double descuento = subtotal * descuentoPorcentaje;
        double base = subtotal - descuento;
        double iva = base * IvaPorcentaje;
        double total = base + iva;
        
        return total;
    }
    
    @Override
    public String mostrarInfo(){
        String info = super.mostrarInfo();
        return info + " Provincia: " + getProvincia() + "\n Porcentaje Iva: " + IvaPorcentaje + "\n Porcentaje Descuento: " + calcularDescuento() + "\n Total: " + calcularTotal();
    }
    
}
