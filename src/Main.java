import java.util.Arrays; // Necesario para Arrays.asList()
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*no se usaria scanner ya que este metodo toma un valor por valor,
 necesitamos una lista que agrega y no que reemplace sus valores*/
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("hola que tal ingresa tu lista de verbos pe");
        String ListaDeVerbos = sc.nextLine();
        //un array se crea asi String[] o int[] xd = new String[10] le dice cuantos elementos tendra el array y para
        // agregar elementos al array xd[1] = 10 accedo a su indice y asignarle un valor
        String[] arrayDePalabras = ListaDeVerbos.split("\\s+");
        /*
        * aqui abajo creamos una lista array, es lo mismo que un array pero dinamico,lo que hacemos es asignarle ya un
        * valor a su parametro el cual seria un array estatico pero el cual usa un metodo .asList para tomar un array
        * y volverlo su banco de datos, utiliza la misma variable donde se encuentra el array pero ya no se consideraria
        * array si no que una listaArray pero con inmutabilidad asi que el que le dara mutabilidad sera ArrayList que cree
        * que esa lista array es una copia pero en realidad es el original
        * tener en cuenta que arrayList no acepta arrays solo collections
        * */
        List<String> verbosList = new ArrayList<>(Arrays.asList(arrayDePalabras));

        /*for (String i; List.size() <= 10 ; List.add(i)) {
            System.out.println("ingresa el verbo que agregaras");
            i = sc.nextLine();
        }*/

        System.out.println("Lista normal");
        /*for (int i = 0; i = 10; i++) {
            System.out.println(List.get(i));
        }*/

        for (String i : verbosList) {
            System.out.println(i);
        }

        Collections.shuffle(verbosList);
        System.out.println("Lista aletoria");
        for (String i : verbosList) {
            System.out.println(i);
        }

        verbosList.clear();

        System.out.println("Adios pe");
    }
}