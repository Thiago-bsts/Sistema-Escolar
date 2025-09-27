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
public class Professor extends Funcionario {
    private String codigo;
    private String disciplina;
    private static int contador = 1;
    private List<Aluno> alunos = new ArrayList<>();

    public Professor(String disciplina, String nome, String cpf) {
        super(nome, cpf, "Professor(a)");
        this.disciplina = disciplina;
        this.alunos = new ArrayList();
        this.codigo = String.format("%03d", contador);
        contador++;
    }
    
    public void adicionarAluno(Aluno aluno){
        this.alunos.add(aluno);
                System.out.println("Aluno " + aluno.getNome() + "adicionado á turma" +this.codigo);
    }
    
    public void exibirTurma(){
    System.out.println("=====DADOS DA TURMA=====");
    System.out.println("Codigo: " + this.codigo);
    System.out.println("Disciplina: " + this.disciplina);
    System.out.println("-------------------------------");
    System.out.println("Alunos Matriculados:");
        if(alunos.isEmpty()){
            System.out.println("Nenhum aluno cadastrado nesta turma.");
        }else {
            for( Aluno aluno : alunos){
                System.out.println("- " + aluno.getNome() + "matricula: " + aluno.getMatricula() );
            }
        }
    }
    
    public void setDisciplina(String disciplinaPrincipal) {
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }
    
    
    
    @Override
    public void mostrarTipo(){
        System.out.println("Sou um professor");
    }
  
}
