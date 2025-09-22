import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Scanner {
    private final String source;

    private final List<Token> tokens = new ArrayList<>();

    private static final Map<String, TipoToken> palabrasReservadas;
    static {
        palabrasReservadas = new HashMap<>();
        palabrasReservadas.put("for", TipoToken.FOR);
        palabrasReservadas.put("while", TipoToken.WHILE);
        palabrasReservadas.put("if", TipoToken.IF);
        palabrasReservadas.put("return", TipoToken.RETURN);
        palabrasReservadas.put("super", TipoToken.SUPER);
        palabrasReservadas.put("fun", TipoToken.FUN);
        palabrasReservadas.put("var", TipoToken.VAR);
        palabrasReservadas.put("class", TipoToken.CLASS);
        palabrasReservadas.put("true", TipoToken.TRUE);
        palabrasReservadas.put("false", TipoToken.FALSE);
        palabrasReservadas.put("this", TipoToken.THIS);
        palabrasReservadas.put("null", TipoToken.NULL);
        palabrasReservadas.put("print", TipoToken.PRINT);
        palabrasReservadas.put("else", TipoToken.ELSE);
        palabrasReservadas.put("and", TipoToken.AND);
        palabrasReservadas.put("or", TipoToken.OR);
    }

    Scanner(String source){
        this.source = source + " ";
    }

    List<Token> scanTokens(){
        int estado = 0;
        char caracter = 0;
        String lexema = "";
        int inicioLexema = 0;

        for(int i=0; i<source.length(); i++){
            caracter = source.charAt(i);

            switch (estado){
                case 0:
                    if(caracter == '('){
                        tokens.add(new Token(TipoToken.PARENTSIS_A, "(", i + 1));
                    }
                    else if(caracter == ')'){
                        tokens.add(new Token(TipoToken.PARENTESIS_C, ")", i + 1));
                    }
                    else if(caracter == '{'){
                        tokens.add(new Token(TipoToken.LLAVE_A, "{", i + 1));
                    }
                    else if(caracter == '}'){
                        tokens.add(new Token(TipoToken.LLAVE_C, "}", i + 1));
                    }
                    else if(caracter == ','){
                        tokens.add(new Token(TipoToken.COMA, ",", i + 1));
                    }
                    else if(caracter == '.'){
                        tokens.add(new Token(TipoToken.PUNTO, ".", i + 1));
                    }
                    else if(caracter == ';'){
                        tokens.add(new Token(TipoToken.PUNTOCOMA, ";", i + 1));
                    }
                    else if(caracter == '-'){
                        tokens.add(new Token(TipoToken.MENOS, "-", i + 1));
                    }
                    else if(caracter == '+'){
                        tokens.add(new Token(TipoToken.MAS, "+", i + 1));
                    }
                    if (caracter == '/') {
                        if (source.charAt(i + 1) == '/') {
                            i = source.indexOf('\n', i) - 1;
                            break;
                        }
                        else if (source.charAt(i + 1) == '*') {
                            i = source.indexOf("*/", i) + 1;
                            break;
                        }else{
                            tokens.add(new Token(TipoToken.ENTRE, "/", i + 1));
                        }
                    }
                    else if(caracter == '*'){
                        tokens.add(new Token(TipoToken.MULTI, "*", i + 1));
                    }
                    else if(caracter == '!'){
                        if (source.charAt(i+ 1) == '=') {
                            tokens.add(new Token(TipoToken.DIFERENTE, "!=", i + 1));
                            i++;
                        }else{
                            tokens.add(new Token(TipoToken.NOT, "!", i + 1));
                        }
                    }
                    else if(caracter == '='){
                        if(source.charAt(i+ 1) == '='){
                            tokens.add(new Token(TipoToken.COMPARACION, "==", i + 1));
                            i++;
                        }else{
                            tokens.add(new Token(TipoToken.ASIGNACION, "=", i + 1));
                        }
                    }
                    else if(caracter == '<'){
                        if(source.charAt(i+ 1) == '='){
                            tokens.add(new Token(TipoToken.MENORIGUAL, "<=", i + 1));
                            i++;
                        }else{
                            tokens.add(new Token(TipoToken.MENORQUE, "<", i + 1));
                        }
                    }
                    else if(caracter == '>'){
                        if(source.charAt(i+ 1) == '='){
                            tokens.add(new Token(TipoToken.MAYORIGUAL, ">=", i + 1));
                            i++;
                        }else{
                            tokens.add(new Token(TipoToken.MAYORQUE, ">", i + 1));
                        }
                    }
                    else if(Character.isAlphabetic(caracter)){
                        estado = 1;
                        lexema = lexema + caracter;
                        inicioLexema = i;
                    }
                    else if (Character.isDigit(caracter)) {
                        estado = 2;
                        lexema = lexema + caracter;
                        inicioLexema = i;
                    }
                    else if (caracter == '"') {
                        estado = 3;
                        lexema = lexema + caracter;
                        inicioLexema = i;
                    }
                    break;

                case 1:
                    if(Character.isAlphabetic(caracter) || Character.isDigit(caracter) ){
                        lexema = lexema + caracter;
                    }
                    else{
                        TipoToken tt = palabrasReservadas.get(lexema);
                        if(tt == null){
                            tokens.add(new Token(TipoToken.IDENTIFICADOR, lexema, inicioLexema + 1));
                        }
                        else{
                            tokens.add(new Token(tt, lexema, inicioLexema + 1));
                        }

                        estado = 0;
                        i--;
                        lexema = "";
                        inicioLexema = 0;
                    }
                    break;
                case 2:
                    if (Character.isDigit(caracter)) {
                        lexema = lexema + caracter;
                    } else {
                        tokens.add(new Token(TipoToken.NUMBER, lexema,Double.valueOf(lexema), inicioLexema + 1));
                        estado = 0;
                        i--;
                        lexema = "";
                        inicioLexema = 0;
                    }
                    break;
                case 3:
                    if (caracter != '"') {
                        lexema += caracter;
                    } else {
                        lexema = lexema + caracter;
                        tokens.add(new Token(TipoToken.STRING, lexema, lexema, inicioLexema + 1));
                        estado = 0;
                        lexema = "";
                        inicioLexema = 0;
                    }
                    break;
            }
        }
        tokens.add(new Token(TipoToken.EOF, "", source.length()));

        return tokens;
    }

}
