import java.util.*;

class Usuario {
    String nombre;
    int id;

    public Usuario(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }
}

class RedSocial {
    private final ArrayList<Usuario> usuarios;
    private final int[][] matrizAdyacencia;
    private final int capacidadMax;
    private int contadorUsuarios;

    public RedSocial(int n) {
        this.capacidadMax = n;
        this.usuarios = new ArrayList<>();
        this.matrizAdyacencia = new int[n][n];
        this.contadorUsuarios = 0;
    }

    public void agregarUsuario(String nombre) {
        if (contadorUsuarios < capacidadMax) {
            Usuario nuevo = new Usuario(nombre, contadorUsuarios);
            usuarios.add(nuevo);
            contadorUsuarios++;
            System.out.println("Usuario '" + nombre + "' agregado.");
        } else {
            System.out.println("Error: Capacidad llena.");
        }
    }

    public void conectar(String nombre1, String nombre2) {
        int id1 = buscarIdPorNombre(nombre1);
        int id2 = buscarIdPorNombre(nombre2);

        if (id1 != -1 && id2 != -1) {
            matrizAdyacencia[id1][id2] = 1;
            matrizAdyacencia[id2][id1] = 1;
            System.out.println("Conexión: " + nombre1 + " <-> " + nombre2);
        }
    }

    private int buscarIdPorNombre(String nombre) {
        for (Usuario u : usuarios) {
            if (u.nombre.equalsIgnoreCase(nombre)) return u.id;
        }
        return -1;
    }

    public void BFS(String nombreInicio) {
        int idInicio = buscarIdPorNombre(nombreInicio);
        if (idInicio == -1) return;

        System.out.print("Recorrido BFS: ");
        boolean[] visitado = new boolean[contadorUsuarios];
        Queue<Integer> cola = new LinkedList<>();

        visitado[idInicio] = true;
        cola.add(idInicio);

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.print(usuarios.get(actual).nombre + " ");

            for (int i = 0; i < contadorUsuarios; i++) {
                if (matrizAdyacencia[actual][i] == 1 && !visitado[i]) {
                    visitado[i] = true;
                    cola.add(i);
                }
            }
        }
        System.out.println();
    }

    public void DFS(String nombreInicio) {
        int idInicio = buscarIdPorNombre(nombreInicio);
        if (idInicio == -1) return;

        System.out.print("Recorrido DFS: ");
        boolean[] visitado = new boolean[contadorUsuarios];
        ejecutarDFS(idInicio, visitado);
        System.out.println();
    }

    private void ejecutarDFS(int id, boolean[] visitado) {
        visitado[id] = true;
        System.out.print(usuarios.get(id).nombre + " ");

        for (int i = 0; i < contadorUsuarios; i++) {
            if (matrizAdyacencia[id][i] == 1 && !visitado[i]) {
                ejecutarDFS(i, visitado);
            }
        }
    }

    public void imprimirAmigos(String nombre) {
        int id = buscarIdPorNombre(nombre);
        if (id == -1) return;

        System.out.print("Amigos de " + nombre + ": ");
        boolean tieneAmigos = false;
        for (int i = 0; i < contadorUsuarios; i++) {
            if (matrizAdyacencia[id][i] == 1) {
                System.out.print(usuarios.get(i).nombre + " ");
                tieneAmigos = true;
            }
        }
        if (!tieneAmigos) System.out.print("(Ninguno)");
        System.out.println("\n");
    }
}

public class Principal {
    public static void main(String[] args) {
        RedSocial red = new RedSocial(6);

        red.agregarUsuario("Ana");
        red.agregarUsuario("Beto");
        red.agregarUsuario("Carla");
        red.agregarUsuario("Daniel");
        red.agregarUsuario("Elena");
        red.agregarUsuario("Fernando");

        red.conectar("Ana", "Beto");
        red.conectar("Ana", "Carla");
        red.conectar("Beto", "Daniel");
        red.conectar("Carla", "Elena");

        System.out.println("-----------------------------------");
        red.imprimirAmigos("Ana");
        red.BFS("Ana");
        red.DFS("Ana");
    }
}
