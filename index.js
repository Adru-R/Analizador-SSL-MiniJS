// ─────────────────────────────────────────────────────────────────────────────
// index.js — Programa principal del Analizador
// Tema 39568_19 — Analizador con ANTLR4 y JavaScript
//
// Uso: node index.js [archivo_de_entrada]
//      Si no se especifica archivo, usa input.txt por defecto
// ─────────────────────────────────────────────────────────────────────────────

import fs from 'fs';
import path from 'path';
import { Lexer, TokenType }   from './src/Lexer.js';
import { Parser }             from './src/Parser.js';
import { Interpreter }        from './src/Interpreter.js';
import { printTree }          from './src/TreePrinter.js';

// ── 0. Leer archivo de entrada ────────────────────────────────────────────────
const inputFile = process.argv[2] ?? 'input.txt';

let source;
try {
  source = fs.readFileSync(inputFile, 'utf8');
} catch {
  console.error(`\n✗ No se encontró el archivo de entrada: "${inputFile}"`);
  console.error('  Uso: node index.js [archivo]');
  process.exit(1);
}

console.log('═'.repeat(60));
console.log(`  ANALIZADOR JSSwitch — Tema 39568_19`);
console.log(`  Archivo de entrada: ${inputFile}`);
console.log('═'.repeat(60));

// ── 1. Código fuente ──────────────────────────────────────────────────────────
console.log('\n📄 CÓDIGO FUENTE:');
console.log('─'.repeat(40));
console.log(source);

// ── 2. Análisis Léxico ────────────────────────────────────────────────────────
console.log('\n🔍 ANÁLISIS LÉXICO:');
console.log('─'.repeat(40));

const lexer  = new Lexer(source);
const tokens = lexer.tokenize();

// Tabla de lexemas y tokens
const colLex = 25;
const colTok = 18;
const colLin = 6;
console.log(
  'Lexema'.padEnd(colLex) +
  'Token'.padEnd(colTok) +
  'Línea'.padEnd(colLin) +
  'Col'
);
console.log('─'.repeat(colLex + colTok + colLin + 5));

for (const tok of tokens) {
  if (tok.type === TokenType.EOF) continue;
  console.log(
    tok.lexeme.padEnd(colLex) +
    tok.type.padEnd(colTok) +
    String(tok.line).padEnd(colLin) +
    tok.col
  );
}

// Errores léxicos
if (lexer.errors.length > 0) {
  console.log('\n✗ ERRORES LÉXICOS:');
  for (const e of lexer.errors) {
    console.error(`  Línea ${e.line}, Col ${e.col}: ${e.message}`);
  }
  console.log('\n✗ El análisis se interrumpe por errores léxicos.');
  process.exit(1);
}
console.log('\n✓ Análisis léxico completado sin errores.');

// ── 3. Análisis Sintáctico ────────────────────────────────────────────────────
console.log('\n🌳 ANÁLISIS SINTÁCTICO:');
console.log('─'.repeat(40));

const parser = new Parser(tokens);
const ast    = parser.parse();

if (parser.errors.length > 0) {
  console.error('\n✗ ERRORES SINTÁCTICOS:');
  for (const e of parser.errors) {
    console.error(`  Línea ${e.line}, Col ${e.col}: ${e.message}`);
  }
  console.log('\n✗ El análisis se interrumpe por errores sintácticos.');
  process.exit(1);
}

console.log('\n  Árbol de Análisis Sintáctico Concreto:\n');
printTree(ast);
console.log('\n✓ Análisis sintáctico completado sin errores.');

// ── 4. Interpretación / Ejecución ─────────────────────────────────────────────
console.log('\n⚙️  INTERPRETACIÓN (ejecución):');
console.log('─'.repeat(40));

const interpreter = new Interpreter();
interpreter.run(ast);

// Estado de variables al final
console.log('\n  Estado de variables en memoria:');
if (interpreter.memory.size === 0) {
  console.log('  (ninguna variable asignada)');
} else {
  for (const [k, v] of interpreter.memory) {
    console.log(`  ${k} = ${JSON.stringify(v)}`);
  }
}

console.log('\n✓ Ejecución completada.');
console.log('═'.repeat(60));
