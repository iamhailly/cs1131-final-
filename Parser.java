import java.util.List;
import java.util.ArrayList;

/**
 * Parser: turns Tiny text into a tree. Lab 13 writes the part that parses
 * one expression; Milestone 1 of the Final Project adds the statements.
 * Hailly, Jason, Zeke, Koen
 */
public class Parser {
   private Tokenizer tokens;       // the tokens of the line being parsed
   private int lineNumber = 0;     // for error messages; parse( ) will set it
   private String[] lines;
   private int nextLine = 0;

   /** Parses one expression, given as text such as "2 + ( 3 * 4 )". */
   public static Expr parseExpression( String text ) {
      Parser parser = new Parser( );
      parser.tokens = new Tokenizer( text );
      Expr tree = parser.expression( );
      if (parser.tokens.hasNext()) {
	      throw new SyntaxError(parser.lineNumber, "unexpected '" + parser.tokens.peek() + "'");
	 	}
      return tree;
   }

   /** Parses a whole Tiny program. Milestone 1 of the Final Project. */
   public static Program parse( String source ) {
      //throw new UnsupportedOperationException( "Parser.parse is not written yet" );
      Parser parser = new Parser();
      parser.lines = source.split("\\n");
      return new Program(parser.parseBlock(false));
   
   }

   private List<Stmt> parseBlock(boolean insideBlock) {
      List<Stmt> body = new ArrayList<>();

      while (nextLine < lines.length) {
         lineNumber = nextLine + 1;
         tokens = new Tokenizer(lines[nextLine++]);

         if (!tokens.hasNext() || tokens.peek().startsWith("#")){
            continue;
         }
         if (tokens.peek().equals("end")) {
            tokens.next();
            if (tokens.hasNext()){
               throw new SyntaxError(lineNumber, "unexpected '" + tokens.peek() + "'");
            }
            if (!insideBlock){
               throw new SyntaxError(lineNumber, "'end' without an if or while" );
            }
            return body;
         }
         body.add(parseStmt(tokens));
      }
      if (insideBlock) {
         throw new SyntaxError(lineNumber, "expected 'end'" );
      }
      return body;
   }

   private Stmt parseStmt(Tokenizer t){
      String word = t.next();
      switch (word) {
         case "let": return parseLet(t);
         case "read": return parseRead(t);
         case "write": return parseWrite(t);
         case "if": return parseIf(t);
         case "while": return parseWhile(t);
         case "size": return parseSize(t);
         case "fill": return parseFill(t);
         case "stroke": return parseStroke(t);
         case "line": return parseLine(t);
         case "circle": return parseCircle(t);
         case "rectangle": return parseRect(t);
         case "polygon": return parsePoly(t);
         case "text" : return parseText(t);
         default: throw new SyntaxError(lineNumber, "unknown command `" + word + "`");
      }
   }

   private Stmt parseLet(Tokenizer t) {
      if (!t.hasNext()) {
         throw new SyntaxError(lineNumber, "expected a variable name after 'let'");
      }

      String name = t.next();
      if (!isName(name)) {
         throw new SyntaxError(lineNumber, "'" + name + "' is not a valid variable name");
      }

      if (!t.hasNext() || !t.next().equals("=")) {
         throw new SyntaxError(lineNumber, "expected '=' after the variable name");
      }

      Expr value = expression();

      if (t.hasNext()) {
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }

      return new LetStmt(name, value);
   }


   private Stmt parseRead(Tokenizer t) {
      if (!t.hasNext()) {
         throw new SyntaxError(lineNumber, "expected a variable name after 'read'");
      }

      String name = t.next();
      if (!isName(name)) {
         throw new SyntaxError(lineNumber, "'" + name + "' is not a valid variable name");
      }

      if (t.hasNext()) {
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }

      return new ReadStmt(name);
   }


   private Stmt parseWrite(Tokenizer t) {
      if (!t.hasNext()) {
         throw new SyntaxError(lineNumber, "expected an expression after 'write'");
      }

      Expr value = expression();

      if (t.hasNext()) {
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }

      return new WriteStmt(value);
   }


   private Stmt parseIf(Tokenizer t) {
      if (!t.hasNext()) {
         throw new SyntaxError(lineNumber, "expected an expression after 'if'");
      }

      Expr condition = expression();

      if (!t.hasNext() || !t.next().equals("then")) { //cant use next could break the code
         throw new SyntaxError(lineNumber, "expected 'then'");
      }
      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }

