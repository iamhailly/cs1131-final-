/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DrawStmt extends Stmt {
    private final String word;
    private final List<Expr> args;



    public DrawStmt(String word, List<Expr> args) {
        this.word = word;
        this.args = args;
    }

    @Override
    public String show() {
        StringBuilder sb = new StringBuilder(word);
        for (Expr arg : args) {
            sb.append(" ");

            if (arg instanceof BinaryExpr) {
                sb.append("( ").append(arg.show()).append(" )");

            } else {
                sb.append(arg.show());
            }
        }
        return sb.toString();
    }

    @Override
    public String tree(int depth) {
        StringBuilder sb = new StringBuilder();
        sb.append("  ".repeat(depth)).append(word).append("\n");
        for (Expr arg : args) {
            sb.append(arg.tree(depth +1));
        }
        return sb.toString();

    }

    @Override
    public String def() {
        return null;
    }

    public Set<String> use(){
        Set<String> out = new LinkedHashSet<>();
        for (Expr oper : args){
            oper.collectVars(out);
        }
        return out;
    }
}