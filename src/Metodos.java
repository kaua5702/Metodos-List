import java.util.ArrayList;
import java.util.List;

public class Metodos {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Nome 1");
        names.add("Nome 2");
        names.add("Nome 3");
        names.add("Nome 4");

        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        System.out.println(names.indexOf("Nome 2"));

        System.out.println(names.contains("Nome 4"));
    }

}
