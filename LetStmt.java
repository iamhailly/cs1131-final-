/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

import java.util.LinkedHashSet;
import java.util.Set;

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
		return indent(depth) + "let " + var + " =\n"
     		+ expr.tree(depth + 1);
	}

	public String def() {
		return var;
	}

	public Set<String> use(){
		Set<String> out = new LinkedHashSet<>();
		expr.collectVars(out);
		return out;
	}

	public void run(Machine machine){
		machine.set(var,expr.value(machine));
	}
}
