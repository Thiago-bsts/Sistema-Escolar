/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema.escolar;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author THIAGO
 */
/**
     * @param args the command line arguments
     */
public class SistemaEscolar {
    ArrayList<Pessoa> listaPessoas = new ArrayList<>();
    ArrayList<Turma> listaTurmas = new ArrayList<>();
    
    private Scanner sc = new Scanner(System.in);

    public SistemaEscolar() {
        this.listaPessoas = new ArrayList();
        this.listaTurmas = new ArrayList();
    }
    public void executar() {
    int opcao;
    boolean sair = false;

    while (!sair) {
        opcao = menuPrincipal(); 

        switch (opcao) {
            case 1:
                cadastrarAluno();
                break;
            case 2:
                cadastrarProfessor();
                break;
            case 3:
                cadastrarFuncionario();
                break;
            case 4:
                criarturma();
                break;
            case 5:
                listaPessoas();
                break;
            case 6:
                listarTurmas();
                break;
            case 7:
                cadastrarNotaAluno();
                break;
            case 8:
                mostraBoletimAluno();
                break;
            case 9:
                sair = true;
                System.out.println("Saindo do sistema...");
                break;
            default:
                System.out.println("Opção inválida! Tente novamente.");
        }
    }
}
    private int menuPrincipal(){
        System.out.println("\n===== MENU DO SISTEMA ESCOLAR =====");
        System.out.println("1. Cadastrar Aluno");
        System.out.println("2. cadastrar Professor");
        System.out.println("3. Cadastrar Funcionário");
        System.out.println("4. Criar Turma e Adicionar Alunos");
        System.out.println("5. Listar Todas as Pessoas");
        System.out.println("6. Listar Todas as Turmas");
        System.out.println("7. Cadastrar Nota para Aluno");
        System.out.println("8. Mostrar Boletim de Aluno");
        System.out.println("9. Sair");
        System.out.println("Escolha uma opcao:");
        return sc.nextInt();
        
    }
    
    private void cadastrarAluno(){
        sc.nextLine();
        System.out.println("--- Cadastro de Aluno ---");
        System.out.println("Digita o nome:");
        String nome = sc.next();
        System.out.println("Digite o CPF:");
        String cpf = sc.next();
        System.out.println("Digite a matrícula:");
        String matricula = sc.next();
        
        Aluno novoAluno = new Aluno(matricula, nome, cpf);
        listaPessoas.add(novoAluno);
        System.out.println("Aluno cadastrado com sucesso!");
        
    }
    
      private void cadastrarProfessor(){
          sc.nextLine();
        System.out.println("--- Cadastro de Professor ---");
        System.out.println("Digita o nome:");
        String nome = sc.nextLine();
        System.out.println("Digite o CPF:");
        String cpf = sc.nextLine();
        System.out.println("Digite a Disciplina:");
        String disciplina = sc.nextLine();
    
        
        Professor novoProfessor = new Professor(disciplina, nome, cpf);
        listaPessoas.add(novoProfessor);
        System.out.println("Professor cadastrado com sucesso!");
    }
    
     private void cadastrarFuncionario(){
        System.out.println("--- Cadastro de Professor ---");
        sc.nextLine();
        System.out.println("Digita o nome:");
        String nome = sc.nextLine();
        System.out.println("Digite o CPF:");
        String cpf = sc.nextLine();
        System.out.println("Digite a Cargo:");
        String cargo = sc.nextLine();
    
        
        Funcionario novoFuncionario = new Funcionario(nome, cpf, cargo);
        listaPessoas.add(novoFuncionario);
        System.out.println("Funcionario cadastrado com sucesso!");
    }
     
