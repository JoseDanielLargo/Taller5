package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;





public class ProductoAjustadoTest {
	
	 @Test
	    public void testGetNombreUsaNombreProductoBase() {
	        ProductoMenu base = new ProductoMenu("Hamburguesa sencilla", 12000);
	        ProductoAjustado ajustado = new ProductoAjustado(base);

	        assertEquals("Hamburguesa sencilla", ajustado.getNombre());
	    }

	    @Test
	    public void testGetPrecioSinModificacionesEsIgualAlBase() {
	        ProductoMenu base = new ProductoMenu("Hamburguesa sencilla", 12000);
	        ProductoAjustado ajustado = new ProductoAjustado(base);

	        
	        assertEquals(12000, ajustado.getPrecio());
	    }

	    @Test
	    public void testGenerarTextoFacturaIncluyeNombreYPrecio() {
	        ProductoMenu base = new ProductoMenu("Hamburguesa sencilla", 12000);
	        ProductoAjustado ajustado = new ProductoAjustado(base);

	        String factura = ajustado.generarTextoFactura();

	        assertTrue(factura.contains("Hamburguesa sencilla"));
	        assertTrue(factura.contains(String.valueOf(ajustado.getPrecio())));
	    }

}
