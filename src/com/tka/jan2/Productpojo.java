package com.tka.jan2;

public class Productpojo {
         

	

	private int p_id;
	private String p_name;
	private int price;
	private String category;
	
	public Productpojo(int p_id, String p_name, int price, String category) {
		super();
		this.p_id = p_id;
		this.p_name = p_name;
		this.price = price;
		this.category = category;
	}

	public int getP_id() {
		return p_id;
	}

	public void setP_id(int p_id) {
		this.p_id = p_id;
	}

	public String getP_name() {
		return p_name;
	}

	public void setP_name(String p_name) {
		this.p_name = p_name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
	@Override
	public String toString() {
		return "Productpojo [p_id=" + p_id + ", p_name=" + p_name + ", price=" + price + ", category=" + category
				+ ", getP_id()=" + getP_id() + ", getP_name()=" + getP_name() + ", getPrice()=" + getPrice()
				+ ", getCategory()=" + getCategory() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
	
}
