package prova;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Cadastro {
    
    private Set<String> cpfsCadastrados; 
    
  
    private Map<String, Pessoa> cadastroPessoas; 

    public Cadastro() {
        this.cpfsCadastrados = new HashSet<>();
        this.cadastroPessoas = new HashMap<>();
    }

 
    public boolean cadastrar(String nome, String cpf) {
        if (cpfsCadastrados.contains(cpf)) {
            return false; 
        }

        Pessoa novaPessoa = new Pessoa(nome, cpf);
        
       
        cpfsCadastrados.add(cpf); 
        cadastroPessoas.put(cpf, novaPessoa);
        
        return true;
    }

   
    public Pessoa localizar(String cpf) {
        return cadastroPessoas.get(cpf);
    }

    
    public boolean remover(String cpf) {
        if (cadastroPessoas.containsKey(cpf)) {
            // Remove do Map e do Set
            cadastroPessoas.remove(cpf);
            cpfsCadastrados.remove(cpf); 
            return true;
        }
        return false;
    }
}