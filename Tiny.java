import java.util.List;
import java.util.Scanner;
//import java.io.FileNotFoundException;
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
		   * loop over lines in file
		   * use Parser.parse(); to parse each line and add it to a tree
		   * print final tree;
		   */
		  System.out.println("TODO: implement parsing of " + args[1].toString() + " for --ast");
	      try {
		      File file = new File(args[1]);
		      Scanner scan = new Scanner(file);
		      String all = "";
		      while(scan.hasNextLine()) {
			      all += scan.nextLine() + " \n ";
		      }
		      System.out.println(all);
		      Program tree = Parser.parse(all);
		      System.out.println(tree.tree());
	      } catch ( Exception e) {
		System.out.println("Unable to find " + args[1] + ". please supply a different file");
	      }
      } else if (args.length == 2 && args[0].equals("--pretty")) {
	      //System.out.println("TODO: implement parsing of " + args[1].toString() + " for --pretty");
	      /* same as --ast with the following instead of the final print:
	       * read through the created tree
	       * use related nodes to build the lines they were made from
	       * reconstruct the input file
	       * print the reconstructed version of the input
	       */
		  try {
			  File file = new File(args[1]);
			  Scanner scan = new Scanner(file);
			  String all = "";
			  while(scan.hasNextLine()) {
				  all += scan.nextLine() + " \n ";
			  }
			  System.out.println(all);
			  Program tree = Parser.parse(all);
			  System.out.println(tree.prettyPrint());
		  } catch ( Exception e) {
			  System.out.println("Unable to find " + args[1] + ". please supply a different file");
		  }
      } else {
         System.out.println( "usage: java Tiny --expr \"2 + ( 3 * 4 )\"" );
	 System.out.println( "or: java Tiny --ast <file>" );
	 System.out.println( "or: java Tiny --pretty <file>");
      }
   }

   /** Milestone 2 of the project. It is here so that DefUseTest compiles. */
   public static String defUseTable( List<Stmt> statements ) {
      return "";
   }
}
