public class SolverComp {

    private final Nodo nodo;

    public SolverComp(Nodo nodo) {
        this.nodo = nodo;
    }

    public Object resolver(TablaSimbolos tabla){
        return resolver(nodo, tabla);
    }
    private Object resolver(Nodo n, TablaSimbolos t){
        // No tiene hijos, es un operando
        if(n.getHijos() == null){ 
            Token op = n.getValue();
            if(op.tipo == TipoToken.NUMBER || op.tipo == TipoToken.STRING){
                return n.getValue().literal;
            }
            else if(op.tipo == TipoToken.IDENTIFICADOR){
                // Ver la tabla de símbolos
                return t.obtener(op.lexema);
            }
        }

        // Por simplicidad se asume que la lista de hijos del nodo tiene dos elementos
        Nodo izq = n.getHijos().get(0);
        Nodo der = n.getHijos().get(1);

        Object resultadoIzquierdo = resolver(izq, t);
        Object resultadoDerecho = resolver(der, t);

        if(resultadoIzquierdo instanceof Double && resultadoDerecho instanceof Double){
            switch (n.getValue().tipo){
                case MAYORQUE:
                    return ((Double)resultadoIzquierdo > (Double) resultadoDerecho);
                case MENORQUE:
                    return ((Double)resultadoIzquierdo < (Double) resultadoDerecho);
                case MAYORIGUAL:
                    return ((Double)resultadoIzquierdo >= (Double) resultadoDerecho);
                case MENORIGUAL:
                    return ((Double)resultadoIzquierdo <= (Double) resultadoDerecho);
                case COMPARACION:
                    return ((Double)resultadoIzquierdo == (Double) resultadoDerecho);   
                case DIFERENTE:
                    return ((Double)resultadoIzquierdo != (Double) resultadoDerecho);
                default: 
                    break;
            }
        }
        else if(resultadoIzquierdo instanceof String && resultadoDerecho instanceof String){
            switch (n.getValue().tipo){
                case COMPARACION:
                    return (resultadoIzquierdo.equals(resultadoDerecho));   
                case DIFERENTE:
                    return (!resultadoIzquierdo.equals(resultadoDerecho));
                default: 
                    break;
            }
        }
        else{
            System.out.println("Error de tipos");
        }
        return false;
    }
}