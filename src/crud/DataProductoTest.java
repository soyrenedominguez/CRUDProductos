package crud;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DataProductoTest {
	

	@Test
	void testInsertarProducto() {
		Producto p = new Producto(11,"a","a",1,1);
		assertTrue(p.insertarProducto());
	}

	@Test
	void testCargarProducto() {
		Producto p = new Producto(3,"a","a",1,1);
		assertTrue(p.cargarProducto());
		
	}

	@Test
	void testEliminarProducto() {
		Producto p = new Producto(2,"a","a",1,1);
		assertTrue(p.eliminarProducto());
	}

	@Test
	void testActualizarProducto() {
		Producto p = new Producto(99,"a","a",1,1);
		assertTrue(p.actualizarProducto());
	}

}
