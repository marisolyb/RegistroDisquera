public class Main {
    public static void main (String []args ){
        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("Aurora");
        departamentoMarketing.registrarArtista("Ariana Grande");

        departamentoProduccion.registrarArtista("The Strokes");

        departamentoProduccion.mostrarArtistas();
        System.out.println("Misma instancia?");
        System.out.println(departamentoMarketing == departamentoProduccion);

    }
}
