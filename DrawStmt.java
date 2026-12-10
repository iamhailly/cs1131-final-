/*
 * Koen, Hailly, Zeke, Jason, Micah
*/

import java.util.ArrayList;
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

    public void run(Machine machine){
        int[] fillL = machine.getFill();
        Rgba fill = new Rgba (fillL[0], fillL[1], fillL[2], fillL[3]/100.0);
        int[] strokeL = machine.getStroke();
        Rgba stroke = new Rgba (strokeL[0], strokeL[1], strokeL[2], strokeL[3]/100.0);
        List<Integer> argsInt = new ArrayList<>();
        for (Expr arg : args){
            argsInt.add(Integer.parseInt(arg.show()));
        }
        switch(word){
            case "size": machine.bitmap().open(argsInt.get(0), argsInt.get(1)); break;
            case "fill": machine.setFill(argsInt.get(0), argsInt.get(1), argsInt.get(2), argsInt.get(3)); break;
            case "stroke": machine.setStroke(argsInt.get(0), argsInt.get(1), argsInt.get(2), argsInt.get(3)); break;
            case "line": new Line(argsInt.get(0), argsInt.get(1), argsInt.get(2), argsInt.get(3), fill, stroke).draw(machine.bitmap().gc()); break;
            case "circle": new Circle(argsInt.get(0), argsInt.get(1), argsInt.get(2), fill, stroke).draw(machine.bitmap().gc()); break;
            case "rectangle": new Rect(argsInt.get(0), argsInt.get(1), argsInt.get(2), argsInt.get(3), fill, stroke).draw(machine.bitmap().gc()); break;
            case "polygon":
                List<Double> xPoints = new ArrayList<>();
                List<Double> yPoints = new ArrayList<>();
                for (int i=0; i<argsInt.size(); i++){
                    if (i%2==0){
                        xPoints.add((double)argsInt.get(i));
                    } else {
                        yPoints.add((double)argsInt.get(i));
                    }
                }
                new Polygon(xPoints,yPoints,fill,stroke).draw(machine.bitmap().gc());
                break;
        }
    }
}