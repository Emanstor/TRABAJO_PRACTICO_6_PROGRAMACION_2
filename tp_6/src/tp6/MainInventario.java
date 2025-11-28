package tp6;

import java.util.List;

public class MainInventario {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        Producto p1 = new Producto("P001","Arroz 1kg", 1200, 10, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002","Auriculares", 2500, 5, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003","Remera", 1800, 20, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004","Toalla", 900, 3, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005","Cereal", 1400, 7, CategoriaProducto.ALIMENTOS);

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        System.out.println("--- Listar todos los productos ---");
        inventario.listarProductos();

        System.out.println("\n--- Buscar producto por ID P003 ---");
        Producto buscado = inventario.buscarProductoPorId("P003");
        System.out.println(buscado != null ? buscado : "No encontrado.");

        System.out.println("\n--- Filtrar por categoría ALIMENTOS ---");
        List<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        alimentos.forEach(System.out::println);

        System.out.println("\n--- Eliminar producto P004 ---");
        inventario.eliminarProducto("P004");
        inventario.listarProductos();

        System.out.println("\n--- Actualizar stock P002 a 12 ---");
        inventario.actualizarStock("P002", 12);
        System.out.println(inventario.buscarProductoPorId("P002"));

        System.out.println("\n--- Total de stock disponible ---");
        System.out.println(inventario.obtenerTotalStock());

        System.out.println("\n--- Producto con mayor stock ---");
        System.out.println(inventario.obtenerProductoConMayorStock());

        System.out.println("\n--- Filtrar productos con precio entre $1000 y $3000 ---");
        List<Producto> rango = inventario.filtrarProductosPorPrecio(1000, 3000);
        rango.forEach(System.out::println);

        System.out.println("\n--- Categorías disponibles ---");
        inventario.mostrarCategoriasDisponibles();
    }
}
