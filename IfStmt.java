/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class IfStmt extends Stmt{
    private Expr expr;
	private List<Stmt> body;

	public IfStmt(Expr expr, List<Stmt> body) {
		this.expr = expr;
		this.body = body;
	}
	public String show() {
		return "if " + expr.show();
	}

	public String tree(int depth) {
		StringBuilder out = new StringBuilder(indent(depth) + "if\n" + expr.tree(depth + 1) + indent(depth) + "then\n");
		
		for (Stmt s : body) {
   			out.append(s.tree(depth + 1));
		}
		
		return out.toString();
	}

	public String prettyPrint(int depth) {
		StringBuilder out = new StringBuilder(indent(depth) + show() + " then\n");
		
		for (Stmt s : body) {
   			out.append(s.prettyPrint(depth + 1));
		}
		
		out.append(indent(depth) + "end\n");
		return out.toString();
	}

	public String def() {
		return null;
	}

	public void number(List<Stmt> order, Stmt enclosing) {
		super.number(order, enclosing);
		
		for (Stmt s : body) {
			s.number(order, this);
		}
	}

	public Set<String> use(){
		Set<String> out = new LinkedHashSet<>();
		expr.collectVars(out);
		return out;
	}

	public void run(Machine machine){
		if (expr.value(machine) > 0){
			for (Stmt stmt : body){
				stmt.run(machine);
			}
		}
	}
}
