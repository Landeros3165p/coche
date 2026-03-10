public class Vehiculo{
    //variables privadas
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    protected double newprecio;
    public static int totalVehiculos=0;

    //constructor vacio
    public Vehiculo(){
        totalVehiculos++;
    }

    //constructor con parametros
    public Vehiculo(String marca, String modelo, int anio, double precio){
        this.marca=marca;
        this.modelo=modelo;
        this.anio=anio;
        this.precio=precio;
        totalVehiculos++;
    }

 //getters
    public String getMarca() {
    return marca;
    }

    public String getModelo() {
      return modelo;
    }

    public int getAnio() {
      return anio;
    }

    public double getPrecio() {
      return precio;}


    //metodo para mostrar info
     public void mostrarInfo(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Precio: " + precio);
    }
//metodo para mostrar que vehiculo esta encendido
    public void encender(){
        System.out.println("El vehículo " + marca + " ha sido encendido");
    }

    //metodo para aplicar descuento
    public void aplicarDescuento(){
        newprecio = precio*0.90;
        System.out.println("El nuevo precio es de: "+newprecio);
    }

}