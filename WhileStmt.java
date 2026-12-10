/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

import java.util.LinkedHashSet;
import java.util.Set;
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
		StringBuilder out = new StringBuilder(indent(depth) + "while\n" + expr.tree(depth + 1) + indent(depth) + "do\n");
		
		for (Stmt s : body) {
   			out.append(s.tree(depth + 1));
		}
		
		return out.toString();
	}

	public String prettyPrint(int depth) {
		StringBuilder out = new StringBuilder(indent(depth) + show() + " do\n");
		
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
		while (expr.value(machine) > 0){
			for (Stmt stmt : body){
				stmt.run(machine);
			}
		}
	}
}
