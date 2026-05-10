grammar JSSwitch;

// ─────────────────────────────────────────────────────────────────────────────
// GRAMÁTICA — Tema 39568_19
// Porción reducida y adaptada del lenguaje JavaScript
// ─────────────────────────────────────────────────────────────────────────────

// ── Reglas sintácticas (parser) ──────────────────────────────────────────────

prog
    : simpleStatement+ EOF
    ;

simpleStatement
    : switchStatement      #SwitchStmt
    | assignmentStatement  #AssignStmt
    | outputStatement      #OutputStmt
    ;

switchStatement
    : SWITCH LPAREN Identifier RPAREN LBRACE
        caseSection*
        defaultSection?
      RBRACE
    ;

caseSection
    : CASE constant COLON simpleStatement+
    ;

defaultSection
    : DEFAULT COLON simpleStatement+
    ;

assignmentStatement
    : Identifier ASSIGN constant SEMI
    ;

outputStatement
    : OUTPUT LPAREN textLiteral RPAREN SEMI
    ;

constant
    : Number        #ConstNumber
    | textLiteral   #ConstText
    ;

textLiteral
    : StringLiteral
    ;

// ── Reglas léxicas (lexer) ───────────────────────────────────────────────────

// Palabras reservadas
SWITCH  : 'switch'  ;
CASE    : 'case'    ;
DEFAULT : 'default' ;
OUTPUT  : 'output'  ;

// Símbolos
LPAREN  : '('  ;
RPAREN  : ')'  ;
LBRACE  : '{'  ;
RBRACE  : '}'  ;
COLON   : ':'  ;
SEMI    : ';'  ;
ASSIGN  : '='  ;

// Literales
StringLiteral : '"' (~'"')* '"' ;
Number        : [0-9]+          ;
Identifier    : [a-zA-Z][a-zA-Z0-9_]* ;

// Ignorar espacios en blanco y comentarios
WS      : [ \t\r\n]+ -> skip ;
COMMENT : '//' ~[\r\n]* -> skip ;
