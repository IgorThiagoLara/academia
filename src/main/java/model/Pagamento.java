package model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;

@Entity
@Table(name = "pagamentos")
public class Pagamento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "aluno_id", nullable = false)
    private Aluno aluno;

    @Temporal(TemporalType.DATE)
    @Column(name = "data_pagamento")
    private Date dataPagamento;

    @Temporal(TemporalType.DATE)
    @Column(name = "data_vencimento", nullable = false)
    private Date dataVencimento;

    @Column(nullable = false)
    private Double valor;

    @Column(name = "forma_pagamento", nullable = false, length = 50)
    private String formaPagamento; // Dinheiro, Cartão, Pix, Boleto

    @Column(nullable = false, length = 20)
    private String status; // PAGO, PENDENTE, ATRASADO

    // Construtores
    public Pagamento() {
        this.status = "PENDENTE";
    }

    public Pagamento(Aluno aluno, Date dataVencimento, Double valor, String formaPagamento) {
        this.aluno = aluno;
        this.dataVencimento = dataVencimento;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.status = "PENDENTE";
    }

    // Método auxiliar para gerar próxima data de vencimento
    public static Date gerarProximoVencimento(Date dataBase, int diasAFrente) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(dataBase);
        cal.add(Calendar.DAY_OF_MONTH, diasAFrente);
        return cal.getTime();
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Date getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(Date dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public Date getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(Date dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Pagamento{" +
                "id=" + id +
                ", aluno=" + (aluno != null ? aluno.getNome() : "null") +
                ", dataVencimento=" + dataVencimento +
                ", dataPagamento=" + dataPagamento +
                ", valor=" + valor +
                ", formaPagamento='" + formaPagamento + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}