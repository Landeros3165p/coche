public class Autos extends Vehiculo{
    //variables protected
    protected int numerodePuertas;
    protected String tipodeCombustible;

    //constructores
     public Autos(String marca, String modelo, int anio, double precio, int numerodePuertas, String tipodeCombustible){
        super(marca, modelo, anio, precio);

        this.numerodePuertas = numerodePuertas;
        this.tipodeCombustible = tipodeCombustible;
    }
     public void tocarClaxon(){
        System.out.println("El auto " + getMarca() + " toca el claxon");
    }

    public void mostrarPuertas(){
        System.out.println("Número de puertas: " + numerodePuertas);
    }
    
}
