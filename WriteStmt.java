/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

public class WriteStmt extends Stmt{
	private Expr expr;

	public WriteStmt(Expr expr) {
		this.expr = expr;
	}
	public String show() {
		return "write " + expr.show();
	}

	public String tree(int depth) {
		return indent(depth) + "write\n"
     		+ expr.tree(depth + 1);
	}

	public String def() {
		return null;
	}
}
