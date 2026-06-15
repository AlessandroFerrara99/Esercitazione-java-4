import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        List<Person> people = new ArrayList<>(List.of(
            new Person("Davide", "Davidovic", 21),
            new Person("Alessandro", "Alessandrovic", 34),
            new Person("Adele", "Adelinis", 25),
            new Person("Rossella", "Rossellinis", 29)
        ));

        System.out.println("==============================");
        System.out.println("Ecco la lista dei tuoi amici:");
        for (Person person : people) {
            System.out.println(person.dumpPerson());
        }
        System.out.println("==============================");

        int indice = -1;
        boolean indiceValido = false;

        while (!indiceValido) { 
            System.out.println("Chi vuoi sostituire dalla lista? (inserisci un indice tra 0 e " + (people.size() - 1) + ")");
            indice = input.nextInt();
            input.nextLine();

            if (indice >= 0 && indice < people.size()) {
                indiceValido = true;
            } else {
                System.out.println("Errore: Indice non trovato. Per favore, riprova.");
            }
        }

        System.out.println("Inserisci il nuovo nome:");
        String newName = input.nextLine();

        System.out.println("Inserisci il nuovo cognome:");
        String newSurname = input.nextLine();

        System.out.println("Inserisci l'età:");
        int newAge = input.nextInt();
        input.nextLine();

        System.out.println("");
        people.set(indice, new Person(newName, newSurname, newAge));
        System.out.println("==============================");
        System.out.println("Ecco la nuova lista dei tuoi amici:");
        for (Person person : people) {
            System.out.println(person.dumpPerson());
        }
        System.out.println("==============================");

        input.close();
    }
}
