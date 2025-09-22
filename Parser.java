import java.util.List;

public class Parser {

    private final List<Token> tokens;

    private final Token IDENTIFICADOR = new Token(TipoToken.IDENTIFICADOR, "");
    private final Token NUMBER = new Token(TipoToken.NUMBER, "");
    private final Token STRING = new Token(TipoToken.STRING, "");
    private final Token FOR = new Token(TipoToken.FOR, "for");
    private final Token FUN = new Token(TipoToken.FUN, "fun");
    private final Token WHILE = new Token(TipoToken.WHILE, "while");
    private final Token IF = new Token(TipoToken.IF, "if");
    private final Token RETURN = new Token(TipoToken.RETURN, "return");
    private final Token SUPER = new Token(TipoToken.SUPER, "super");
    private final Token VAR = new Token(TipoToken.VAR, "var");
    private final Token CLASS = new Token(TipoToken.CLASS, "class");
    private final Token FALSE = new Token(TipoToken.FALSE, "false");
    private final Token TRUE = new Token(TipoToken.TRUE, "true");
    private final Token PRINT = new Token(TipoToken.PRINT, "print");
    private final Token THIS = new Token(TipoToken.THIS, "this");
    private final Token NULL = new Token(TipoToken.NULL, "null");
    private final Token ELSE = new Token(TipoToken.ELSE, "else");
    private final Token AND = new Token(TipoToken.AND, "and");
    private final Token OR = new Token(TipoToken.OR, "or");
    private final Token EOF = new Token(TipoToken.EOF, "");
    private final Token COMA = new Token(TipoToken.COMA, ",");
    private final Token PUNTO = new Token(TipoToken.PUNTO, ".");
    private final Token PARENTESIS_A = new Token(TipoToken.PARENTSIS_A, "(");
    private final Token PARENTESIS_C = new Token(TipoToken.PARENTESIS_C, ")");
    private final Token LLAVE_A = new Token(TipoToken.LLAVE_A, "{");
    private final Token LLAVE_C = new Token(TipoToken.LLAVE_C, "}");
    private final Token PUNTOCOMA = new Token(TipoToken.PUNTOCOMA, ";");
    private final Token MENOS = new Token(TipoToken.MENOS, "-");
    private final Token MAS = new Token(TipoToken.MAS, "+");
    private final Token MULTI = new Token(TipoToken.MULTI, "*");
    private final Token ENTRE = new Token(TipoToken.ENTRE, "/");
    private final Token NOT = new Token(TipoToken.NOT, "!");
    private final Token DIFERENTE = new Token(TipoToken.DIFERENTE, "!=");
    private final Token ASIGACION = new Token(TipoToken.ASIGNACION, "=");
    private final Token COMPARACION = new Token(TipoToken.COMPARACION, "==");
    private final Token MENORQUE = new Token(TipoToken.MENORQUE, "<");
    private final Token MENORIGUAL = new Token(TipoToken.MENORIGUAL, "<=");
    private final Token MAYORQUE = new Token(TipoToken.MAYORQUE, ">");
    private final Token MAYORIGUAL = new Token(TipoToken.MAYORIGUAL, ">=");

    private int i = 0;
    private boolean hayErrores = false;

    private Token preanalisis;

    public Parser(List<Token> tokens){
        this.tokens = tokens;
    }

    public void parse(){
        i = 0;
        preanalisis = tokens.get(i);
        PROGRAM();

        if(!hayErrores && !preanalisis.equals(EOF)){
            System.out.println("Error en la posición " + preanalisis.posicion + ". No se esperaba el token " + preanalisis.tipo);
        }
        else if(!hayErrores && preanalisis.equals(EOF)){
            System.out.println("Compilacion sin errores");
        }

    }

    void PROGRAM(){
        while(!preanalisis.equals(EOF) && !hayErrores){
            DECLARATION();
        }
    }


    void DECLARATION(){
        if (preanalisis.equals(CLASS)) {
            CLASS_DECL();
        }else if(preanalisis.equals(FUN)){
            FUN_DECL();
        }else if(preanalisis.equals(VAR)){
            VAR_DECL();
    
        }else if(preanalisis.equals(IF) || preanalisis.equals(FOR) || preanalisis.equals(PRINT) || preanalisis.equals(RETURN) || preanalisis.equals(TRUE) || preanalisis.equals(FALSE) || preanalisis.equals(NULL) || preanalisis.equals(THIS) || preanalisis.equals(STRING) 
         || preanalisis.equals(WHILE) || preanalisis.equals(PARENTESIS_A) || preanalisis.equals(IDENTIFICADOR) || preanalisis.equals(NUMBER) || preanalisis.equals(LLAVE_A)  ){
            STATEMENT();
    
        }
        else if(preanalisis.equals(PUNTOCOMA) || preanalisis.esOperador()){
            hayErrores=true;    
            System.out.println("Error en la posición " + preanalisis.posicion + " Ninguna coincidencia en el conjunto primero");
        }
        else if(preanalisis.equals(LLAVE_C)||preanalisis.equals(PARENTESIS_C)){
            hayErrores=true;
            System.out.println("Error en la posición " + preanalisis.posicion + " Falta simbolo de llave ");
        
        }
        else{
        
        }
    } 

