
package facturaciontallervehiculos;

import java.util.ArrayList;
import java.util.List;


public class Facturador {
    
    private List<Vehiculo> listaVehiculos; 
    private String titulo; 
    private double totalFacturado; 
            
        
    public Facturador() {
           
        listaVehiculos = new ArrayList<>(); 
        titulo = "    Tipo de vehiculo   |"+
                "  Cilindraje  |"+
                "      Procedimiento         |"+
                "   Descuento     |"+
                "   Costo Procedimiento   |"+
                "  Procedimiento Con Descuento  ";
        totalFacturado=0; 
                
    }
    
    public void agregarFactura(Vehiculo vehiculo){
        
        vehiculo.setCostoProcedimientoDescuento(vehiculo.getCostoProcedimiento());
        listaVehiculos.add(vehiculo); 
        
        System.out.println(titulo);
        vehiculo.mostrarInformacion();
        System.out.println("\n\n");
            
    }
    
   public void buscarFacturasTipo(String tipoVehiculo){
    
    System.out.println(titulo);
    totalFacturado = 0;
    
    for (Vehiculo v : listaVehiculos){
        if(v.getTipo().equalsIgnoreCase(tipoVehiculo)){
            totalFacturado += v.getCostoProcedimientoDescuento();
            v.mostrarInformacion();
        }
    }
    
    System.out.printf("Total facturado: %1.2f %n", totalFacturado);
    System.out.println("\n\n");
}
    
    public void mostrarTodasFacturas(){
        
        System.out.println(titulo);
        totalFacturado =0; 
        
         for (Vehiculo v : listaVehiculos ){
             
             totalFacturado += v.getCostoProcedimientoDescuento();
             
            v.mostrarInformacion();
        }

        
        System.out.printf("Total facturado: %1.2f %n",totalFacturado);
        System.out.println("\n\n");
    }
    
    
    
}
