import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;

/**
 * Tiny: the driver of the Final Project, as far as Lab 13 takes it.
 * java Tiny --expr "2 + ( 3 * 4 )" parses one expression and prints its
 * tree. The other options are Milestone 1 and Milestone 2 of the project.
 * Koen, Hailly, Zeke, Jason, Micah
 */

public class Tiny {
   public static void main( String[] args ) { 
      if ( args.length == 2 && args[ 0 ].equals( "--expr" ) ) {
         try {
            Expr tree = Parser.parseExpression( args[ 1 ] );
            if ( tree == null ) {
               System.out.println( "no tree yet: operand( ) returned null" );
            } else {
               System.out.print( tree.tree( 0 ) );
            }
         } catch ( SyntaxError e ) {
            System.out.println( e.getMessage( ) );
         }
      } else if (args.length == 2 && args[0].equals("--ast")) {
		  /* Take in file,
		   * use Parser.parse(); to parse each line and add it to a tree
		   * print final tree;
		   */
	      try {
		      File file = new File(args[1]);
		      Scanner scan = new Scanner(file);
		      String all = "";
		      while(scan.hasNextLine()) {
			      all += scan.nextLine() + "\n ";
		      }
		      Program tree = Parser.parse(all);
		      System.out.println(tree.tree());
	      } catch ( Exception e) {
		System.out.println("Unable to find and/or process" + args[1] + ". please supply a different file");
	      }
      } else if (args.length == 2 && args[0].equals("--pretty")) {
	      /* same as --ast, just with a different final print method:*/
		  try {
			  File file = new File(args[1]);
			  Scanner scan = new Scanner(file);
			  String all = "";
			  while(scan.hasNextLine()) {
				  all += scan.nextLine() + "\n ";
			  }
			  Program tree = Parser.parse(all);
			  System.out.println(tree.prettyPrint());
		  } catch ( Exception e) {
			  System.out.println("Unable to find and/or " + args[1] + ". please supply a different file");
		  }
      } else if (args.length >= 2 && args[0].equals("--run")) {
	      try {
		      ArrayList<File> files = new ArrayList<File>();
		      for ( int i = 1; i < args.length; i++) {
			files.add(new File(args[i]));
		      }
		      Machine machine = new Machine( new Scanner(System.in), new Bitmap());
		      for ( File fi : files ) {
			Scanner scan = new Scanner(fi);
			String all = "";
			while(scan.hasNextLine()) {
			      all += scan.nextLine() + "\n ";
		      	}
		      	Program tree = Parser.parse(all);
				tree.run(machine);
			//TODO: before next i++ runs, make machine do something with tree
		      }
		      System.out.println(machine.output());
	      } catch ( Exception e) {
		      System.out.println(e.getMessage());
	      }
	  } else if (args.length == 2 && args[0].equals("--defuse")) {
	      try {
		      File file = new File(args[1]);
		      Scanner scan = new Scanner(file);
		      String all = "";
		      while(scan.hasNextLine()) {
			      all += scan.nextLine() + "\n ";
		      }
			  Program tree = Parser.parse(all);
			  System.out.println(defUseTable(tree.statements()));
			} catch ( Exception e) {
			  System.out.println("Unable to find and/or " + args[1] + ". please supply a different file");
		  }  
      } else {
         System.out.println( "usage: java Tiny --expr \"2 + ( 3 * 4 )\"" );
	 System.out.println( "or: java Tiny --ast <file>" );
	 System.out.println( "or: java Tiny --pretty <file>");
	 System.out.println( "or: java Tiny --run <file(s)>");
      }
   }

   /** Milestone 2 of the project. It is here so that DefUseTest compiles. */
   public static String defUseTable( List<Stmt> statements ) {
	   int lineNumber = 1;
	   String out = "#   statement                 def     use\n";
	   String include;
	   for (Stmt stmt : statements){
		   out += rightMargin(lineNumber++ + "", 4) + rightMargin(stmt.show(), 26) + rightMargin(stmt.def() != null ? stmt.def() : "-",8);
		   include = "";
		   for (String str : stmt.use()){
			   include += str+", ";
		   }
		   include = !include.isBlank() ? include.substring(0, include.length()-2) : "";
		   out += (stmt.use().isEmpty() ? "-" : include) + "\n";
	   }
      return out;
   }

   private static String rightMargin(String text, int spacing){
	   if (text.length() < spacing){
		   return text + " ".repeat(spacing - text.length());
	   }
	   return text;
   }
}
