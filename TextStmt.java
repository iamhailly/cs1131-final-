/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class TextStmt extends Stmt {
    private final String words;
    private final List<Expr> operands;

   public TextStmt(String words, List<Expr> operands) {
    this.words = words;
    this.operands = operands;
   }
   
   @Override
   public String show() {
        StringBuilder sb = new StringBuilder("text");
        for (Expr o : operands) {
            sb.append(" ");
            if (o instanceof BinaryExpr) {
                sb.append("( ").append(o.show()).append(" )");

            } else {
                sb.append(o.show());
                }
        }
                sb.append(" ").append(words);
                return sb.toString();
            }

        
    
    @Override
   public String tree(int depth) {
    StringBuilder sb = new StringBuilder();
        sb.append("  ".repeat(depth)).append("text \"").append(words).append("\"\n");
        for (Expr o : operands) {
            sb.append(o.tree(depth + 1));
        }
        return sb.toString();
   }

   @Override
   public String def() {
    return null;
   }

    public Set<String> use(){
        Set<String> out = new LinkedHashSet<>();
        for (Expr oper : operands){
            oper.collectVars(out);
        }
        return out;
    }
    public void run(Machine machine){
        int[] fillL = machine.getFill();
        Rgba fill = new Rgba (fillL[0], fillL[1], fillL[2], fillL[3]/100.0);
        int[] strokeL = machine.getStroke();
        Rgba stroke = new Rgba (strokeL[0], strokeL[1], strokeL[2], strokeL[3]/100.0);
        List<Integer> argsInt = new ArrayList<>();
        for (Expr arg : operands){
            argsInt.add(Integer.parseInt(arg.show()));
        };
        new Text(argsInt.get(0),argsInt.get(1),words,fill,stroke).draw(machine.bitmap().gc());
    }
}
   