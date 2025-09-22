public class Token {

    final TipoToken tipo;
    final String lexema;
    final Object literal;
    final int posicion;
 public Token(TipoToken tipo, String lexema, Object literal, int posicion) {
        this.tipo = tipo;
        this.lexema = lexema;
        this.literal = literal;
        this.posicion =posicion;
    }

    public Token(TipoToken tipo, String lexema, int posicion) {
        this.tipo = tipo;
        this.lexema = lexema;
        this.posicion = posicion;
        this.literal = null;
    }

    public Token(TipoToken tipo, String lexema) {
        this.tipo = tipo;
        this.lexema = lexema;
        this.posicion = 0;
        this.literal =null;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Token)) {
            return false;
        }

        if(this.tipo == ((Token)o).tipo){
            return true;
        }

        return false;
    }

    public String toString(){
        return tipo + " " + lexema + " ";
    }
     // Métodos auxiliares
    public boolean esOperando(){
        switch (this.tipo){
            case IDENTIFICADOR:
            case NUMBER:
            case STRING:
                return true;
            default:
                return false;
        }
    }

    public boolean esOperador(){
        switch (this.tipo){
            case MAS:
            case MENOS:
            case MULTI:
            case ENTRE:
            case ASIGNACION:
            case COMPARACION:
            case MENORIGUAL:
            case NOT:
            case AND:
            case OR:
            case DIFERENTE:
            case MAYORQUE:
            case MENORQUE:
            case MAYORIGUAL:
                return true;
            default:
                return false;
        }
    }

    public boolean esPalabraReservada(){
        switch (this.tipo){
            case VAR:
            case IF:
            case FOR:
            case WHILE:
            case FUN: 
            case CLASS:
            case RETURN:
            case SUPER:
            case FALSE:
            case TRUE:
            case PRINT:
            case ELSE:
                return true;
            default:
                return false;
        }
    }

    public boolean esEstructuraDeControl(){
        switch (this.tipo){
            case IF:
            case WHILE:
            case FOR:
            case ELSE:
                return true;
            default:
                return false;
        }
    }

    public boolean precedenciaMayorIgual(Token t){
        return this.obtenerPrecedencia() >= t.obtenerPrecedencia();
    }

    private int obtenerPrecedencia(){
        switch (this.tipo){
            case MULTI:
            case ENTRE:
                return 8;
            case MAS:
            case MENOS:
                return 7;
            case MENORQUE:
            case MENORIGUAL:
            case MAYORQUE:
            case MAYORIGUAL:
                return 6;
            case COMPARACION:
            case DIFERENTE:
                return 5;
            case AND:
                return 4;
            case OR:
                return 3;
            case NOT:
                return 2;
            case ASIGNACION:
                return 1;
            default:
                break;
        }
        return 0;
    }

    public int aridad(){
        switch (this.tipo) {
            case MULTI:
            case ENTRE:    
            case MAS:
            case MENOS:
            case ASIGNACION:
            case MAYORQUE:
            case COMPARACION:
            case DIFERENTE:
            case MENORQUE:
            case MENORIGUAL:
            case AND:
            case OR:
            case MAYORIGUAL:
                return 2;
            case NOT:
                return 1;
            default:
                break;
        }
        return 0;
    }

}
