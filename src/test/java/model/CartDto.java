package model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CartDto(
        Long userId,
        List<CartProductDto> products
) {
}
