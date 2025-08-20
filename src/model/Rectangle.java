package model;

public class Rectangle {
	private double side;
	private double base;
	private String description;
	
	public Rectangle(String description, double side, double base) {
		validateBase(base);
		validateSide(side);
		this.description = description;
		this.side = side;
		this.base = base;
	}
	
	public String getDescription() {
		return description;
	}
	
	public double getBase() {
		return base;
	}
	
	public double area(){
		return side * base;
	}
	public Double getSide() {
		return side;
	}
	
	public void setSide(double side) {
		validateSide(side);
		this.side = side;
	}
	public void setBase(double base) {
		validateBase(base);
		this.base = base;
	}
	
	
	private void validateSide(double side) {
		if(side <= 0) {
			throw new IllegalArgumentException("Lado do retangulo não pode ser menor ou igual a zero");
		}
	}
	private void validateBase(double base) {
		if(base <= 0) {
			throw new IllegalArgumentException("Base do retangulo não pode ser menor ou igual a zero");
		}
	}
}
