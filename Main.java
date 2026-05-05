public class Main {
    public static void main (String[] args){

        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

       departamentoMarketing.registrarArtista("The Weeknd");
       departamentoMarketing.registrarArtista("Dua Lipa");
       departamentoProduccion.registrarArtista("Rosalía");

       departamentoMarketing.mostrarArtistas();

       System.out.println(departamentoMarketing == departamentoProduccion);
    }
}
