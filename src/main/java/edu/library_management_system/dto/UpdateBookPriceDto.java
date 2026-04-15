package edu.library_management_system.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;

@Getter
public class UpdateBookPriceDto {
	@Min(value = 1,message = "Price must be greater than 0 ")
	//change the datatype double to Double (non-primitive)
	private Double price;

}
