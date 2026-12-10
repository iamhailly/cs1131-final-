import java.util.Set;

public class ReadStmt extends Stmt{
	private String var;

	public ReadStmt(String var) {
		this.var = var;
	}

	public String show(){
		return "read " + var;
	}

	public String tree(int depth){
		return indent(depth) + show() + "\n";
	}

	public String def(){
		return var;
	}

	public void run(Machine machine){
		machine.set(var,machine.read());
	}
}
