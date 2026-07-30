package model;

abstract public class Funcionario {
    protected int id;
    protected String nome;

    public Funcionario(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public abstract boolean batePonto();

    public abstract int limiteHoraExtra();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " { id=" + id + ", nome='" + nome + "' }";
    }
}
