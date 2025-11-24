package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest {
	
	

    @Test
    public void testCalculosDePrecio() {
        Pedido pedido = new Pedido("Natalia", "Calle 123");

        ProductoMenu p1 = new ProductoMenu("Hamburguesa sencilla", 15000);
        ProductoMenu p2 = new ProductoMenu("Papas medianas", 6000);

        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);

        int netoEsperado = 15000 + 6000;
        int ivaEsperado = (int) (netoEsperado * 0.19);
        int totalEsperado = netoEsperado + ivaEsperado;

        assertEquals(totalEsperado, pedido.getPrecioTotalPedido());

        String factura = pedido.generarTextoFactura();
        assertTrue(factura.contains("Precio Neto:  " + netoEsperado));
        assertTrue(factura.contains("IVA:          " + ivaEsperado));
        assertTrue(factura.contains("Precio Total: " + totalEsperado));
    }

    @Test
    public void testGenerarTextoFacturaIncluyeClienteYProductos() {
        Pedido pedido = new Pedido("Natalia", "Calle 123");

        ProductoMenu p1 = new ProductoMenu("Hamburguesa sencilla", 15000);
        pedido.agregarProducto(p1);

        String factura = pedido.generarTextoFactura();

        assertTrue(factura.contains("Cliente: Natalia"));
        assertTrue(factura.contains("Dirección: Calle 123"));
        assertTrue(factura.contains("Hamburguesa sencilla"));
        assertTrue(factura.contains("15000"));
    }

    @Test
    public void testGuardarFactura(@TempDir Path tempDir) throws FileNotFoundException, IOException {
        Pedido pedido = new Pedido("Natalia", "Calle 123");
        ProductoMenu p1 = new ProductoMenu("Hamburguesa sencilla", 15000);
        pedido.agregarProducto(p1);

        File archivo = tempDir.resolve("facturaTest.txt").toFile();
        pedido.guardarFactura(archivo);

        assertTrue(archivo.exists());

        String contenido = Files.readString(archivo.toPath());
        assertEquals(pedido.generarTextoFactura(), contenido);
    }

}
