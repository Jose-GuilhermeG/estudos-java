package exemplos;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class exemplo3 {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();

        list.add("Teste");
        list.add("Alex");
        list.add("Joao");

        list.add(0,"jose Guilherme");

        list.removeIf(x->x.charAt(0) == 'T');

        List<String> listJ = list.stream().filter(x->x.toLowerCase().charAt(0) == 'j').collect(Collectors.toList());


        for(String name : list){
            System.out.println(name);

        };

        System.out.println("-----------------");

        for(String name : listJ){
            System.out.println(name);

        };

    }
}