     private void criarturma(){
         System.out.println("--- Criação de Turma ---");
         sc.nextLine();
         System.out.println("Digite o codigo da turma:");
         String codigo = sc.nextLine();
         System.out.println("Digite a disciplina da turma");
         String disciplina = sc.nextLine();
          
         Turma novaTurma = new Turma(codigo, disciplina);
         listaTurmas.add(novaTurma);
         System.out.println("Turma criada com sucesso!, agora adicione alunos.");
         
         String adicionarMais = "S";
             while(adicionarMais.equalsIgnoreCase("S")){
               System.out.println("Digitar a matricula do aluno para adicionar a turma (ou 'fim' para parar):");
               String matProcurada = sc.nextLine();
               
               if(matProcurada.equalsIgnoreCase("fim")){
                    break;
                }    
               
               Aluno alunoEncontrado = null;
               
               for(Pessoa pessoa : listaPessoas){
                   if(pessoa instanceof Aluno){
                       Aluno alunoAtual = (Aluno) pessoa;
                       
                       if(alunoAtual.getMatricula().equals(matProcurada)){
                           alunoEncontrado = alunoAtual ;
                           break;
                       }
                   }
               }
               if (alunoEncontrado != null){
                   novaTurma.adicionarAluno(alunoEncontrado);
               }else{
                   System.out.println("Aluno com a matricula: " + matProcurada +"nao encontrado.");
               }
             }     
     }
     
     private void listaPessoas(){
         System.out.println("\n===== LISTA DE PESSOAS CADASTRADAS =====");
         sc.nextLine();
         if(this.listaPessoas.isEmpty()){
             System.out.println("Nenhuma pessoa cadastrada no sistema.");
         }else{
             for(Pessoa pessoa : this.listaPessoas){
                 pessoa.mostrarDados();
                 pessoa.mostrarTipo();
                 
                 System.out.println("----------------");
                 
             }
         }
     }
    
    private void listarTurmas(){
        System.out.println("\n==== LISTA DE TURMAS CRIADAS ====");
        sc.nextLine();
        if(this.listaTurmas.isEmpty()){
            System.out.println("Nenhuma turma criada no sistema.");
        }else{
            for(Turma turma : this.listaTurmas){
                turma.exibirTurma();
                System.out.println("=========================");
            }
        }
    } 
     private void cadastrarNotaAluno(){
        System.out.println("--- Cadastrar Nota ---");
        sc.nextLine();
        System.out.println("Digite a matricula do aluno:");
        String matProcurada = sc.next();
        
        Aluno alunoEncontrado = null;
        for(Pessoa pessoa : this.listaPessoas){
            if(pessoa instanceof Aluno){
                Aluno alunoAtual = (Aluno)pessoa;
                if(alunoAtual.getMatricula().equalsIgnoreCase(matProcurada)){
                    alunoEncontrado = alunoAtual;
                    break;
                }
            }
        }
         if(alunoEncontrado != null){
             System.out.println("Digite a nota a ser adicionada para " + alunoEncontrado.getNome() + ":");
             double nota = 0;
             try{
                 nota = Double.parseDouble(sc.next());
             } catch (NumberFormatException e){
                 System.out.println("Digie u valor desimal ex: 7.5");
                 return ;
             }
             alunoEncontrado.adicionarNota(nota);
             System.out.println("Nota cadastrada com sucesso!");
         }else{
             System.out.println("Aluno com a matricula " + matProcurada + "nao encontrado.");
         }
        
     }
     
     private void mostraBoletimAluno(){
         System.out.println("--- Exibir boletim ---");
         sc.nextLine();
         System.out.println("Digite a matricula do aluno:");
         String matProcurada = sc.nextLine();
         
         Aluno alunoEncontrado = null;
         for(Pessoa pessoa : this.listaPessoas){
             if(pessoa instanceof Aluno){
                 Aluno alunoAtual = (Aluno)pessoa;
             if(alunoAtual.getMatricula().equals(matProcurada) ){
                 alunoEncontrado = alunoAtual;
                 break;
             }
            }
         }
         
         if(alunoEncontrado != null){
             alunoEncontrado.mostrarBoletim();
         }else{
             System.out.println("Aluno com a matricula " + matProcurada + "não encontrado.");
         }
     }
     
    
    public static void main(String[] args) {
         SistemaEscolar sistema = new SistemaEscolar();
         sistema.executar();
    }
    
   
    
}
