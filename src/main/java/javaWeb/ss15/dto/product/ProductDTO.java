package javaWeb.ss15.dto.product;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {

    @NotBlank(message = "Name không được để trống")
    @Size(max = 255, message = "Name tối đa 255 ký tự")
    private String name;

    @Size(max = 1000, message = "Description tối đa 1000 ký tự")
    private String description;

    @NotNull(message = "Price không được null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price phải > 0")
    @Digits(integer = 13, fraction = 2, message = "Price tối đa 15 chữ số, 2 số thập phân")
    private BigDecimal price;

    @NotBlank(message = "Size không được để trống")
    private String size;

    private String toppings;
}