class Box{
	int feet;
	int inch;
}

class Display{
	static void change(Box obj){
		obj.feet+=5;
		obj.inch+=5;
	}
	
	static void change(int num){
		num+=5;
	}
}

class TestRef{
	public static void main(String arg[]){
		Box ob=new Box();
		ob.feet=10;
		ob.inch=10;
		Display.change(ob);
		System.out.println("ob.feet: "+ob.feet);
		System.out.println("ob.inch: "+ob.inch);
		
		int num=10;
		Display.change(num);
		System.out.println("num: "+num);
		
	}
}