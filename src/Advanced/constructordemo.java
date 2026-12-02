package Advanced;

public class constructordemo {
	
	public constructordemo()
	{
		System.out.println("im in constructordemo");
	}
	public constructordemo(String str)
	{
		System.out.println(str);
	}
	
	public constructordemo(int a, int b)
	{
		System.out.println("im in constructordemo with parameters");
		System.out.println(a);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//constructordemo cd = new constructordemo();
		constructordemo cd = new constructordemo(2,5);
		constructordemo cd1 = new constructordemo("aslam");

	}

}
