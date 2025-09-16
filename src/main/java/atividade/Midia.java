package atividade;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public abstract class Midia{
    private long id;
    private String titulo;
    private int anoLancamento;
    private String classificacaoIndicativa;
    private LocalDate dataAquisicao;
    private String observacoes;

    public abstract String getInformacoes();

    public Midia(long id, String titulo, int anoLancamento, String classificacaoIndicativa, LocalDate dataAquisicao, String observacoes){
        this.id = id;
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
        this.classificacaoIndicativa = classificacaoIndicativa;
        this.dataAquisicao = dataAquisicao;
        this.observacoes = observacoes;
    }


}