    void CLASS_DECL(){
        if(hayErrores) return;
        coincidir(CLASS);
        coincidir(IDENTIFICADOR);
        CLASS_INHER();
        coincidir(LLAVE_A);
        FUNCTIONS();
        coincidir(LLAVE_C);
    }

    void CLASS_INHER(){
        if(hayErrores) return;

        if(preanalisis.equals(MENORQUE)){
            coincidir(MENORQUE);
            coincidir(IDENTIFICADOR);
        }
    }

    void FUN_DECL(){
        if(hayErrores) return;

            coincidir(FUN);
            FUNCTION();
    }

    void VAR_DECL(){
        if(hayErrores) return;

            coincidir(VAR);
            coincidir(IDENTIFICADOR);
            VAR_INIT();
            coincidir(PUNTOCOMA);
    }

    void VAR_INIT(){
        if(hayErrores) return;

        if(preanalisis.equals(ASIGACION)){
            coincidir(ASIGACION);
            EXPRESSION();
        }
    }

    void STATEMENT(){
        if(hayErrores) return;
        
        else if(preanalisis.equals(FOR)){
            FOR_STMT();
        }else if(preanalisis.equals(IF)){
            IF_STMT();
        }else if(preanalisis.equals(PRINT)){
            PRINT_STMT();
        }else if(preanalisis.equals(RETURN)){
            RETURN_STMT();
        }else if(preanalisis.equals(WHILE)){
            WHILE_STMT();
        }else if(preanalisis.equals(LLAVE_A)){
            BLOCK();
        }else if(preanalisis.equals(IF) || preanalisis.equals(FOR) || preanalisis.equals(PRINT) || preanalisis.equals(RETURN) || preanalisis.equals(TRUE) || preanalisis.equals(FALSE) || preanalisis.equals(NULL) || preanalisis.equals(THIS) || preanalisis.equals(STRING) 
         || preanalisis.equals(WHILE) || preanalisis.equals(PARENTESIS_A) || preanalisis.equals(IDENTIFICADOR) || preanalisis.equals(NUMBER) || preanalisis.equals(LLAVE_A)){
            EXPR_STMT();
        }else{
            hayErrores = true;
            System.out.println("Error en la posición " + preanalisis.posicion + ". Se esperaba ;, FOR, IF, PRINT, RETURN, WHILE, IDENTIFICADOR, {");
        }
    }

    void EXPR_STMT(){
        if(hayErrores) return;

            EXPRESSION();
            coincidir(PUNTOCOMA);
    }

    void FOR_STMT(){
        if(hayErrores) return;

            coincidir(FOR);
            coincidir(PARENTESIS_A);
            FOR_STMT_1();
            FOR_STMT_2();
            FOR_STMT_3();
            coincidir(PARENTESIS_C);
            STATEMENT();
    }

    void FOR_STMT_1(){
        if(hayErrores) return;

        if(preanalisis.equals(VAR)){
            VAR_DECL();
        }else if(preanalisis.equals(PUNTOCOMA)){
            coincidir(PUNTOCOMA);
        }else{
            EXPR_STMT();
        }
    }

    void FOR_STMT_2(){
        if(hayErrores) return;

        if(preanalisis.equals(PUNTOCOMA)){
            coincidir(PUNTOCOMA);
        }else{
            EXPRESSION();
            coincidir(PUNTOCOMA);
        }
    }

    void FOR_STMT_3(){
        if(hayErrores) return;

        if(!preanalisis.equals(PARENTESIS_C)){
            EXPRESSION();
        }
    }

    void IF_STMT(){
        if(hayErrores) return;

            coincidir(IF);
            coincidir(PARENTESIS_A);
            EXPRESSION();
            coincidir(PARENTESIS_C);
            STATEMENT();
            ELSE_STATEMENT();
    }

    void ELSE_STATEMENT(){
        if(hayErrores) return;

        if(preanalisis.equals(ELSE)){
            coincidir(ELSE);
            STATEMENT();
        }
    }

