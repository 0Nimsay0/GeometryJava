package model;

public class Square {
	private double side;
	private String description;
	
	public Square(String description, double side) {
		validateSide(side);
		this.description = description;
		this.side = side;
	}
	public String getDescription() {
		return description;
	}
	
	public double area(){
		return side * side;
	}
	public Double getSide() {
		return side;
	}
	
	public void setSide(double side) {
		validateSide(side);
		this.side = side;
	}
	
	private void validateSide(double side) {
		if(side <= 0) {
			throw new IllegalArgumentException("Lado do quadrado não pode ser menor ou igual a zero");
		}
	}
}
