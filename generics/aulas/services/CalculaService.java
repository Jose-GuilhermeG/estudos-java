package aulas.services;

import java.util.ArrayList;
import java.lang.IllegalStateException;

public class CalculaService{
    public static <T extends Comparable<T>> T max(ArrayList<T> list){

        if(list.isEmpty()) throw new IllegalStateException("list can't be empty");

        T max = list.get(0);


        for(T item : list){
            if(item.compareTo(max) > 0){
                max = item;
            }
        }

        return max;
    };
}