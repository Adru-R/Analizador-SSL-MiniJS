// ─────────────────────────────────────────────────────────────────────────────
// Interpreter.js — Evaluador / Intérprete del AST
// Recorre el árbol y ejecuta el programa como lo haría un intérprete básico
// ─────────────────────────────────────────────────────────────────────────────

export class Interpreter {
  constructor() {
    this.memory  = new Map();   // tabla de variables { id -> valor }
    this.output  = [];          // salidas generadas por output(...)
  }

  // ── Entry point ────────────────────────────────────────────────────────────
  run(ast) {
    if (!ast) return;
    this._visitProg(ast);
  }

  // ── Visitors ───────────────────────────────────────────────────────────────
  _visitProg(node) {
    for (const child of node.children) this._visitStatement(child);
  }

  _visitStatement(node) {
    switch (node.type) {
      case 'switchStatement':     return this._visitSwitch(node);
      case 'assignmentStatement': return this._visitAssign(node);
      case 'outputStatement':     return this._visitOutput(node);
      default:
        // should not reach here
        break;
    }
  }

  // switch(id) { case ...: ... default: ... }
  _visitSwitch(node) {
    // node.children: token('switch'), token('('), Identifier, token(')'),
    //                token('{'), [caseSections...], [defaultSection], token('}')
    const idNode = node.children.find(c => c.type === 'Identifier');
    const switchVal = this.memory.get(idNode.value);

    let matched = false;

    for (const child of node.children) {
      if (child.type === 'caseSection') {
        const caseConst = this._evalConstant(child.children.find(c => c.type === 'constant'));
        if (!matched && String(switchVal) === String(caseConst)) {
          matched = true;
          // execute all statements in this case
          for (const c of child.children) {
            if (['switchStatement','assignmentStatement','outputStatement'].includes(c.type))
              this._visitStatement(c);
          }
        }
      } else if (child.type === 'defaultSection' && !matched) {
        for (const c of child.children) {
          if (['switchStatement','assignmentStatement','outputStatement'].includes(c.type))
            this._visitStatement(c);
        }
      }
    }
  }

  // id = constant;
  _visitAssign(node) {
    const idNode    = node.children.find(c => c.type === 'Identifier');
    const constNode = node.children.find(c => c.type === 'constant');
    const value = this._evalConstant(constNode);
    this.memory.set(idNode.value, value);
  }

  // output("text");
  _visitOutput(node) {
    const litNode = node.children.find(c => c.type === 'TextLiteral');
    // Remove surrounding quotes
    const text = litNode.value.slice(1, -1);
    this.output.push(text);
    console.log(`  → output: ${text}`);
  }

  // Evaluate a constant node → value
  _evalConstant(node) {
    if (!node) return undefined;
    const child = node.children[0];
    if (!child) return undefined;
    if (child.type === 'Number')      return Number(child.value);
    if (child.type === 'TextLiteral') return child.value.slice(1, -1);
    return undefined;
  }
}
