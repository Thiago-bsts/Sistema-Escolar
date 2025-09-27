/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.escolar;


import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author THIAGO
 */
public class Aluno extends Pessoa{
    private String matricula;
    private List<Double> notas ;

    public Aluno(String matricula, String nome, String cpf) {
        super(nome, cpf);
        this.matricula = matricula;
        this.notas = new ArrayList<>();
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public void adicionarNota(Double nota){
        this.notas.add(nota);
    }
    
    public void mostrarBoletim(){
    System.out.println("Boletim do Aluno: " + getNome());
    if(notas.isEmpty()){
        System.out.println("Notas não cadastradas");
    } else {
        System.out.println("Notas:");
        for(Double nota : notas){
           System.out.println(nota);
        }
    }
}
    
    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Matrícula: " + matricula);
    }
    @Override
    public void mostrarTipo() {
        System.out.println("Sou um aluno");
    }

    
    
}
