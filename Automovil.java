
package facturaciontallervehiculos;


public class Automovil extends Vehiculo{
    
    public Automovil(int cilindraje, String procedimiento, double costoProcedimiento) {
        super(cilindraje, procedimiento,costoProcedimiento);
        fijarPorcentajeDescuento();
    }
    
    private void fijarPorcentajeDescuento(){
     
        if(Automovil.super.getCilindraje() == 1200 && Automovil.super.getCilindraje() < 2000 ){
           Automovil.super.setDescuento(0.25);
        }
        else if(Automovil.super.getCilindraje() > 1200 || Automovil.super.getCilindraje() < 2000 ){
           Automovil.super.setDescuento(0.15);
        }
        else{
           Automovil.super.setDescuento(0); 
        }
       
        
    }
    
    public String getTipo() {
        return "Automovil";
    }


    
    @Override
    public void setCostoProcedimientoDescuento(double costoProcedimientoDescuento){
        
        double descuento = Automovil.super.getDescuento();
        System.out.println(costoProcedimientoDescuento -(costoProcedimientoDescuento*descuento));               
    }

    
    
    @Override
    public void mostrarInformacion(){
        
        System.out.printf("       Automovil       |");
        super.mostrarInformacion();        
        System.out.printf("   %5.2f         |   %10.2f            |   %10.2f      \n",super.getDescuento(), super.getCostoProcedimiento(),super.getCostoProcedimientoDescuento());
        
        
    }
}
