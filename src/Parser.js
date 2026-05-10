// ─────────────────────────────────────────────────────────────────────────────
// Parser.js — Analizador Sintáctico Descendente Recursivo (LL)
// Gramática JSSwitch — Tema 39568_19
// ─────────────────────────────────────────────────────────────────────────────

import { TokenType } from './Lexer.js';

export class ParseError extends Error {
  constructor(message, line, col) {
    super(message);
    this.line = line;
    this.col  = col;
  }
}

// ── AST node types ───────────────────────────────────────────────────────────
export class ASTNode {
  constructor(type, value = null) {
    this.type     = type;
    this.value    = value;
    this.children = [];
  }
  add(child) { if (child) this.children.push(child); return this; }
}

// ─────────────────────────────────────────────────────────────────────────────
export class Parser {
  constructor(tokens) {
    this.tokens  = tokens;
    this.pos     = 0;
    this.errors  = [];
  }

  // ── Helpers ────────────────────────────────────────────────────────────────
  peek()    { return this.tokens[this.pos]; }
  advance() { const t = this.tokens[this.pos]; if (t.type !== TokenType.EOF) this.pos++; return t; }
  check(type) { return this.peek().type === type; }

  expect(type) {
    if (this.check(type)) return this.advance();
    const t = this.peek();
    throw new ParseError(
      `Se esperaba '${type}' pero se encontró '${t.lexeme}' (${t.type})`,
      t.line, t.col
    );
  }

  match(...types) {
    for (const t of types) { if (this.check(t)) return this.advance(); }
    return null;
  }

  // ── Grammar rules ──────────────────────────────────────────────────────────

  // prog ::= simpleStatement+ EOF
  parseProg() {
    const node = new ASTNode('prog');
    while (!this.check(TokenType.EOF)) {
      node.add(this.parseSimpleStatement());
    }
    this.expect(TokenType.EOF);
    return node;
  }

  // simpleStatement ::= switchStatement | assignmentStatement | outputStatement
  parseSimpleStatement() {
    const t = this.peek();
    if      (t.type === TokenType.SWITCH)     return this.parseSwitchStatement();
    else if (t.type === TokenType.IDENTIFIER) return this.parseAssignmentStatement();
    else if (t.type === TokenType.OUTPUT)     return this.parseOutputStatement();
    else throw new ParseError(
      `Sentencia inválida: token inesperado '${t.lexeme}'`, t.line, t.col
    );
  }

  // switchStatement ::= 'switch' '(' Identifier ')' '{' caseSection* [ defaultSection ] '}'
  parseSwitchStatement() {
    const node = new ASTNode('switchStatement');
    node.add(new ASTNode('token', this.expect(TokenType.SWITCH).lexeme));
    node.add(new ASTNode('token', this.expect(TokenType.LPAREN).lexeme));
    const id = this.expect(TokenType.IDENTIFIER);
    node.add(new ASTNode('Identifier', id.lexeme));
    node.add(new ASTNode('token', this.expect(TokenType.RPAREN).lexeme));
    node.add(new ASTNode('token', this.expect(TokenType.LBRACE).lexeme));

    while (this.check(TokenType.CASE)) {
      node.add(this.parseCaseSection());
    }
    if (this.check(TokenType.DEFAULT)) {
      node.add(this.parseDefaultSection());
    }
    node.add(new ASTNode('token', this.expect(TokenType.RBRACE).lexeme));
    return node;
  }

  // caseSection ::= 'case' constant ':' simpleStatement+
  parseCaseSection() {
    const node = new ASTNode('caseSection');
    node.add(new ASTNode('token', this.expect(TokenType.CASE).lexeme));
    node.add(this.parseConstant());
    node.add(new ASTNode('token', this.expect(TokenType.COLON).lexeme));
    // at least one statement
    node.add(this.parseSimpleStatement());
    while (!this.check(TokenType.CASE) &&
           !this.check(TokenType.DEFAULT) &&
           !this.check(TokenType.RBRACE) &&
           !this.check(TokenType.EOF)) {
      node.add(this.parseSimpleStatement());
    }
    return node;
  }

  // defaultSection ::= 'default' ':' simpleStatement+
  parseDefaultSection() {
    const node = new ASTNode('defaultSection');
    node.add(new ASTNode('token', this.expect(TokenType.DEFAULT).lexeme));
    node.add(new ASTNode('token', this.expect(TokenType.COLON).lexeme));
    node.add(this.parseSimpleStatement());
    while (!this.check(TokenType.RBRACE) && !this.check(TokenType.EOF)) {
      node.add(this.parseSimpleStatement());
    }
    return node;
  }

  // assignmentStatement ::= Identifier '=' constant ';'
  parseAssignmentStatement() {
    const node = new ASTNode('assignmentStatement');
    const id = this.expect(TokenType.IDENTIFIER);
    node.add(new ASTNode('Identifier', id.lexeme));
    node.add(new ASTNode('token', this.expect(TokenType.ASSIGN).lexeme));
    node.add(this.parseConstant());
    node.add(new ASTNode('token', this.expect(TokenType.SEMI).lexeme));
    return node;
  }

  // outputStatement ::= 'output' '(' textLiteral ')' ';'
  parseOutputStatement() {
    const node = new ASTNode('outputStatement');
    node.add(new ASTNode('token', this.expect(TokenType.OUTPUT).lexeme));
    node.add(new ASTNode('token', this.expect(TokenType.LPAREN).lexeme));
    node.add(this.parseTextLiteral());
    node.add(new ASTNode('token', this.expect(TokenType.RPAREN).lexeme));
    node.add(new ASTNode('token', this.expect(TokenType.SEMI).lexeme));
    return node;
  }

  // constant ::= Number | textLiteral
  parseConstant() {
    const t = this.peek();
    const node = new ASTNode('constant');
    if (t.type === TokenType.NUMBER) {
      this.advance();
      node.add(new ASTNode('Number', t.lexeme));
    } else if (t.type === TokenType.STRING_LITERAL) {
      node.add(this.parseTextLiteral());
    } else {
      throw new ParseError(
        `Se esperaba una constante (número o string) pero se encontró '${t.lexeme}'`,
        t.line, t.col
      );
    }
    return node;
  }

  // textLiteral ::= StringLiteral
  parseTextLiteral() {
    const t = this.expect(TokenType.STRING_LITERAL);
    return new ASTNode('TextLiteral', t.lexeme);
  }

  // ── Public entry point ────────────────────────────────────────────────────
  parse() {
    try {
      return this.parseProg();
    } catch (e) {
      if (e instanceof ParseError) {
        this.errors.push(e);
        return null;
      }
      throw e;
    }
  }
}