    void PRINT_STMT(){
        if(hayErrores) return;

            coincidir(PRINT);
            EXPRESSION();
            coincidir(PUNTOCOMA);
    }

    void RETURN_STMT(){
        if(hayErrores) return;

        if(preanalisis.equals(RETURN)){
            coincidir(RETURN);
            RETURN_EXP_OPC();
            coincidir(PUNTOCOMA);
        }else{
            hayErrores = true;
            System.out.println("Error en la posición " + preanalisis.posicion + ". Se esperaba RETURN");
        }
    }

    void RETURN_EXP_OPC(){
        if(hayErrores) return;

        if(!preanalisis.equals(PUNTOCOMA)){
            EXPRESSION();
        }
    }

    void WHILE_STMT(){
        if(hayErrores) return;

            coincidir(WHILE);
            coincidir(PARENTESIS_A);
            EXPRESSION();
            coincidir(PARENTESIS_C);
            STATEMENT();
    }

    void BLOCK(){
        if(hayErrores) return;
        

        if(preanalisis.equals(LLAVE_A)){
            coincidir(LLAVE_A);
            BLOCK_DECL();
            coincidir(LLAVE_C);
        }else{
            hayErrores = true;
            System.out.println("Error en la posición " + preanalisis.posicion + ". Se esperaba {");
        }
    }

    void BLOCK_DECL(){
        if(hayErrores) return;

        DECLARATION();
        if(!preanalisis.equals(LLAVE_C)){
            BLOCK_DECL();
        }
        else {
            
        }
    }

    void EXPRESSION(){
        if(hayErrores) return;

            ASSIGNMENT();
    }

    void ASSIGNMENT(){
        if(hayErrores) return;

            LOGIC_OR();
            ASSIGNMENT_OPC();
    }

    void ASSIGNMENT_OPC(){
        if(hayErrores) return;

        if(preanalisis.equals(ASIGACION)){
            coincidir(ASIGACION);
            EXPRESSION();
         }else{
         }
    }

    void LOGIC_OR(){
        if(hayErrores) return;

            LOGIC_AND();
            LOGIC_OR_2();
    }

    void LOGIC_OR_2(){
        if(hayErrores) return;

        if(preanalisis.equals(OR)){
            coincidir(OR);
            LOGIC_AND();
            LOGIC_OR_2();
         }else{
         }
    }

    void LOGIC_AND(){
        if(hayErrores) return;

            EQUALITY();
            LOGIC_AND_2();
    }

    void LOGIC_AND_2(){
        if(hayErrores) return;

        if(preanalisis.equals(AND)){
            coincidir(AND);
            EQUALITY();
            LOGIC_AND_2();
         }else{
         }
    }

    void EQUALITY(){
        if(hayErrores) return;

            COMPARISON();
            EQUALITY_2();
    }

    void EQUALITY_2(){
        if(hayErrores) return;

        if(preanalisis.equals(DIFERENTE) || preanalisis.equals(COMPARACION)){
            coincidir(preanalisis);
            COMPARISON();
            EQUALITY_2();
         }else{
        }
    }

    void COMPARISON(){
        if(hayErrores) return;

            TERM();
            COMPARISON_2();
    }

    void COMPARISON_2(){
        if(hayErrores) return;

        if(preanalisis.equals(MAYORQUE) || preanalisis.equals(MAYORIGUAL) || preanalisis.equals(MENORQUE)
         || preanalisis.equals(MENORIGUAL)){
            coincidir(preanalisis);
            TERM();
            COMPARISON_2();
         }else{
        }
    }

    void TERM(){
        if(hayErrores) return;

            FACTOR();
            TERM_2();
    }

    void TERM_2(){
        if(hayErrores) return;

        if(preanalisis.equals(MENOS) || preanalisis.equals(MAS) ){
            coincidir(preanalisis);
            FACTOR();
            TERM_2();
         }else{
        }
    }

    void FACTOR(){
        if(hayErrores) return;

            UNARY();
            FACTOR_2();
    }

    void FACTOR_2(){
        if(hayErrores) return;

        if(preanalisis.equals(MULTI) || preanalisis.equals(ENTRE)){
            coincidir(preanalisis);
            UNARY();
            FACTOR_2();
         }else{
        }
    }

     void UNARY(){
        if(hayErrores) return;

        if(preanalisis.equals(NOT) || preanalisis.equals(MENOS)){
            coincidir(preanalisis);
            UNARY();
         }else{
            CALL();
        }
    }

