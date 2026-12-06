import java.util.List;

public class WhileStmt extends Stmt{
	private Expr expr;
	private List<Stmt> body;

	public WhileStmt(Expr expr, List<Stmt> body) {
		this.expr = expr;
		this.body = body;
	}
	public String show() {
		return "while " + expr.show();
	}

	public String tree(int depth) {
		return indent(depth) + show() + "\n";
	}

	public String def() {
		return null;
	}
}
