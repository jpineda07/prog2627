# Ejercicio 50. Interpretar un diagrama UML

## Diagrama UML

1. **¿Cómo se llama la clase?**
   La clase se llama Producto.

2. **¿Cuántos atributos tiene?**
   Tiene 3 atributos: nombre, precio y stock.

3. **¿Qué visibilidad tienen los atributos?**
   Tienen visibilidad privada (private), indicada por el signo - delante de cada atributo.

4. **¿Cuántos métodos aparecen?**
   Aparecen 4 métodos : getNombre(), getPrecio(), vender(cantidad: int) y reponer(cantidad: int)` 5 contando el constructor. 

5. **¿Cuál es el constructor?**
   El constructor es + Producto(nombre: String, precio: double, stock: int). Se identifica por ser público (+), llamarse igual que la clase (Producto) y no tener return.

6. **¿Qué tipo de dato devuelve vender()?**
   Devuelve un dato de tipo boolean (por ejemplo, true si la venta se realiza con éxito y false si no hay suficiente stock).

7. **¿Qué parámetros recibe reponer()?**
   Recibe un parámetro llamado cantidad de tipo entero (int).

8. **¿Qué atributos deberían implementarse como privados en Java?**
   Los tres atributos (nombre, precio y stock).