/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

public class LetStmt extends Stmt{
	private String var;
	private Expr expr;

	public LetStmt(String var, Expr expr) {
		this.var = var;
		this.expr = expr;
	}

	public String show() {
		return "let " + var + " = " + expr.show();
	}

	public String tree(int depth) {
		return indent(depth) + "let " + var + " =\n"
     		+ expr.tree(depth + 1);
	}

	public String def() {
		return var;
	}
}
