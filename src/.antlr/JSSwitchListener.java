// Generated from c:/Users/adrux/OneDrive/Documentos/Analizador SSL MiniJS/ssl-antlr-analizador/src/JSSwitch.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JSSwitchParser}.
 */
public interface JSSwitchListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link JSSwitchParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(JSSwitchParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSSwitchParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(JSSwitchParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchStmt}
	 * labeled alternative in {@link JSSwitchParser#simpleStatement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStmt(JSSwitchParser.SwitchStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchStmt}
	 * labeled alternative in {@link JSSwitchParser#simpleStatement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStmt(JSSwitchParser.SwitchStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignStmt}
	 * labeled alternative in {@link JSSwitchParser#simpleStatement}.
	 * @param ctx the parse tree
	 */
	void enterAssignStmt(JSSwitchParser.AssignStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignStmt}
	 * labeled alternative in {@link JSSwitchParser#simpleStatement}.
	 * @param ctx the parse tree
	 */
	void exitAssignStmt(JSSwitchParser.AssignStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OutputStmt}
	 * labeled alternative in {@link JSSwitchParser#simpleStatement}.
	 * @param ctx the parse tree
	 */
	void enterOutputStmt(JSSwitchParser.OutputStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OutputStmt}
	 * labeled alternative in {@link JSSwitchParser#simpleStatement}.
	 * @param ctx the parse tree
	 */
	void exitOutputStmt(JSSwitchParser.OutputStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSSwitchParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatement(JSSwitchParser.SwitchStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSSwitchParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatement(JSSwitchParser.SwitchStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSSwitchParser#caseSection}.
	 * @param ctx the parse tree
	 */
	void enterCaseSection(JSSwitchParser.CaseSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSSwitchParser#caseSection}.
	 * @param ctx the parse tree
	 */
	void exitCaseSection(JSSwitchParser.CaseSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSSwitchParser#defaultSection}.
	 * @param ctx the parse tree
	 */
	void enterDefaultSection(JSSwitchParser.DefaultSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSSwitchParser#defaultSection}.
	 * @param ctx the parse tree
	 */
	void exitDefaultSection(JSSwitchParser.DefaultSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSSwitchParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentStatement(JSSwitchParser.AssignmentStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSSwitchParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentStatement(JSSwitchParser.AssignmentStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSSwitchParser#outputStatement}.
	 * @param ctx the parse tree
	 */
	void enterOutputStatement(JSSwitchParser.OutputStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSSwitchParser#outputStatement}.
	 * @param ctx the parse tree
	 */
	void exitOutputStatement(JSSwitchParser.OutputStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstNumber}
	 * labeled alternative in {@link JSSwitchParser#constant}.
	 * @param ctx the parse tree
	 */
	void enterConstNumber(JSSwitchParser.ConstNumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstNumber}
	 * labeled alternative in {@link JSSwitchParser#constant}.
	 * @param ctx the parse tree
	 */
	void exitConstNumber(JSSwitchParser.ConstNumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstText}
	 * labeled alternative in {@link JSSwitchParser#constant}.
	 * @param ctx the parse tree
	 */
	void enterConstText(JSSwitchParser.ConstTextContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstText}
	 * labeled alternative in {@link JSSwitchParser#constant}.
	 * @param ctx the parse tree
	 */
	void exitConstText(JSSwitchParser.ConstTextContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSSwitchParser#textLiteral}.
	 * @param ctx the parse tree
	 */
	void enterTextLiteral(JSSwitchParser.TextLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSSwitchParser#textLiteral}.
	 * @param ctx the parse tree
	 */
	void exitTextLiteral(JSSwitchParser.TextLiteralContext ctx);
}