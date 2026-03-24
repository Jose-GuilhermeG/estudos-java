package exemplos;

import exemplos.entities.Funcionario;

import java.util.Scanner;
import java.util.Locale;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;


public class exemplo4 {
    public static Funcionario createFuncionario(Scanner sc , List<Funcionario> listFuncionario){

        Integer id ; 
        String nome ;
        Double salario ;
        System.out.println("Digite o id :");
        id = sc.nextInt();
        sc.nextLine();
        System.out.println("Digite o nome :");
        nome = sc.nextLine();
        System.out.println("Digite o salario :");
        salario = sc.nextDouble();

        return new Funcionario(id , nome , salario);
    }

    public static Funcionario buscarFuncionario(Integer id , List<Funcionario> listFuncionario){
        return listFuncionario.stream().filter(x->x.getId() == id).findFirst().orElse(null);
    }

    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Funcionario> listFuncionario = new ArrayList<Funcionario>();

        int n = sc.nextInt();

        for(int i = 0 ; i <= n ; i++){
            createFuncionario(sc , listFuncionario);
        }

        System.out.println("Busque um funcionario para dar um aumento: ");
        System.out.println("Digite o id :");
        int id = sc.nextInt();
        Funcionario funcionario = buscarFuncionario(id , listFuncionario);
        if(funcionario == null){
            System.out.print("Funcionario não encontrado");
        }else{
            System.out.print("Efetuar aumento: ");
            float aumentoProcentagem = sc.nextFloat();
            funcionario.realizarAumento(aumentoProcentagem);

        }
    }    
}