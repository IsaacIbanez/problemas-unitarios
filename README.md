# Pruebas unitarias - Tema IV

Proyecto Maven con JUnit 5. Cada problema está en su paquete dentro de `es.ingsoft`.

Para ejecutar los tests: `mvn test`

Notas:
- Los importes `BigDecimal` se comparan con `compareTo`.
- En Receipt (5 y 8) la base de datos se pasa por el constructor para poder usar un fake en los tests. En el 8 lo mismo con la impresora.
- En Forest-Fire y SIR el azar se saca a una interfaz `Chance` para poder controlarlo en los tests.

Nota: las clases de `src/main` las he hecho con ayuda de IA, solo para poder ejecutar los tests y comprobar que funcionan.
# problemas-unitarios
