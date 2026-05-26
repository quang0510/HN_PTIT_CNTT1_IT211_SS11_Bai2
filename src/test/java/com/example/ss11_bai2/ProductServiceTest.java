package com.example.ss11_bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductService.ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;
    private ProductService.Product product;

    @BeforeEach
    void setUp() {
        product = new ProductService.Product("P001", 10);
    }

    @Test
    void shouldAddStockSuccessfully() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(product));

        when(productRepository.save(any())).thenReturn(product);

        int result = productService.updateStock("P001", 5);

        assertThat(result).isEqualTo(15);
        assertThat(product.getStockQuantity()).isEqualTo(15);

        verify(productRepository).save(product);
    }

    @Test
    void shouldSubtractStockSuccessfully() {

        when(productRepository.findById("P001"))
                .thenReturn(Optional.of(product));

        when(productRepository.save(any()))
                .thenReturn(product);

        int result = productService.updateStock("P001", -4);

        assertThat(result).isEqualTo(6);
        assertThat(product.getStockQuantity()).isEqualTo(6);

        verify(productRepository).save(product);
    }

    @Test
    void shouldThrowException_WhenStockWouldBecomeNegative() {

        when(productRepository.findById("P001"))
                .thenReturn(Optional.of(product));

        assertThatThrownBy(() ->
                productService.updateStock("P001", -20)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Resulting stock would be negative");

        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldThrowException_WhenProductNotFound() {

        when(productRepository.findById("P999"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                productService.updateStock("P999", 5)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product not found with ID: P999");

        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldCallSaveAfterUpdatingStock() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(product));

        when(productRepository.save(any())).thenReturn(product);

        productService.updateStock("P001", 3);

        verify(productRepository, times(1)).save(product);
    }
}