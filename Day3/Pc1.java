package Day3;
 class K {
	void put(int a) {
		System.out.println(a);
	}
	void put(float b) {
		System.out.println(b);
	}
	void put(String c) {
		System.out.println(c);
	}
	}
 class Pc1{
	public static void main(String[] args) {
		K k=new K();
		k.put(1);
		k.put(2.0f);
		k.put("chandu");
				
		
	}
}
