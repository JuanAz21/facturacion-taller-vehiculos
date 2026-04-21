
package facturaciontallervehiculos;


public class Vehiculo {
    
    
    private int cilindraje;
    private String procedimiento; 
    private double  costoProcedimiento;     
    private double descuento; 
    private double  costoProcedimientoDescuento;     

    public Vehiculo(int cilindraje, String procedimiento, double costoProcedimiento) {
        this.cilindraje = cilindraje;
        this.procedimiento = procedimiento;
        this.costoProcedimiento = costoProcedimiento;
        
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public String getProcedimiento() {
        return procedimiento;
    }

    public double getCostoProcedimiento() {
        return costoProcedimiento;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public void setCostoProcedimientoDescuento(double costoProcedimientoDescuento) {
        this.costoProcedimientoDescuento = costoProcedimientoDescuento;
    }

    public double getCostoProcedimientoDescuento() {
        return costoProcedimientoDescuento;
    }

    
    
    public void setCostoProcedimiento(double costoProcedimiento) {
        
        this.costoProcedimiento = costoProcedimiento;
    }
    
    public void mostrarInformacion(){
        
        System.out.printf("%10d    | %20s       |",this.cilindraje, this.procedimiento);
        
    }
    
    public String getTipo() {
    return "Vehiculo";
}
    
}
