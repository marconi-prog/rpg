package model;

public class Personagem {
    String nome;
    int idade;
    String classe;
    int vida;

    public Personagem(String nome, int idade, String classe, int vida){
        this.nome = nome;
        this.classe = classe;
        this.idade = idade;
        this.vida = vida;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }
    public String toString(){
        return nome + " - " + " classe " + " - " + "vida";
    }
}
