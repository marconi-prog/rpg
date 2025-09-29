package service;

import model.Personagem;

import java.util.ArrayList;
import java.util.List;

public class PersonagemService {
    List<Personagem> personagems = new ArrayList<>();

    public void adcpersonagem(Personagem p){
        personagems.add(p);
    }
    public boolean removerpersonagem(String nome){
        return personagems.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
    }
}
