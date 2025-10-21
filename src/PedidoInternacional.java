/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class PedidoInternacional extends Pedido{
    private String pais;
    private double PorcentajeArancel;
    private double flete;
    
    public PedidoInternacional(){
        
    }

    public PedidoInternacional(String pais, double PorcentajeArancel, double flete) {
        this.pais = pais;
        this.PorcentajeArancel = PorcentajeArancel;
        this.flete = flete;
    }

    public PedidoInternacional(String pais, double PorcentajeArancel, double flete, String cliente, String fecha, Double subtotal) {
        super(cliente, fecha, subtotal);
        this.pais = pais;
        this.PorcentajeArancel = PorcentajeArancel;
        this.flete = flete;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public double getPorcentajeArancel() {
        return PorcentajeArancel;
    }

    public void setPorcentajeArancel(double PorcentajeArancel) {
        if(PorcentajeArancel < 0) this.PorcentajeArancel = 0;
        this.PorcentajeArancel = PorcentajeArancel / 100;
    }

    public double getFlete() {
        return flete;
    }

    public void setFlete(double flete) {
        if(flete < 0){
            this.flete = 0;
        }
        this.flete = flete;
    }
    
    public double calcularPorcentajeArancel(){
        return getSubtotal() * getPorcentajeArancel();
    }
    
    public double calcularTotal(){
        double arancelPorcentaje = subtotal * PorcentajeArancel;
        double subtotal = getSubtotal();
        return subtotal + arancelPorcentaje + flete;
    }
    
    @Override
    public String mostrarInfo(){
        String info = super.mostrarInfo();
        return info + "\nPais: " + getPais() + "\nPorcentaje Arancel: " + PorcentajeArancel + "\nArancel: " + calcularPorcentajeArancel() + "\nTotal: " + calcularTotal() + "\n";
    }
    
}
