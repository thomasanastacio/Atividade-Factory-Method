package Fabricas;

import Documentos.Documento;
import Documentos.Word;

public class FabricaWord extends FabricaDocumento {

    @Override
    public Documento criarDocumento() {
        return new Word();
    }
}