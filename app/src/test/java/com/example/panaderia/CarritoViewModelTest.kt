package com.example.panaderia

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.example.panaderia.data.model.Producto
import com.example.panaderia.viewmodel.CarritoViewModel
import io.mockk.every
import io.mockk.mockk
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas unitarias para CarritoViewModel
 * Valida lógica del carrito de compras
 *
 * Nota: Usa MockK para crear un mock de Application y SharedPreferences
 * ya que CarritoViewModel necesita Application context para la persistencia local
 */
class CarritoViewModelTest {

    private lateinit var viewModel: CarritoViewModel
    private lateinit var mockApplication: Application
    private lateinit var mockContext: Context
    private lateinit var mockSharedPreferences: SharedPreferences
    private lateinit var mockEditor: SharedPreferences.Editor

    @Before
    fun setup() {
        // Mock de SharedPreferences y Editor
        mockEditor = mockk(relaxed = true)
        mockSharedPreferences = mockk(relaxed = true)

        every { mockSharedPreferences.edit() } returns mockEditor
        every { mockSharedPreferences.getString(any(), any()) } returns null
        every { mockSharedPreferences.getBoolean(any(), any()) } returns false
        every { mockSharedPreferences.getInt(any(), any()) } returns 0
        every { mockSharedPreferences.getLong(any(), any()) } returns 0L
        every { mockEditor.putString(any(), any()) } returns mockEditor
        every { mockEditor.putBoolean(any(), any()) } returns mockEditor
        every { mockEditor.putInt(any(), any()) } returns mockEditor
        every { mockEditor.putLong(any(), any()) } returns mockEditor
        every { mockEditor.apply() } returns Unit
        every { mockEditor.commit() } returns true
        every { mockEditor.remove(any()) } returns mockEditor
        every { mockEditor.clear() } returns mockEditor

        // Mock de Context
        mockContext = mockk(relaxed = true)
        every { mockContext.getSharedPreferences(any(), any()) } returns mockSharedPreferences

        // Mock de Application
        mockApplication = mockk(relaxed = true)
        every { mockApplication.applicationContext } returns mockContext

        // Crear ViewModel con el mock
        viewModel = CarritoViewModel(mockApplication)
    }

    @Test
    fun agregarProducto_alCarritoVacio_incrementaCantidadItems() {
        // Given
        val producto = Producto(id = 1, nombre = "Pan", precio = 2.0)

        // When
        viewModel.agregarProducto(producto)

        // Then
        assertTrue(viewModel.items.value.isNotEmpty())
        assertEquals(1, viewModel.items.value.size)
    }

    @Test
    fun agregarProducto_incrementaCantidad_siYaExiste() {
        // Given
        val producto = Producto(id = 1, nombre = "Pan", precio = 2.0)
        viewModel.agregarProducto(producto)

        // When
        viewModel.agregarProducto(producto)

        // Then
        assertEquals(1, viewModel.items.value.size)
        assertEquals(2, viewModel.items.value[0].cantidad)
    }

    @Test
    fun eliminarProducto_removeDeLista() {
        // Given
        val producto = Producto(id = 1, nombre = "Pan", precio = 2.0)
        viewModel.agregarProducto(producto)

        // When
        viewModel.eliminarProducto(producto.id)

        // Then
        assertTrue(viewModel.items.value.isEmpty())
    }

    @Test
    fun actualizarCantidad_cambiaLaCantidad() {
        // Given
        val producto = Producto(id = 1, nombre = "Pan", precio = 2.0)
        viewModel.agregarProducto(producto)

        // When
        viewModel.actualizarCantidad(producto.id, 5)

        // Then
        assertEquals(5, viewModel.items.value[0].cantidad)
    }

    @Test
    fun total_conUnProducto_calculaCorrectamente() {
        // Given
        val producto = Producto(id = 1, nombre = "Pan", precio = 2.0)
        viewModel.agregarProducto(producto)

        // Then
        assertEquals(2.0, viewModel.total.value, 0.01)
    }

    @Test
    fun total_conVariosProductos_sumaTodosLosMontos() {
        // Given
        val producto1 = Producto(id = 1, nombre = "Pan", precio = 2.0)
        val producto2 = Producto(id = 2, nombre = "Pastel", precio = 5.0)
        viewModel.agregarProducto(producto1)
        viewModel.agregarProducto(producto2)

        // Then
        assertEquals(7.0, viewModel.total.value, 0.01)
    }

    @Test
    fun total_conVariasCantidades_multiplicaPreciosPorCantidad() {
        // Given
        val producto = Producto(id = 1, nombre = "Pan", precio = 2.0)
        viewModel.agregarProducto(producto, 3)

        // Then
        assertEquals(6.0, viewModel.total.value, 0.01)
    }

    @Test
    fun vaciarCarrito_eliminaTodosLosItems() {
        // Given
        val producto1 = Producto(id = 1, nombre = "Pan", precio = 2.0)
        val producto2 = Producto(id = 2, nombre = "Pastel", precio = 5.0)
        viewModel.agregarProducto(producto1)
        viewModel.agregarProducto(producto2)

        // When
        viewModel.vaciarCarrito()

        // Then
        assertTrue(viewModel.items.value.isEmpty())
        assertEquals(0.0, viewModel.total.value, 0.01)
    }

    @Test
    fun carritoVacio_totalEsCero() {
        // Then
        assertEquals(0.0, viewModel.total.value, 0.01)
    }

    @Test
    fun getCantidadTotal_sumaCantidades() {
        // Given
        val producto1 = Producto(id = 1, nombre = "Pan", precio = 2.0)
        val producto2 = Producto(id = 2, nombre = "Pastel", precio = 5.0)
        viewModel.agregarProducto(producto1, 2)
        viewModel.agregarProducto(producto2, 3)

        // When
        val cantidadTotal = viewModel.getCantidadTotal()

        // Then
        assertEquals(5, cantidadTotal)
    }
}

