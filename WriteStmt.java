public class WriteStmt extends Stmt{
	private Expr expr;

	public WriteStmt(Expr expr) {
		this.expr = expr;
	}
	public String show() {
		return "write " + expr.show();
	}

	public String tree(int depth) {
		return indent(depth) + show() + "\n";
	}

	public String def() {
		return null;
	}
}