    void CALL(){
        if(hayErrores) return;

            PRIMARY();
            CALL_2();
    }

    void CALL_2(){
        if(hayErrores) return;

        if(preanalisis.equals(PARENTESIS_A)){
            coincidir(PARENTESIS_A);
            ARGUMENTS_OPC();
            coincidir(PARENTESIS_C);
            CALL_2();
        }else if(preanalisis.equals(PUNTO)){
            coincidir(PUNTO);
            coincidir(IDENTIFICADOR);
            CALL_2();
        }
        else{
            
        }
    }

    void CALL_OPC(){
        if(hayErrores) return;
        
        if(preanalisis.equals(IF) || preanalisis.equals(FOR) || preanalisis.equals(PRINT) || preanalisis.equals(RETURN) || preanalisis.equals(TRUE) || preanalisis.equals(FALSE) || preanalisis.equals(NULL) || preanalisis.equals(THIS) || preanalisis.equals(STRING) 
         || preanalisis.equals(WHILE) || preanalisis.equals(PARENTESIS_A) || preanalisis.equals(IDENTIFICADOR) || preanalisis.equals(NUMBER) || preanalisis.equals(LLAVE_A)){
            CALL();
            if(preanalisis.equals(PUNTO)){
                coincidir(PUNTO);
            }else{
                hayErrores = true;
                System.out.println("Error en la posición " + preanalisis.posicion + ". Se esperaba .");
            }
        }
    }

    void PRIMARY(){
        if(hayErrores) return;

        if(preanalisis.equals(TRUE) || preanalisis.equals(FALSE) || preanalisis.equals(NULL) || preanalisis.equals(THIS) 
            || preanalisis.equals(NUMBER) || preanalisis.equals(STRING) || preanalisis.equals(IDENTIFICADOR)){
            coincidir(preanalisis);
        }else if(preanalisis.equals(PARENTESIS_A)){
            coincidir(PARENTESIS_A);
            EXPRESSION();
            coincidir(PARENTESIS_C);
        }else if(preanalisis.equals(SUPER)){
            coincidir(SUPER);
            coincidir(PUNTO);
            coincidir(IDENTIFICADOR);
        }else{
            hayErrores = true;
            System.out.println("Error en la posición " + preanalisis.posicion + ". Se esperaba VERDADERO, FALSO, NULO, THIS, NUMERO, CADENA, IDENTIFICADOR");
        }
    }

    void FUNCTION(){
        if(hayErrores) return;

            coincidir(IDENTIFICADOR);
            coincidir(PARENTESIS_A);
            PARAMETERS_OPC();
            coincidir(PARENTESIS_C);
            BLOCK();
    }

    void FUNCTIONS(){
        if(hayErrores) return;

        if(preanalisis.equals(IDENTIFICADOR)){
            FUNCTION();
            FUNCTIONS();
        }else{
        }
    }

    void PARAMETERS_OPC(){
        if(hayErrores) return;

        if(preanalisis.equals(IDENTIFICADOR)){
            PARAMETERS();
        }else{
        
        }
    }

    void PARAMETERS(){
        if(hayErrores) return;

            coincidir(IDENTIFICADOR);
            PARAMETERS_2();
    }

    void PARAMETERS_2(){
        if(hayErrores) return;

        if(preanalisis.equals(COMA)){
            coincidir(COMA);
            coincidir(IDENTIFICADOR);
            PARAMETERS_2();
        }else{
        }
    }

    void ARGUMENTS_OPC(){
        if(hayErrores) return;

        if(preanalisis.equals(IDENTIFICADOR) || preanalisis.equals(TRUE) || preanalisis.equals(FALSE) || preanalisis.equals(NULL)
            || preanalisis.equals(NUMBER) || preanalisis.equals(STRING) || preanalisis.equals(PARENTESIS_A) || preanalisis.equals(SUPER)){
            ARGUMENTS();
        }else{
        }
    }

    void ARGUMENTS(){
        if(hayErrores) return;

            EXPRESSION();
            ARGUMENTS_2();
    }

    void ARGUMENTS_2(){
        if(hayErrores) return;

        if(preanalisis.equals(COMA)){
            coincidir(COMA);
            EXPRESSION();
            ARGUMENTS_2();
        }else{
        }
    }

    void coincidir(Token t){
        if(hayErrores) return;

        if(preanalisis.tipo == t.tipo){
            i++;
            preanalisis = tokens.get(i);
        }else{
            hayErrores = true;
            System.out.println("Error en la posición " + preanalisis.posicion + ". Se esperaba un  " + t.tipo);

        }
    }

}
