package encapsulation;

public class Encap1 {
	
	private int num;
	private String name;
	
	public void setMethod(int num, String name) {
		this.num = num;
		this.name = name;
		
	}
	
	public int getMethod1() {
		
		return num;
	}
	
	public String getMethod2() {
		
		return name;
	}

}
