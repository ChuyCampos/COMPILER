public class SolverAritmetico {

    private final Nodo nodo;

    public SolverAritmetico(Nodo nodo) {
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
                case MAS:
                    return ((Double)resultadoIzquierdo + (Double) resultadoDerecho);
                case MENOS:
                    return ((Double)resultadoIzquierdo - (Double) resultadoDerecho);
                case MULTI:
                    return ((Double)resultadoIzquierdo * (Double) resultadoDerecho);
                case ENTRE:
                    return ((Double)resultadoIzquierdo / (Double) resultadoDerecho);
                default: 
                    break;
            }
        }
        else if(resultadoIzquierdo instanceof String && resultadoDerecho instanceof String){
            if (n.getValue().tipo == TipoToken.MAS){
                String aux= (String)resultadoIzquierdo;
                String aux1= (String)resultadoDerecho;

                return aux.substring(0, aux.length()-1)+aux1.substring(1,  aux1.length());
            }
        }
        else{
            // Error por diferencia de tipos
            System.out.println("Error por diferencia de tipos ");
        }

        return null;
    }
}