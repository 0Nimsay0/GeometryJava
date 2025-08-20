package model;

public class Circle {
	private double ray;
	private String description;
	
	public Circle(String description, double ray) {
		validateRay(ray);
		this.description = description;
		this.ray = ray;
	}
	public String getDescription() {
		return description;
	}
	
	public double area(){
		return Math.PI * ray * ray;
	}
	public Double getRay() {
		return ray;
	}
	
	public void setRay(double ray) {
		validateRay(ray);
		this.ray = ray;
	}
	
	private void validateRay(double ray) {
		if(ray <= 0) {
			throw new IllegalArgumentException("Raio não pode ser negativo");
		}
	}
	
	
}
