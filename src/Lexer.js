// ─────────────────────────────────────────────────────────────────────────────
// Lexer.js — Analizador Léxico para la gramática JSSwitch (Tema 39568_19)
// Produce la misma secuencia de tokens que generaría ANTLR4.
// ─────────────────────────────────────────────────────────────────────────────

export const TokenType = {
  // Keywords
  SWITCH:         'SWITCH',
  CASE:           'CASE',
  DEFAULT:        'DEFAULT',
  OUTPUT:         'OUTPUT',
  // Symbols
  LPAREN:         'LPAREN',
  RPAREN:         'RPAREN',
  LBRACE:         'LBRACE',
  RBRACE:         'RBRACE',
  COLON:          'COLON',
  SEMI:           'SEMI',
  ASSIGN:         'ASSIGN',
  // Literals & identifiers
  STRING_LITERAL: 'StringLiteral',
  NUMBER:         'Number',
  IDENTIFIER:     'Identifier',
  // Special
  EOF:            'EOF',
};

const KEYWORDS = {
  switch:  TokenType.SWITCH,
  case:    TokenType.CASE,
  default: TokenType.DEFAULT,
  output:  TokenType.OUTPUT,
};

export class LexerError extends Error {
  constructor(message, line, col) {
    super(message);
    this.line = line;
    this.col  = col;
  }
}

export class Token {
  constructor(type, lexeme, line, col) {
    this.type   = type;
    this.lexeme = lexeme;
    this.line   = line;
    this.col    = col;
  }
  toString() { return `Token(${this.type}, "${this.lexeme}", L${this.line}:${this.col})`; }
}

export class Lexer {
  constructor(source) {
    this.source = source;
    this.pos    = 0;
    this.line   = 1;
    this.col    = 1;
    this.tokens = [];
    this.errors = [];
  }

  // ── Internal helpers ────────────────────────────────────────────────────
  peek()        { return this.source[this.pos] ?? null; }
  peekNext()    { return this.source[this.pos + 1] ?? null; }
  advance() {
    const ch = this.source[this.pos++];
    if (ch === '\n') { this.line++; this.col = 1; }
    else             { this.col++; }
    return ch;
  }
  isAlpha(c)    { return /[a-zA-Z]/.test(c); }
  isAlNum_(c)   { return /[a-zA-Z0-9_]/.test(c); }
  isDigit(c)    { return /[0-9]/.test(c); }
  isWS(c)       { return /[ \t\r\n]/.test(c); }

  // ── Tokenize all ─────────────────────────────────────────────────────────
  tokenize() {
    while (this.pos < this.source.length) {
      this._skipWhitespace();
      if (this.pos >= this.source.length) break;

      const startLine = this.line;
      const startCol  = this.col;
      const ch = this.peek();

      // Single-line comment
      if (ch === '/' && this.peekNext() === '/') {
        while (this.peek() !== '\n' && this.peek() !== null) this.advance();
        continue;
      }

      // String literal
      if (ch === '"') {
        this.advance(); // consume opening "
        let str = '"';
        while (this.peek() !== null && this.peek() !== '"') {
          if (this.peek() === '\n') {
            this.errors.push(new LexerError('String literal no cerrado en la línea', startLine, startCol));
            break;
          }
          str += this.advance();
        }
        if (this.peek() === '"') { str += this.advance(); }
        this.tokens.push(new Token(TokenType.STRING_LITERAL, str, startLine, startCol));
        continue;
      }

      // Number
      if (this.isDigit(ch)) {
        let num = '';
        while (this.peek() !== null && this.isDigit(this.peek())) num += this.advance();
        this.tokens.push(new Token(TokenType.NUMBER, num, startLine, startCol));
        continue;
      }

      // Identifier or keyword
      if (this.isAlpha(ch) || ch === '_') {
        let id = '';
        while (this.peek() !== null && this.isAlNum_(this.peek())) id += this.advance();
        const type = KEYWORDS[id] ?? TokenType.IDENTIFIER;
        this.tokens.push(new Token(type, id, startLine, startCol));
        continue;
      }

      // Single-character tokens
      const single = { '(': TokenType.LPAREN, ')': TokenType.RPAREN,
                       '{': TokenType.LBRACE, '}': TokenType.RBRACE,
                       ':': TokenType.COLON,  ';': TokenType.SEMI,
                       '=': TokenType.ASSIGN };
      if (single[ch]) {
        this.advance();
        this.tokens.push(new Token(single[ch], ch, startLine, startCol));
        continue;
      }

      // Unknown character → error léxico
      this.errors.push(new LexerError(
        `Carácter inesperado '${ch}'`, startLine, startCol
      ));
      this.advance();
    }

    this.tokens.push(new Token(TokenType.EOF, '<EOF>', this.line, this.col));
    return this.tokens;
  }

  _skipWhitespace() {
    while (this.pos < this.source.length && this.isWS(this.peek())) this.advance();
  }
}
