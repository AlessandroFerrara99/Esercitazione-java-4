import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        List<String> listaElementi = new ArrayList<>(List.of(
            "A","D","E","L","E"
        ));

        System.out.println("Lista originale:" + listaElementi);

        listaElementi = rimuoviDuplicati(listaElementi);

        System.out.println("Nuova Lista:" + listaElementi);
    }

    public static <T> List<T> rimuoviDuplicati(List<T> lista){
        List<T> listaSenzaDuplicati = new ArrayList<>();
        for (T elementoGenerico : lista) {
            if (!listaSenzaDuplicati.contains(elementoGenerico)) {
                listaSenzaDuplicati.add(elementoGenerico);
            }
        }
        return listaSenzaDuplicati;
    }
}
