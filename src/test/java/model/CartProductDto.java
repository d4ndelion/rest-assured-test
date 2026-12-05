package model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CartProductDto(
        Long id,
        String title,
        Double price,
        String description,
        String category,
        String image,
        Integer quantity
) {
}
