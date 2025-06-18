package com.csego.webshop;

import com.csego.webshop.entity.Product;
import com.csego.webshop.repository.ProductRepository;
import com.csego.webshop.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product sampleProduct;

    @BeforeEach
    void setUp() {
        // Példa termék létrehozása, ID nélkül, hiszen a repository által generált
        sampleProduct = new Product("Teszt termék", 10, 1000);
    }

    @Test
    void testGetAllProducts() {
        // Adat előkészítése
        List<Product> products = Arrays.asList(
                sampleProduct,
                new Product("Másik termék", 5, 500)
        );
        when(productRepository.findAll()).thenReturn(products);

        // Metódus meghívása
        List<Product> result = productService.getAllProducts();

        // Ellenőrzés
        assertEquals(2, result.size(), "A visszakapott lista mérete legyen 2");
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void testSaveProduct() {
        // Metódus meghívása
        productService.saveProduct(sampleProduct);

        // Ellenőrizzük, hogy a repository.save metódust hívtuk
        verify(productRepository, times(1)).save(sampleProduct);
    }

    @Test
    void testDeleteProduct() {
        Long idToDelete = 1L;

        // Metódus meghívása
        productService.deleteProduct(idToDelete);

        // Ellenőrzés
        verify(productRepository, times(1)).deleteById(idToDelete);
    }

    @Test
    void testUpdateStock_ProductExists() {
        // Példa termék, amire módosítjuk a készletet
        sampleProduct.setRaktaron(10);
        when(productRepository.findById(1L)).thenReturn(Optional.of(sampleProduct));

        int newStock = 20;
        productService.updateStock(1L, newStock);

        // Ellenőrzés, hogy a termék készlete átíródott
        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productRepository).save(productCaptor.capture());
        Product updatedProduct = productCaptor.getValue();
        assertEquals(newStock, updatedProduct.getRaktaron(), "A készletnek meg kell egyeznie az új értékkel");
    }

    @Test
    void testUpdateStock_ProductDoesNotExist() {
        when(productRepository.findById(anyLong())).thenReturn(Optional.empty());

        productService.updateStock(1L, 50);
        verify(productRepository, never()).save(any(Product.class));
    }
}
