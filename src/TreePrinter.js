// ─────────────────────────────────────────────────────────────────────────────
// TreePrinter.js — Imprime el árbol de análisis sintáctico en formato texto
// ─────────────────────────────────────────────────────────────────────────────

export function printTree(node, prefix = '', isLast = true) {
  const connector = isLast ? '└── ' : '├── ';
  const label = node.value !== null
    ? `[${node.type}] "${node.value}"`
    : `[${node.type}]`;
  console.log(prefix + (prefix ? connector : '') + label);

  const childPrefix = prefix + (isLast ? '    ' : '│   ');
  for (let i = 0; i < node.children.length; i++) {
    printTree(node.children[i], childPrefix, i === node.children.length - 1);
  }
}

export function treeToString(node, prefix = '', isLast = true) {
  const connector = isLast ? '└── ' : '├── ';
  const label = node.value !== null
    ? `[${node.type}] "${node.value}"`
    : `[${node.type}]`;
  let result = prefix + (prefix ? connector : '') + label + '\n';

  const childPrefix = prefix + (isLast ? '    ' : '│   ');
  for (let i = 0; i < node.children.length; i++) {
    result += treeToString(node.children[i], childPrefix, i === node.children.length - 1);
  }
  return result;
}
