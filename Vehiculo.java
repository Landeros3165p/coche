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

    //metodo para mostrar info
     public void mostrarInfo(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Precio: " + precio);
    }









}