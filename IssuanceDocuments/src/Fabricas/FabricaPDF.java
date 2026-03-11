package Fabricas;

import Documentos.Documento;
import Documentos.PDF;

public class FabricaPDF extends FabricaDocumento {

    @Override
    public Documento criarDocumento() {
        return new PDF();
    }
}