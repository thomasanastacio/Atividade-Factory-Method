package Documentos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Planilha implements Documento {

    private String nomeArquivo;
    private LocalDateTime dataGeracao;
    private int numeroLinhas;

    public Planilha() {
        this.nomeArquivo = "relatorio_" + System.currentTimeMillis() + ".xlsx";
        this.dataGeracao = LocalDateTime.now();
        this.numeroLinhas = 1000; // exemplo
    }

    @Override
    public void gerar() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Gerando documento Planilha...");
        System.out.println("  Arquivo: " + nomeArquivo);
        System.out.println("  Data: " + dataGeracao.format(formatter));
        System.out.println("  Linhas: " + numeroLinhas);
        System.out.println("  Conteúdo: Planilha gerada para relatórios e controles");
        System.out.println();
    }
}