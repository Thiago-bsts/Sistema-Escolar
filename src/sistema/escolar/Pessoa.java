/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.escolar;

/**
 *
 * @author THIAGO
 */
abstract class Pessoa {
    private String nome;
    private String cpf;
    

    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        
    }
   
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }


    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

  
    
    public void mostrarDados(){
       System.out.println("---- Dados da Pessoa ----");
       System.out.println("Nome: " + nome);
       System.out.println("CPF: " + cpf);
       
   }
    public abstract void mostrarTipo();
      
}
