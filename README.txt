La solución se basa en crear una clase abstracta que define las características de cualquier
dispositivo y a partir de ella, construir varias clases hijas (como luz, cámara y termostato)
que implementan sus propias caracteristicas mediante herencia y polimorfismo, luego se desarrolla
un controlador central que mantiene una lista de estos dispositivos y permite administrarlos sin
conocer su tipo exacto, aprovechando el polimorfismo para encenderlos, apagarlos y mostrar su estado y luego
desde el metodo Main se crean distintos dispositivos, se agregan al controlador y se ejecutan las acciones
mostrando los resultados en consola.