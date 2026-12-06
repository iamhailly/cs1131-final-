import java.util.List;

public class WhileStmt extends Stmt{
	private String expr;
	private List<Stmt> body;

	public WhileStmt(String expr, List<Stmt> body){
		this.expr=expr;
		this.body=body;
	}
	public String show(){
		return "while " + expr;
	}

	public String tree(int depth){
		return indent(depth) + show() + "\n";
	}

	public String def(){
		return null;
	}
}
