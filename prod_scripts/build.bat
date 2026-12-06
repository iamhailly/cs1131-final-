echo "compiling files"
javac --module-path "$JAVAFX_HOME\lib" --add-modules javafx.controls,javafx.swing -cp .;junit-platform-console-standalone-1.10.2.jar *.java
echo " compiliation complete, running tests"
java --module-path "$JAVAFX_HOME\lib" --add-modules javafx.controls,javafx.swing -jar  junit-platform-console-standalone-1.10.2.jar execute --class-path . --scan-class-path
