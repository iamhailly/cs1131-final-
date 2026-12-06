echo "compiling files"
javac --module-path "$JAVAFX_HOME/lib" --add-modules javafx.controls,javafx.swing -cp .:$JUNIT ../*.java
echo " compiliation complete, running tests"
java --module-path "$JAVAJF_HOME/lib" --add-modules javafx.controls,javafx.swing -jar $JUNIT execute --class-path ../. --scan-class-path
