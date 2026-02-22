package klu.SpringBoot_Skill_6;

public class BookList {
	
	private int id;
	private String name;
	private double price;
	private  String title;
	// default constructore 
	public void BookList()
	{
		
	}
	
	
	public BookList(int id, String name, double price, String title) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.title = title;
	}


	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	//Getters and Setters
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	

}
