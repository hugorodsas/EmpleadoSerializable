import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Escritor {
    public void guardar(ArrayList<Empleado> empleados, String archivo) throws Exception{
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))){
            oos.writeObject(empleados);
        }
    }
}
