grammar tarea;
    @members {
        java.util.Set<String> identificadores = new java.util.HashSet<String>();
        
        public void contar(String id){
            identificadores.add(id);
        }
        public void totalIds(){
            System.out.println("Hemos encontrado el todal de: " + identificadores.size());
        }
    }
  
    oracion    : asignacion+ {totalIds();}                      ;
    asignacion : ID {contar($ID.text);} '=' expresion ';' ;
    expresion  : multExpr (('+' | '-') multExpr)*  ;
    multExpr   : atomo ('*' atomo)*                  ;    
    atomo      : CINT
               | CFLOAT
               | ID {contar($ID.text);}
               | '(' expresion ')'                   ;

    CFLOAT  : CINT '.' CINT ;
    CINT    : ('0'..'9')+   ;
    ID      : ('a'..'z' | 'A'..'Z' | '_') ('a'..'z' | 'A'..'Z' | '0'..'9' | '_')* ;
    WS      : (' ' | '\t' | '\r' | '\n')+ {$channel=HIDDEN;} ;