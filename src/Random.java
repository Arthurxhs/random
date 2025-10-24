import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class Random {

    public void Randomizar() {
        String verb = "";
        ArrayList<String> List = new ArrayList<String>();

        for (String i = verb; List.size() <= 10 ; List.add(i)) {
            System.out.println(verb);
        }

        System.out.println("Lista normal");
        System.out.println(List);

        Collections.shuffle(List);
        System.out.println("Lista aletoria");
        System.out.println(List);

        List.clear();
    }
}
