public class Main{
    public static void main(String[] args){
        System.out.println("Hi from Java");

        int a = 10;
        int b = 20;

        System.out.println("Sum: " + (a+b));
        System.out.println("Java version: " + System.getProperty("java.version"));
    }
}

/*
Main.java (source code) ---javac---> Main.class (bytecode) ---java---> JVM (Execution of bytecode) [Class loading & linking | Interpreter, JIT Compiler] ---CPU---> Execution on hardware

--- --- --- --- --- --- ---

- Interpreter -> ejecuta las instrucciones del bytecode mediante las rutinas nativas del intérprete.
- JIT Compiler -> Transforma bytecode en código máquina durante la ejecución, especialmente las partes del programa que se ejecutan frecuentemente (hot code)
- CPU -> Ejecuta código máquina, ya sea del propio intérprete o el generado por el JIT

--- --- --- --- --- --- ---

Cuando ejecutamos `java Main` --> No estamos diciendo "ejecuta el archivo Main", sino "Carga la clase Main y ejecuta su método main"

La JVM, mediante su mecanismo de carga de clases (Class Loader):
1. Busca la clase Main en el classpath (conjunto de ubicaciones donde Java busca las clases y recursos de una aplicación)
2. Encuentra la clase Main.class
3. Carga la clase en memoria
4. Realiza el enlazado y la inicialización necesarios
5. Invoca su método `public static void main(String[] args)`

Ejemplo, podemos hacer `java Main`
o `java -cp . Main`

*/