package model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductDto(
        String title,
        Double price,
        String description,
        String image,
        String category
) {
}
