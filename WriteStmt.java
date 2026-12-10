/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

import java.util.LinkedHashSet;
import java.util.Set;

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

	public Set<String> use(){
		Set<String> out = new LinkedHashSet<>();
		expr.collectVars(out);
		return out;
	}

	public void run(Machine machine){
		machine.write(expr.value(machine));
	}
}
