package Documentos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PDF implements Documento {

    private String nomeArquivo;
    private LocalDateTime dataGeracao;

    public PDF() {
        this.nomeArquivo = "documento_" + System.currentTimeMillis() + ".pdf";
        this.dataGeracao = LocalDateTime.now();
    }

    @Override
    public void gerar() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Gerando documento PDF...");
        System.out.println(" Arquivo: " + nomeArquivo);
        System.out.println(" Data: " + dataGeracao.format(formatter));
        System.out.println(" Conteúdo: Documento PDF gerado para envio ao cliente e arquivamento");
        System.out.println();
    }
}