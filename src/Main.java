import generated.grammar.javaMinusMinus2Lexer;
import generated.grammar.javaMinusMinus2Parser;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;

import visitor.SymbolTableBuilder;

import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) throws Exception {


        String inputFile = "input/Test1.txt";
        String outputFile = "output/Result1.txt";
//        String inputFile = "input/Test2.txt";
//        String outputFile = "output/Result2.txt";
//        String inputFile = "input/Test3.txt";
//        String outputFile = "output/Result3.txt";

//        String inputFile = "input/Test4.txt";
//        String outputFile = "output/Result4.txt";

        PrintStream out = new PrintStream(outputFile);
        System.setOut(out);

        String source = Files.readString(
                Paths.get(inputFile)
        );

        // LEXER

        javaMinusMinus2Lexer lexer = new javaMinusMinus2Lexer(
                CharStreams.fromString(source)
        );

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        tokens.fill();



        System.out.println("================ TOKENS ================");

        System.out.println(
                "Tokens found: " +
                        tokens.getTokens().size()
        );

        System.out.println();

        for (Token token : tokens.getTokens()) {

            String tokenName =
                    javaMinusMinus2Lexer
                            .VOCABULARY
                            .getSymbolicName(token.getType());

            // Handle keyword/literal tokens
            if (tokenName == null) {

                String text = token.getText();

                switch (text) {

                    case "class":
                        tokenName = "CLASS";
                        break;

                    case "interface":
                        tokenName = "INTERFACE";
                        break;

                    case "abstract":
                        tokenName = "ABSTRACT";
                        break;

                    case "public":
                        tokenName = "PUBLIC";
                        break;

                    case "private":
                        tokenName = "PRIVATE";
                        break;

                    case "protected":
                        tokenName = "PROTECTED";
                        break;

                    case "static":
                        tokenName = "STATIC";
                        break;

                    case "void":
                        tokenName = "VOID";
                        break;

                    case "main":
                        tokenName = "MAIN";
                        break;

                    case "String":
                        tokenName = "STRING";
                        break;

                    case "int":
                        tokenName = "INT";
                        break;

                    case "boolean":
                        tokenName = "BOOLEAN";
                        break;

                    case "char":
                        tokenName = "CHAR";
                        break;

                    case "if":
                        tokenName = "IF";
                        break;

                    case "else":
                        tokenName = "ELSE";
                        break;

                    case "while":
                        tokenName = "WHILE";
                        break;

                    case "for":
                        tokenName = "FOR";
                        break;

                    case "return":
                        tokenName = "RETURN";
                        break;

                    case "print":
                        tokenName = "PRINT";
                        break;

                    case "{":
                        tokenName = "LBRACE";
                        break;

                    case "}":
                        tokenName = "RBRACE";
                        break;

                    case ";":
                        tokenName = "SEMICOLON";
                        break;
                }
            }


            if ("Identifier".equals(tokenName))
                tokenName = "IDENTIFIER";

            if ("StringLiteral".equals(tokenName))
                tokenName = "STRING_LITERAL";

            if ("IntegerLiteral".equals(tokenName))
                tokenName = "INTEGER_LITERAL";

            if ("CharLiteral".equals(tokenName))
                tokenName = "CHAR_LITERAL";

            if ("BooleanLiteral".equals(tokenName))
                tokenName = "BOOLEAN_LITERAL";

            if ("NullLiteral".equals(tokenName))
                tokenName = "NULL_LITERAL";

            if ("LP".equals(tokenName))
                tokenName = "LPAREN";

            if ("RP".equals(tokenName))
                tokenName = "RPAREN";

            if ("LSB".equals(tokenName))
                tokenName = "LBRACKET";

            if ("RSB".equals(tokenName))
                tokenName = "RBRACKET";


            System.out.printf(
                    "Token(%s, '%s', %d:%d)%n",
                    tokenName,
                    token.getText(),
                    token.getLine(),
                    token.getCharPositionInLine() + 1
            );
        }

        // PARSER

        javaMinusMinus2Parser parser =
                new javaMinusMinus2Parser(tokens);

        javaMinusMinus2Parser.ProgramContext tree =
                parser.program();

        System.out.println();

        if (parser.getNumberOfSyntaxErrors() == 0) {

            System.out.println(
                    "Parsing completed successfully."
            );

            //  SYMBOL TABLE

            SymbolTableBuilder builder =
                    new SymbolTableBuilder();

            builder.visit(tree);

            System.out.println();

            builder.getSymbolTable().print();

        } else {

            System.out.println(
                    "Parsing finished with errors."
            );
        }

        out.close();
    }
}