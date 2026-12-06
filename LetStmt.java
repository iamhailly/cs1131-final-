public class LetStmt extends Stmt{
	private String var;
	private String expr;

	public LetStmt(String var, String expr){
		this.var=var;
		this.expr=expr;
	}

	public String show(){
		return "let " + var + " = " + expr;
	}

	public String tree(int depth){
		return indent(depth) + show() + "\n";
	}

	public String def(){
		return var;
	}
}
