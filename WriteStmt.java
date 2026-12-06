public class WriteStmt extends Stmt{
	private String expr;

	public WriteStmt(String expr){
		this.expr=expr;
	}
	public String show(){
		return "write " + expr;
	}

	public String tree(int depth){
		return indent(depth) + show() + "\n";
	}

	public String def(){
		return null;
	}
}
