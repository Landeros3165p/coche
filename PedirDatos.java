import java.util.Scanner;
    public class PedirDatos{

        private final Scanner sc;

    public PedirDatos(){
        this.sc = new Scanner(System.in);

    }

public PedirDatos(Scanner sc){
    this.sc = sc;}

    public String pedirCadena(String mensaje){
        while(true){
            System.out.println(mensaje+":");
            String cadenaTemporal = sc.nextLine().trim();
            if(!cadenaTemporal.isEmpty()){
                return cadenaTemporal;
            }
            System.out.println("Entrada no válida. Por favor, ingrese un valor no vacío.");
        }
        
    }
    public int pedirEntero(String mensaje){
return pedirEntero(mensaje, 1, Integer.MAX_VALUE);
        
    }
    public int pedirEntero(String mensaje, int min, int max){
        while(true){
            System.out.println(mensaje+":");
            try{
                int numeroTemporal = sc.nextInt();
                if(numeroTemporal >= min && numeroTemporal <= max){
                    sc.nextLine(); // Consumir el salto de línea
                    return numeroTemporal;
                }
                System.out.println("Valor fuera de rango. Por favor, ingrese un valor entre " + min + " y " + max);
            }catch(NumberFormatException e){
                System.out.println("Entrada no válida. Por favor, ingrese un número entero.");
            }
            }
        }
        public double pedirDecimal(String mensaje){
       return pedirDecimal(mensaje, 0.01, Double.MAX_VALUE);
        }
        public double pedirDecimal(String mensaje, double min, double max){
            while(true){
                System.out.println(mensaje+":");
                try{
                    double numeroTemporal = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                    if(numeroTemporal >= min && numeroTemporal <= max){
                        return numeroTemporal;
                    }
                    System.out.println("Valor fuera de rango. Por favor, ingrese un valor entre " + min + " y " + max);
                }catch(NumberFormatException e){
                    System.out.println("Entrada no válida. Por favor, ingrese un número decimal.");
                }
            }
        }
    

        public char PedirCaracter(String mensaje) {
        while (true) {
            System.out.println(mensaje + ": ");
            String input = sc.nextLine().trim();
            if (input.length() == 1){
                return input.charAt(0);
            }
                System.out.println("Error: ingresa un solo carácter");
        
    }
}
public boolean pedirBooleanoTrueFalse(String mensaje) {
        while (true) {
            System.out.println(mensaje + " (true/false): ");
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("true"))
                return true;
            if (input.equals("false"))
                return false;
            System.out.println("Error: responde 'true' o 'false'");
     
    }
    }
        }

 