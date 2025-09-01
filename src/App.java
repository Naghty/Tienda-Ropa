import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Usuario usuario = new Usuario(1, "Cliente");
        Pedido pedido = new Pedido();
        ConsolaView vista = new ConsolaView();
        AppController controlador = new AppController(usuario, pedido, vista);

        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        controlador.mostrarUsuario();

        while (!salir) {
            System.out.println("Menu:");
            System.out.println("1. Agregar producto");
            System.out.println("2. Eliminar producto");
            System.out.println("3. Pagar y salir");
            System.out.print("Opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    controlador.mostrarCatalogo();
                    System.out.print("Ingrese ID del producto a agregar: ");
                    int idAgregar = sc.nextInt();
                    controlador.agregarProducto(idAgregar);
                    controlador.mostrarCarrito();
                    break;
                case 2:
                    controlador.mostrarCarrito();
                    System.out.print("Ingrese posicion del producto a eliminar: ");
                    int pos = sc.nextInt();
                    controlador.eliminarPorPosicion(pos - 1);
                    controlador.mostrarCarrito();
                    break;
                case 3:
                    controlador.mostrarCarrito();
                    System.out.println("Gracias por su compra!");
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }

        sc.close();
    }
}
