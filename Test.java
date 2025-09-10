// filepath: /home/julian/Documentos/WALO/Test.java
import org.antlr.runtime.*;

public class Test {
    public static void main(String[] args) throws Exception {
        // Crear un ANTLRInputStream que lea de la entrada estándar
        ANTLRInputStream input = new ANTLRInputStream(System.in);
        
        // Crear un lexer que se alimente de esa entrada
        idsLexer lexer = new idsLexer(input);
        
        // Crear un buffer de tokens del lexer
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        
        // Crear un parser que se alimente de los tokens
        idsParser parser = new idsParser(tokens);
        
        // Llamar a la primera regla de la gramática (prog)
        parser.prog();
        
        System.out.println("Análisis finalizado correctamente.");
    }
}