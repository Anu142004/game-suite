@echo off
cd /d "%~dp0"

:: Compile if needed (optional)
:: javac GamePanel.java SnakeGame.java PacmanGame.java

:: Run the Java programs (each in its own window)
start java GamePanel
start java SnakeGame
start java PacmanGame

pause
