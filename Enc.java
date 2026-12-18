package chandu1;

class En{
	private int age;
	private int rn;
	private String name;
	
	En(int age,int rn,String name) {
		this.age=age;
		this.rn=rn;
		this.name=name;
	}
	int getAge(){
		return age;
		
	}
	int getrn() {
		return rn;
	}
	String getname() {
		return name;
	}
	
}
class Enc{
	public static void main(String[] args) {
		En e=new En(20,82,"chandu");
		String f=e.getname();
		int a=e.getAge();
		int b=e.getrn();
		System.out.println(f);
		System.out.println(a);
		System.out.println(b);
			
	}
	
}


