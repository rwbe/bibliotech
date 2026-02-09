package modelo;

/**
 * Classe que representa um Autor
 * @author Ricardo Willian
 */
public class Autor {
    private int id;
    private String nome;
    private String nacionalidade;
    private String biografia;
    
    // Construtor vazio
    public Autor() {
    }
    
    // Construtor completo
    public Autor(String nome, String nacionalidade, String biografia) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.biografia = biografia;
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getNacionalidade() {
        return nacionalidade;
    }
    
    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }
    
    public String getBiografia() {
        return biografia;
    }
    
    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }
    
    @Override
    public String toString() {
        return nome + " (" + nacionalidade + ")";
    }
}
