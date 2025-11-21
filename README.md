ENUNCIADO:
Desarrollar un programa en Java que simule el registro y funcionamiento de diferentes dispositivos electrónicos.
Debe aplicarse: encapsulamiento, herencia, polimorfismo, sobrescritura, manejo de listas y excepciones personalizadas.
Requerimientos del programa
1.	Crear una clase padre llamada Dispositivo con atributos privados (marca, modelo, precio).
2.	Implementar getters y setters para aplicar encapsulamiento, validando datos incorrectos.
3.	Crear dos clases hijas:
        o	Laptop
        o	Telefono
        Ambas deben heredar de Dispositivo.
4.	La clase padre debe incluir un método mostrarInfo() que luego será sobrescrito en cada clase hija para demostrar polimorfismo.
5.	Crear una excepción personalizada llamada DatoInvalidoException, la cual debe lanzarse cuando se ingrese un precio negativo o una marca vacía.
6.	En el método main, crear un ArrayList de tipo Dispositivo, registrar objetos de tipo Laptop y Telefono, y mostrar la información usando polimorfismo.
7.	Capturar excepciones con try–catch cuando se creen dispositivos con datos inválido

Evidencias:

<img width="484" height="701" alt="image" src="https://github.com/user-attachments/assets/8276a2d8-0a8d-4ca4-8050-4af2b8b7e40c" />
<img width="480" height="613" alt="image" src="https://github.com/user-attachments/assets/5cf29737-277d-4401-b242-4297f1947c95" />
<img width="478" height="231" alt="image" src="https://github.com/user-attachments/assets/d172e0e4-5116-4289-8dd1-16824ed42e10" />

