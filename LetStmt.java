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
		return indent(depth) + show() + "\n";
	}

	public String def() {
		return var;
	}
}
