package com.jspiders.spring_demo.dto;

import lombok.Data;
import lombok.Setter;

@Setter
@Data
public class Product {
	private int productId;
	private String productName;
	private String price;
}
