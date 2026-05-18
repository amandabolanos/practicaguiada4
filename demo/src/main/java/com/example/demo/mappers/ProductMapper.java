package com.example.demo.mappers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.demo.dtos.ProductDto;
import com.example.demo.dtos.ProductRequestDto;
import com.example.demo.entities.Product;
import com.example.demo.models.ProductRequestModel;
import com.example.demo.models.ProductResponseModel;

@Component
public class ProductMapper {
    // Primer bloque de tu imagen: Convierte un solo objeto
    public ProductDto toProductDto(Product product) {
        if (product == null) {
            return null;
        }

       return new ProductDto(
            product.getResourceId(),
            product.getName(),         
            product.getDescription(),  
            product.getPrice()        
        );
    }

    // Segundo bloque: Convierte una lista completa usando Streams API
    public List<ProductDto> toProductDtoList(List<Product> products) {
        if (products == null) {
            return null;
        }

        return products.stream()
                .map(this::toProductDto) // Usa el método de arriba para cada elemento
                .collect(Collectors.toList());
    }

    public ProductResponseModel toProductResponseModel(ProductDto productDto){
        if(productDto == null){
            return null;
        }

        return new ProductResponseModel(productDto.name(), productDto.description(), productDto.price());
    }

    public List<ProductResponseModel> toProducResponseModelList(List<ProductDto> productsDtos) {
        if (productsDtos == null) {
            return null;
        }

        return productsDtos.stream()
                .map(this::toProductResponseModel) // Usa el método de arriba para cada elemento
                .collect(Collectors.toList());
    }

    public ProductRequestDto toProductRequestDto(ProductRequestModel product){
        if(product == null){
            return null;

        }
        ProductRequestDto productDto = new ProductRequestDto();
        productDto.setName(product.name());
        productDto.setDescription(product.description());
        productDto.setPrice(product.price());
        
        return productDto;

    }
}
