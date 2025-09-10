import org.antlr.runtime.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ANTLRInputStream input = new ANTLRInputStream(new java.io.FileInputStream("entrada.txt"));
        tareaLexer lexer = new tareaLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tareaParser parser = new tareaParser(tokens);
        parser.oracion();
    }
}