# Analizador Sintáctico — Tema 39568_19
**Construcción de un Analizador con ANTLR4 y JavaScript**  
Sintaxis y Semántica de los Lenguajes de Programación — UTN FRM 2026

---

##  Descripción

Implementación de un analizador léxico-sintáctico e intérprete básico para una porción reducida del lenguaje JavaScript, definida por la gramática del **Tema 39568_19**.

El analizador realiza las siguientes tareas:
1. **Análisis léxico**: tokeniza el código fuente y detecta errores léxicos (caracteres inválidos, strings no cerrados, etc.)
2. **Tabla de lexemas-tokens**: muestra cada lexema reconocido con su categoría y posición (línea/columna).
3. **Árbol de análisis sintáctico**: construye y muestra el árbol de derivación concreto en formato texto.
4. **Interpretación**: ejecuta el programa como lo haría un intérprete básico (asignaciones, `switch`, `output`).

---

##  Gramática (Tema 39568_19)

```
Program          ::= { SimpleStatement }
SimpleStatement  ::= SwitchStatement | AssignmentStatement | OutputStatement
SwitchStatement  ::= "switch" "(" Identifier ")" "{" { CaseSection } [ DefaultSection ] "}"
CaseSection      ::= "case" Constant ":" { SimpleStatement }
DefaultSection   ::= "default" ":" { SimpleStatement }
AssignmentStatement ::= Identifier "=cd" Constant ";"
OutputStatement  ::= "output" "(" TextLiteral ")" ";"
Constant         ::= Number | TextLiteral
TextLiteral      ::= "\"" { any character except "\"" } "\""
Identifier       ::= letter { letter | digit | "_" }
Number           ::= digit { digit }
letter           ::= "a" | ... | "z" | "A" | ... | "Z"
digit            ::= "0" | ... | "9"
```

---

##  Instalación y ejecución

### Requisitos previos
- [Node.js](https://nodejs.org/) v16 o superior

### Pasos

```bash
# 1. Clonar el repositorio
git clone [https://github.com/Adru-R/Analizador-SSL-MiniJS.git]
cd Analizador-SSL-MiniJS

# 2. Instalar dependencias
npm install

# 3. Ejecutar con el archivo de entrada por defecto (input.txt)
npm start

# 4. O ejecutar con un archivo específico
node index.js input.txt
node index.js ejemplo_valido_2.txt
node index.js ejemplo_error_lexico.txt
node index.js ejemplo_error_sintactico.txt
```

---

##  Estructura del proyecto

```
ssl-antlr-analizador/
├── index.js                      ← Programa principal
├── package.json
├── gramática.txt                 ← Gramática asignada (Tema 39568_19)
├── input.txt                     ← Ejemplo válido 1
├── ejemplo_valido_2.txt          ← Ejemplo válido 2
├── ejemplo_error_lexico.txt      ← Ejemplo con error léxico
├── ejemplo_error_sintactico.txt  ← Ejemplo con error sintáctico
├── src/
│   ├── JSSwitch.g4               ← Gramática en notación ANTLR4
│   ├── Lexer.js                  ← Analizador léxico
│   ├── Parser.js                 ← Analizador sintáctico (descendente recursivo)
│   ├── Interpreter.js            ← Intérprete / evaluador del AST
│   └── TreePrinter.js            ← Utilidad para imprimir el árbol
└── README.md
```

---

##  Ejemplos de entrada y salida

### Ejemplo válido 1 (`input.txt`)
```js
x = 2;
switch(x) {
  case 1: output("Uno");
  case 2: output("Dos");
  case 3: output("Tres");
  default: output("Otro valor");
}
```
**Salida esperada:**
```
  Análisis léxico completado sin errores.
  Árbol sintáctico generado.
→ output: Dos
  Ejecución completada.
```

### Ejemplo con error léxico (`ejemplo_error_lexico.txt`)
```js
x = 5;
output("Valor: " @ x);
```
**Salida esperada:**
```
  ERRORES LÉXICOS:
  Línea 2, Col 18: Carácter inesperado '@'
```

### Ejemplo con error sintáctico (`ejemplo_error_sintactico.txt`)
```js
x = 10
switch(x) {
  case 10: output("Diez");
  case: output("Sin valor en case");
}
```
**Salida esperada:**
```
  ERRORES SINTÁCTICOS:
  Línea 2, Col 1: Se esperaba 'SEMI' pero se encontró 'switch' (SWITCH)
```

---

##  Autor

Repositorio: [https://github.com/Adru-R/Analizador-SSL-MiniJS.git](https://github.com/Adru-R/Analizador-SSL-MiniJS.git)
