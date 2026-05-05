import java.util.ArrayList;
import java.util.List;

public class RegistroDisquera {
    public static RegistroDisquera instance = null;
    private List <String> nomArtistas;
    private RegistroDisquera(){
        nomArtistas = new ArrayList<>();
    }
    public static RegistroDisquera getInstance(){
        if (instance == null){
            instance = new RegistroDisquera();
        }
        return instance;
    }
        public void registrarArtista (String nombre){
        nomArtistas.add(nombre);

    }
        public void mostrarArtistas(){
            System.out.println("Artistas registrados");
            for (String nomArtistas : nomArtistas){
                System.out.println("- " + nomArtistas);
            }
        }

}
