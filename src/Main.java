import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        String archivo = "empleados.dat";

        ArrayList<Empleado> lista = new ArrayList<>();
        lista.add(new Empleado("Juan", 1,300));
        lista.add(new Empleado("Marta", 2, 600));

        Escritor escritor = new Escritor();
        Lector lector = new Lector();

        try{
            escritor.guardar(lista,archivo);
            System.out.println("Empleados guardados");

            ArrayList<Empleado> empleados= lector.leer(archivo);

            System.out.println("Empleados:");
            for (Empleado empleado: empleados){
                System.out.println(empleado);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}