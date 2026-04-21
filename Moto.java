
package facturaciontallervehiculos;


public class Moto extends Vehiculo{

    
    
    public Moto(int cilindraje, String procedimiento, double costoProcedimiento) {
        super(cilindraje, procedimiento, costoProcedimiento);        
        fijarPorcentajeDescuento(); 
        
    }
    
    
    private void fijarPorcentajeDescuento(){
        if(Moto.super.getCilindraje() <= 125  ){
            Moto.super.setDescuento(0.20);
        }
        else{
         Moto.super.setDescuento(0.10);
        }
        
        
    }
    
    public String getTipo() {
        return "Moto";
    }


    
    
    @Override
    public void setCostoProcedimientoDescuento(double costoProcedimientoDescuento){
 
        double descuento = Moto.super.getDescuento();
        
        super.setCostoProcedimientoDescuento(costoProcedimientoDescuento -(costoProcedimientoDescuento*descuento));
  
    }
   

    @Override
    public void mostrarInformacion(){
        
        System.out.printf("         Moto          |");
        super.mostrarInformacion();        
        System.out.printf("   %5.2f         |   %10.2f            |   %10.2f      \n",super.getDescuento(), super.getCostoProcedimiento(),super.getCostoProcedimientoDescuento());
        
        
    }
    
}
