package Documentos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Word implements Documento {

    private String nomeArquivo;
    private LocalDateTime dataGeracao;
    private String autor;

    public Word() {
        this.nomeArquivo = "documento_" + System.currentTimeMillis() + ".docx";
        this.dataGeracao = LocalDateTime.now();
        this.autor = "Usuário Interno";
    }

    @Override
    public void gerar() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Gerando documento Word...");
        System.out.println("  Arquivo: " + nomeArquivo);
        System.out.println("  Data: " + dataGeracao.format(formatter));
        System.out.println("  Autor: " + autor);
        System.out.println("  Conteúdo: Documento Word gerado para edição interna");
        System.out.println();
    }
}