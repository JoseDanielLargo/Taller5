package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest {
	
	 @Test
	    public void testGetNombre() {
	        ArrayList<ProductoMenu> items = new ArrayList<>();
	        items.add(new ProductoMenu("Hamburguesa sencilla", 10000));

	        Combo combo = new Combo("Combo especial", 0.10, items);

	        assertEquals("Combo especial", combo.getNombre());
	    }

	    @Test
	    public void testGetPrecioAplicaDescuento() {
	        ArrayList<ProductoMenu> items = new ArrayList<>();
	        items.add(new ProductoMenu("Hamburguesa sencilla", 10000));
	        items.add(new ProductoMenu("Papas", 5000));
	        items.add(new ProductoMenu("Gaseosa", 4000));

	        double descuento = 0.10; 
	        Combo combo = new Combo("Combo 3x1", descuento, items);

	        int precioSinDescuento = 10000 + 5000 + 4000; 
	        int precioEsperado = (int) Math.round(precioSinDescuento * (1 - descuento));

	        assertEquals(precioEsperado, combo.getPrecio());
	    }

	    @Test
	    public void testGenerarTextoFacturaIncluyeNombreDescuentoYPrecio() {
	        ArrayList<ProductoMenu> items = new ArrayList<>();
	        items.add(new ProductoMenu("Hamburguesa sencilla", 10000));

	        double descuento = 0.15;
	        Combo combo = new Combo("Combo factura", descuento, items);

	        String factura = combo.generarTextoFactura();

	        assertTrue(factura.contains("Combo Combo factura"));
	        assertTrue(factura.contains("Descuento: " + descuento));
	        assertTrue(factura.contains(String.valueOf(combo.getPrecio())));
	    }

}
