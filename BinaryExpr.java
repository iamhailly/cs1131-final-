import java.util.Set;

/**
 * BinaryExpr: an operator and its two operands, each one a tree.
 * Lab 13, Step 3.
 * Koen, Hailly, Zeke, Jason, Micah
 */
public class BinaryExpr extends Expr {
   private final Expr left;
   private final String operator;
   private final Expr right;

   public BinaryExpr( Expr left, String operator, Expr right ) {
      this.left = left;
      this.operator = operator;
      this.right = right;
   }

   /** The left operand, the operator, and the right operand, as Tiny text. */
   @Override
   public String show( ) {
      String rightText;
      if (right instanceof BinaryExpr) {
         rightText = "( " + right.show() + " )";
      }
      else {
         rightText = right.show();
      }

      return left.show( ) + " " + operator + " " + rightText;
   }

   /** The operator's line, then each operand's lines, one level deeper. */
   @Override
   public String tree( int depth ) {
      return indent( depth ) + "binary " + operator + "\n"
           + left.tree( depth + 1 )
           + right.tree( depth + 1 );
   }

   /** The variables of the left operand, then those of the right. */
   @Override
   public void collectVars( Set<String> out ) {
      left.collectVars( out );
      right.collectVars( out );
   }

   @Override
   public int value(Machine machine) {
      int leftValue = this.left.value(machine);
      int rightValue = this.right.value(machine);

      switch (operator) {
         case "+":
            return leftValue + rightValue;
         case "-":
            return leftValue - rightValue;
         case "*":
            return leftValue * rightValue;
         case "/":
            if (rightValue == 0) {
               throw new RunError("division by zero");
            }
            else {
               return leftValue / rightValue;
            }
         case "<":
            if (leftValue < rightValue) {
               return 1;
            }
            else {
               return 0;
            }
         case ">":
            if (leftValue > rightValue) {
               return 1;
            }
            else {
               return 0;
            }
         case "==":
            if (leftValue == rightValue) {
               return 1;
            }
            else {
               return 0;
            }
         default:
            throw new IllegalArgumentException("unknown operator: " + operator);
      } 
   }
}
