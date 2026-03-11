package Fabricas;

import Documentos.Documento;

public abstract class FabricaDocumento {

    public abstract Documento criarDocumento();

    public Documento gerarDocumento() {
        Documento documento = criarDocumento();
        documento.gerar();
        return documento;
    }
}