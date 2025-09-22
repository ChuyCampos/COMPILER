public class Arbol {
    private final Nodo raiz;
    

    public Arbol(Nodo raiz){
        this.raiz = raiz;
        

    }


    public void recorrer(TablaSimbolos tabla){
        if(raiz.getHijos()!=null)
        for(Nodo n : raiz.getHijos()){
            Token t = n.getValue();
            switch (t.tipo){
                case ASIGNACION:
                    Nodo d=n.getHijos().get(1);
                    Nodo i=n.getHijos().get(0);
                    if(tabla.existeIdentificador(i.getValue().lexema)){
                        if(d.getValue().tipo==TipoToken.NUMBER || d.getValue().tipo==TipoToken.STRING)
                        {
                            if(tabla.obtener(i.getValue().lexema) == null )
                                tabla.asignar(i.getValue().lexema,d.getValue().literal);
                            else if(tabla.obtener(i.getValue().lexema) instanceof String && d.getValue().tipo==TipoToken.STRING )
                                tabla.asignar(i.getValue().lexema,d.getValue().literal);
                            else if(tabla.obtener(i.getValue().lexema) instanceof Double && d.getValue().tipo==TipoToken.NUMBER )
                                tabla.asignar(i.getValue().lexema,d.getValue().literal);
                            else{
                                System.out.println("Error: intentas asignar a "+ i.getValue().lexema + " un tipo que no corresponde");
                            }
                        } else if(d.getValue().tipo==TipoToken.MAS || d.getValue().tipo==TipoToken.MENOS || d.getValue().tipo==TipoToken.MULTI || d.getValue().tipo==TipoToken.ENTRE){
                            SolverAritmetico solverder = new SolverAritmetico(d);
                            tabla.asignar(i.getValue().lexema, solverder.resolver(tabla));
                        } else if(d.getValue().tipo==TipoToken.IDENTIFICADOR){
                            if(tabla.obtener(i.getValue().lexema) == null )
                                tabla.asignar(i.getValue().lexema,tabla.obtener(d.getValue().lexema));
                            else if(tabla.obtener(i.getValue().lexema) instanceof String && tabla.obtener(d.getValue().lexema) instanceof String )
                                tabla.asignar(i.getValue().lexema,tabla.obtener(d.getValue().lexema));
                            else if(tabla.obtener(i.getValue().lexema) instanceof Double && tabla.obtener(d.getValue().lexema) instanceof Double )
                                tabla.asignar(i.getValue().lexema,tabla.obtener(d.getValue().lexema));
                            else{
                                System.out.println("Error: "+ i.getValue().lexema + " no es del mismo tipo que "+d.getValue().lexema);
                            }
                            
                            
                        }
                        break;
                    } else{
                            System.out.println("Error: "+i.getValue().lexema+" sin declarar.");
                            break;
                    }
                // Operadores de comparacion
                
                case MAYORQUE:
                case MAYORIGUAL:
                case MENORQUE:
                case MENORIGUAL:  
                case COMPARACION:
                case DIFERENTE:           
                    SolverComp solverC = new SolverComp(n);
                    Object resC = solverC.resolver(tabla);
                    System.out.println(resC);
                    break;
                case MAS:
                case MENOS:
                case MULTI:
                case ENTRE:      
                    SolverAritmetico solver = new SolverAritmetico(n);
                    Object res = solver.resolver(tabla);
                    System.out.println(res);
                break;

                case VAR:
                    // Crear una variable. Usar tabla de simbolos
                    Nodo izq=n.getHijos().get(0);   
                    if(n.getHijos().size()==1){
                        if(tabla.existeIdentificador(izq.getValue().lexema)){
                            System.out.println("Error: "+izq.getValue().lexema+" declarado previamente.");
                        } else{
                            tabla.asignar(izq.getValue().lexema, null);
                        }
                    }else{
                        Nodo der=n.getHijos().get(1);
                        
                        if(der.getValue().tipo==TipoToken.NUMBER || der.getValue().tipo==TipoToken.STRING){
                            tabla.asignar(izq.getValue().lexema, der.getValue().literal);
                        }
                        else if(der.getValue().tipo==TipoToken.MAS || der.getValue().tipo==TipoToken.MENOS || der.getValue().tipo==TipoToken.MULTI || der.getValue().tipo==TipoToken.ENTRE){
                            SolverAritmetico solverder = new SolverAritmetico(der);
                            tabla.asignar(izq.getValue().lexema, solverder.resolver(tabla));
                        }
                        
                    }

                    
                    break;
                case IF:
                    Nodo con=n.getHijos().get(0);
                    Nodo cuerpo = n.getHijos().get(1);
                    if(con.getHijos().size() == 2 ){
                        SolverComp solverC3 = new SolverComp(con);
                        if((Boolean)solverC3.resolver(tabla)){
                           if(cuerpo.getValue().esEstructuraDeControl() || infija.get(i + 1).esPalabraReservada() || infija.get(i + 1).esOperador()))    }
                    }
                    
                    break;
                case FOR:

                case PRINT:
                    Nodo derP=n.getHijos().get(0);   

                        if(derP.getValue().tipo==TipoToken.NUMBER || derP.getValue().tipo==TipoToken.STRING){
                            System.out.println(derP.getValue().literal);
                        }
                        else if(derP.getValue().tipo==TipoToken.MAS || derP.getValue().tipo==TipoToken.MENOS || derP.getValue().tipo==TipoToken.MULTI || derP.getValue().tipo==TipoToken.ENTRE){
                            SolverAritmetico solverder = new SolverAritmetico(derP);
                            System.out.println(solverder.resolver(tabla));
                        }else if(derP.getValue().tipo==TipoToken.COMPARACION || derP.getValue().tipo==TipoToken.DIFERENTE || derP.getValue().tipo==TipoToken.MAYORQUE || derP.getValue().tipo==TipoToken.MAYORIGUAL || derP.getValue().tipo==TipoToken.MENORQUE || derP.getValue().tipo==TipoToken.MENORIGUAL){
                            SolverComp solverC2 = new SolverComp(derP);
                            System.out.println(solverC2.resolver(tabla));
                        }else if(derP.getValue().tipo==TipoToken.IDENTIFICADOR)
                            System.out.println(tabla.obtener(derP.getValue().lexema));
                        else{
                            System.out.println("Error, mal uso del print");
                        }
                               
                    break;    
                default:
                     break;

            }
        }
    }

}