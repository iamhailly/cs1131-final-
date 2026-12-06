import java.util.List;

public class IfStmt extends Stmt{
    private String expr;
	private List<Stmt> body;

	public IfStmt(String expr, List<Stmt> body){
		this.expr=expr;
		this.body=body;
	}
	public String show(){
		return "if " + expr;
	}

	public String tree(int depth){
		return indent(depth) + show() + "\n";
	}

	public String def(){
		return null;
	}
}