      List<Stmt> body = parseBlock(true);
      return new IfStmt(condition, body);
   }


   private Stmt parseWhile(Tokenizer t) {
      if (!t.hasNext()) {
         throw new SyntaxError(lineNumber, "expected an expression after 'while'");
      }

      Expr condition = expression();

      if (!t.hasNext() || !t.next().equals("do")) { 
         throw new SyntaxError(lineNumber, "expected 'do'");
      }
      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }

      List<Stmt> body = parseBlock(true);
      return new WhileStmt(condition, body);
   }


   private Stmt parseSize(Tokenizer t) {
      if(!t.hasNext()) {
         throw new SyntaxError(lineNumber, "expected an expression after 'size'");
      }

      List<Expr> args = new ArrayList<>();
      args.add(operand());

      if (!t.hasNext()) {
         throw new SyntaxError(lineNumber, "expected a second expression after 'size'");
      }
      args.add(operand());

      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }
      return new DrawStmt("size", args);
   }
   

   private Stmt parseFill(Tokenizer t){
      List <Expr> args = new ArrayList<>();
      for (int i=0; i<4; i++){
         if(!t.hasNext()) {
            throw new SyntaxError(lineNumber, "expected 4 expressions after 'fill'");
      }
      args.add(operand());
      }
      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }
      return new DrawStmt("fill", args);
   }


    private Stmt parseStroke(Tokenizer t){
      List <Expr> args = new ArrayList<>();
      for (int i=0; i<4; i++){
         if(!t.hasNext()) {
            throw new SyntaxError(lineNumber, "expected 4 expressions after 'stroke'");
      }
      args.add(operand());
      }
      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }
      return new DrawStmt("stroke", args);
   }

 private Stmt parseLine(Tokenizer t){
      List <Expr> args = new ArrayList<>();
      for (int i=0; i<4; i++){
         if(!t.hasNext()) {
            throw new SyntaxError(lineNumber, "expected 4 expressions after 'line'");
      }
      args.add(operand());
      }
      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }
      return new DrawStmt("line", args);
   }


   private Stmt parseCircle(Tokenizer t){
      List <Expr> args = new ArrayList<>();
      for (int i=0; i<3; i++){
         if(!t.hasNext()) {
            throw new SyntaxError(lineNumber, "expected 3 expressions after 'circle'");
      }
      args.add(operand());
      }
      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }
      return new DrawStmt("circle", args);
   }

 private Stmt parseRect(Tokenizer t){
      List <Expr> args = new ArrayList<>();
      for (int i=0; i<4; i++){
         if(!t.hasNext()) {
            throw new SyntaxError(lineNumber, "expected 4 expressions after 'rectangle'");
      }
      args.add(operand());
      }
      if (t.hasNext()){
         throw new SyntaxError(lineNumber, "unexpected '" + t.peek() + "'");
      }
      return new DrawStmt("rectangle", args);
   }

  private Stmt parsePoly(Tokenizer t){
   List <Expr> args = new ArrayList<>();
   while(t.hasNext()){
      args.add(operand());
   }
   if (args.size() < 6 || args.size() % 2 == 1){
      throw new SyntaxError(lineNumber, "expected an even amount of expressions after 'polygon");
   }
   return new DrawStmt("polygon", args);
  }


  private Stmt parseText(Tokenizer t){
      List <Expr> args = new ArrayList<>();
      if (!t.hasNext()){
         throw new SyntaxError(lineNumber, "expected an expression after 'text");
      }
      args.add(operand());
      if (!t.hasNext()){
         throw new SyntaxError(lineNumber, "expected a second expression after 'text");
      }
      args.add(operand());
      if (!t.hasNext()){
         throw new SyntaxError(lineNumber, "expected a statement after 'text");
      }
      String words=t.next();
      while (t.hasNext()){
         words+= " " + t.next();
      }
      return new TextStmt(words, args);
  }
   // ---- Steps 4 and 6: operand ::= NUMBER | IDENT | "(" expression ")" ---

   private Expr operand( ) {
      if ( !tokens.hasNext( ) ) {
         throw new SyntaxError( lineNumber, "the expression ends too soon" );
      }
      String token = tokens.next( );
      if (token.equals("(")) {
	Expr tree = expression();
	if (tokens.hasNext() == false) {
		throw new SyntaxError(lineNumber, "expected ')'");
		}
	if (!tokens.next().equals(")")) {
		throw new SyntaxError(lineNumber, "expected ')'");
	}
	return tree;
	}	
      if ( Tokenizer.isNumber( token ) ) {
         return new NumberExpr( token );
      }
      if ( isName( token ) ) {
         return new VarExpr( token );
      }
      throw new SyntaxError( lineNumber,
            "'" + token + "' is not a number, a name, or '('" );
   }

   // ---- Step 5: expression ::= operand ( operator operand )* -------------

   private Expr expression( ) {
      Expr left = operand();
      while (tokens.hasNext() && isOperator(tokens.peek())) {
	      String operator = tokens.next();
	      Expr right = operand();
	      left = new BinaryExpr(left, operator, right);
      }
      return left;
   }

   // ---- given: what kind of token is this? --------------------------------

   /** True for the seven operators of Tiny. */
   private static boolean isOperator( String token ) {
      return token.equals( "+" ) || token.equals( "-" ) || token.equals( "*" )
          || token.equals( "/" ) || token.equals( "<" ) || token.equals( ">" )
          || token.equals( "==" );
   }

   /** True for the words that Tiny keeps for itself. */
   private static boolean isKeyword( String token ) {
      return List.of( "let", "read", "write", "if", "then", "while", "do", "end",
                      "size", "fill", "stroke", "line", "circle", "rectangle",
                      "polygon", "text" ).contains( token );
   }

   /** True for a variable name: a letter, then letters, digits, or underscores; not a keyword. */
   private static boolean isName( String token ) {
      if ( token.isEmpty( ) || isKeyword( token ) || !Character.isLetter( token.charAt( 0 ) ) ) {
         return false;
      }
      for ( int i = 0; i < token.length( ); i++ ) {
         char c = token.charAt( i );
         if ( !Character.isLetterOrDigit( c ) && c != '_' ) {
            return false;
         }
      }
      return true;
   }
}
