package com.raj.Demo;

public class Product 
{
	
	   int productId;
	   String productName;
	   double productPrize;
	   
	   
   public Product(int productId, String productName, double productPrize) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrize = productPrize;
	}
   
   public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getProductPrize() {
		return productPrize;
	}
	public void setProductPrize(double productPrize) {
		this.productPrize = productPrize;
	}
   
   
   

}
