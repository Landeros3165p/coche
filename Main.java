public class Main {
     public static void main(String[] args) {
         
        PedirDatos pd = new PedirDatos();
        int opcion;

        do{
            System.out.println("----- MENU -----");
            System.out.println("1 Crear Auto");
            System.out.println("2 Crear Camión");
            System.out.println("3 Mostrar total de vehículos");
            System.out.println("4 Salir");
            opcion = pd.pedirEntero("Seleccione una opción:");

switch (opcion) {
                case 1:

                String marca = pd.pedirCadena("Marca: ");
                String modelo = pd.pedirCadena("Modelo:");
                int anio = pd.pedirEntero("Año:");
                double precio = pd.pedirDecimal("Precio: ");
                int numerodePuertas = pd.pedirEntero("Número de puertas:");
                String numerodecombustible = pd.pedirCadena("Tipo de combustible:");

                Autos carro = new Autos(marca, modelo, anio, precio, numerodePuertas, numerodecombustible);

                carro.mostrarInfo();
                carro.encender();
                carro.aplicarDescuento();
                carro.tocarClaxon();
                carro.mostrarPuertas();

                    break;

                case 2: 
 String marcaCamion = pd.pedirCadena("Marca: ");
                String modeloCamion = pd.pedirCadena("Modelo: ");
                int anioCamion = pd.pedirEntero("Año: ");
                double precioCamion = pd.pedirDecimal("Precio: ");
                int capacidadCarga = pd.pedirEntero("Capacidad: ");
                int numeroEjes = pd.pedirEntero("Numero de ejes: ");

                Camion camion1 = new Camion(marcaCamion, modeloCamion, anioCamion, precioCamion, capacidadCarga, numeroEjes);

                camion1.mostrarInfo();
                camion1.encender();
                camion1.aplicarDescuento();
                camion1.cargarMercancia();
                camion1.mostrarCapacidad();

                   break;

                case 3:
                    
                System.out.println("Total de vehiculos creados: "+Vehiculo.totalVehiculos);

                  break;

                  case 4:
                    System.out.println("Saliendo del programa...");
                    break;
            
                default:
                    System.out.println("Opción no válida");
                    break;
            } 


        
}while(opcion != 4);

}
}