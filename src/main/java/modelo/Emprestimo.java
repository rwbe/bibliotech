package modelo;

import java.util.Date;

/**
 * Classe que representa um Empréstimo no sistema
 * @author Ricardo Willian
 */
public class Emprestimo {
    private int id;
    private int idLivro;
    private int idUsuario;
    private String nomeLivro;
    private String nomeUsuario;
    private Date dataEmprestimo;
    private Date dataPrevistaDevolucao;
    private Date dataDevolucao;
    private String status; // EMPRESTADO, DEVOLVIDO, ATRASADO
    private double multa;

    // Construtor vazio
    public Emprestimo() {
        this.dataEmprestimo = new Date();
        this.status = "EMPRESTADO";
        this.multa = 0.0;
    }

    // Construtor completo
    public Emprestimo(int idLivro, int idUsuario, Date dataPrevistaDevolucao) {
        this.idLivro = idLivro;
        this.idUsuario = idUsuario;
        this.dataEmprestimo = new Date();
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.status = "EMPRESTADO";
        this.multa = 0.0;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public Date getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(Date dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }

    // Método para calcular multa (R$ 2,00 por dia de atraso)
    public void calcularMulta() {
        if (dataDevolucao != null && dataDevolucao.after(dataPrevistaDevolucao)) {
            long diffEmMilissegundos = dataDevolucao.getTime() - dataPrevistaDevolucao.getTime();
            long diasAtraso = diffEmMilissegundos / (1000 * 60 * 60 * 24);
            this.multa = diasAtraso * 2.0;
        }
    }

    @Override
    public String toString() {
        return "Empréstimo #" + id + " - Status: " + status;
    }
}
