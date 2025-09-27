/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.escolar;

import java.util.ArrayList;

/**
 *
 * @author THIAGO
 */
class Turma {
    private String codigo;
    private String disciplina;
    private ArrayList<Aluno> alunos = new ArrayList<>();

    public Turma(String codigo, String disciplina) {
        this.codigo = codigo;
        this.disciplina = disciplina;
        this.alunos = new ArrayList<>();
    }
    public void adicionarAluno(Aluno aluno){
        this.alunos.add(aluno);
         System.out.println("Aluno: " + aluno.getNome() + "adicionado á turma" + this.codigo);       
    }
    
    public void exibirTurma(){
        System.out.println("======= DADOS DA TURMA =======");
        System.out.println("Código: " + this.codigo);
        System.out.println("Disciplina: " + this.disciplina);
        System.out.println("-------------------------------");
        System.out.println("Alunos Matriculados:");
        if(this.alunos.isEmpty()){
            System.out.println("Nenhum aluno matriculado nesta turma.");
        }else{
            for(Aluno alunos: this.alunos){
                System.out.println("- " + alunos.getNome() + "Matricula: " + alunos.getMatricula());
            }
        }
    }
    
}
