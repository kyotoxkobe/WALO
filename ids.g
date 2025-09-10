grammar ids;


prog:   stat+ ;
stat:   ID '=' NUM ';' ;


ID  :   ('a'..'z'|'A'..'Z')+ ;
NUM :   ('0'..'9')+ ;
WS  :   (' ' | '\t' | '\r' | '\n')+ {skip();} ;q