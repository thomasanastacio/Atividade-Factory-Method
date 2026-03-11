package View;
import Fabricas.FabricaDocumento;
import Fabricas.FabricaPDF;
import Fabricas.FabricaWord;
import Fabricas.FabricaPlanilha;
import Documentos.Documento;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE EMISSÃO DE DOCUMENTOS ===\n");

        System.out.println("== TESTE: PDF ==");
        FabricaDocumento fabricaPDF = new FabricaPDF();
        Documento documentoPDF = fabricaPDF.criarDocumento();
        documentoPDF.gerar();

        System.out.println("== TESTE: Word ==");
        FabricaDocumento fabricaWord = new FabricaWord();
        Documento documentoWord = fabricaWord.criarDocumento();
        documentoWord.gerar();

        System.out.println("== TESTE: Planilha ==");
        FabricaDocumento fabricaPlanilha = new FabricaPlanilha();
        Documento documentoPlanilha = fabricaPlanilha.criarDocumento();
        documentoPlanilha.gerar();

        System.out.println("=== DEMONSTRAÇÃO ADICIONAL ===\n");
        System.out.println("Usando o método gerarDocumento() que já chama gerar() automaticamente:");

        System.out.println("-- PDF (via gerarDocumento) --");
        new FabricaPDF().gerarDocumento();

        System.out.println("-- Word (via gerarDocumento) --");
        new FabricaWord().gerarDocumento();

        System.out.println("-- Planilha (via gerarDocumento) --");
        new FabricaPlanilha().gerarDocumento();

        System.out.println("=== FIM DO TESTE ===");
    }
}
