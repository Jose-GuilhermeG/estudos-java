package aulas.services;

import java.util.ArrayList;

public class PrintService<T> {
    private final ArrayList<T> list;

    public PrintService(){
        list = new ArrayList<>();
    }

    public void addValue(T value){
        list.add(value);
    }

    public T first(){
        if(list.isEmpty()){
            throw new IllegalStateException("List is empty");
        }
        return list.get(0);
    }

    public void print(){
        System.out.println(list);
    }
    
}