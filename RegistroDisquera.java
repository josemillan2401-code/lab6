import com.sun.source.tree.InstanceOfTree;

import java.util.ArrayList;

public class RegistroDisquera {
    private static RegistroDisquera instance;
    private ArrayList<String> nombreArtistas;

    private RegistroDisquera(){
        this.nombreArtistas = new ArrayList<>();
    }

    public static RegistroDisquera getInstance(){
        if(instance == null){
            instance = new RegistroDisquera();
        }
        return instance;
    }
    public void registrarArtista(String nombre){
        nombreArtistas.add(nombre);
    }

    public void mostrarArtistas(){
        for (String nombre : nombreArtistas){
            System.out.println(nombre);
        }
    }

}
