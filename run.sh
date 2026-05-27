#!/bin/bash
mkdir -p bin
echo "Compilando..."
javac --module-path /usr/share/openjfx/lib --add-modules javafx.controls,javafx.graphics -d bin src/model/*.java src/view/*.java src/controller/*.java
if [ $? -eq 0 ]; then
    echo "Ejecutando..."
    java --module-path /usr/share/openjfx/lib --add-modules javafx.controls,javafx.graphics -cp bin controller.Main
else
    echo "Error en la compilación. Verifica que tienes openjfx instalado: sudo apt install openjfx"
fi
