/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Pedido {
    protected String cliente;
    protected String fecha;
    protected Double subtotal;

    public Pedido(){
        
    }
    
    public Pedido(String cliente, String fecha, Double subtotal) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.subtotal = subtotal;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
            
        this.subtotal = subtotal;
       
    }

    
    public String mostrarInfo() {
        return "Resumen: \n" + "cliente: " + cliente + "\n fecha: " + fecha + "\n subtotal: " + subtotal + "\n";
    }
    
    
    
    
    
    
}
