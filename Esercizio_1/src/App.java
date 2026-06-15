
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        List<Person> people = new ArrayList<>();

        people.add(new Person("Alessandro", "Ferrara", 26));
        people.add(new Person("Antonio", "Benito", 67));
        people.add(new Person("Nicola", "Abaticchio", 28));
        people.add(new Person("Federica", "Lacornetta", 91));

        List<Person> peopleEvenAge = new ArrayList<>();

        System.out.println("-> Lista persone:");
        for (Person person : people) {
            if (person.getAge() % 2 == 0) {
                peopleEvenAge.add(person);   
            }
            System.out.println("Nome: " + person.getName() + " Cognome: " + person.getSurname() + " Età: " + person.getAge());    
        }
        System.out.println("==========================================");
        System.out.println("-> Lista persone con età pari:");
        for (Person person : peopleEvenAge) {
            System.out.println("Nome: " + person.getName() + " Cognome: " + person.getSurname() + " Età: " + person.getAge());  
        }
    }
}