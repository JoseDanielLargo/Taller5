package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
	
	@Test
    public void testConstructorYGetters() {
        ProductoMenu p = new ProductoMenu("Hamburguesa sencilla", 15000);

        assertEquals("Hamburguesa sencilla", p.getNombre());
        assertEquals(15000, p.getPrecio());
    }

    @Test
    public void testGenerarTextoFacturaFormato() {
        ProductoMenu p = new ProductoMenu("Papas medianas", 6000);

        String esperado = "Papas medianas\n" +
                          "            6000\n";

        assertEquals(esperado, p.generarTextoFactura());
    }

}
