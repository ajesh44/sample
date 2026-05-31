
public class FirstClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Ajesh is my name");
		
		System.out.println("What is your name");
		
		int a[] = {10,20,30,40,50};
		
		System.out.println(a.length);
		
		for(int y :a)
		{
			System.out.print(y+" ");
		}
		
		System.out.println("****");
		
		a[1]=30;
		
		for(int z :a)
		{
			System.out.print(z+" ");
		}
		
		System.out.println("****");
		
		for(int i=a.length-1 ; i >=0 ; i--)
		{
			System.out.print(a[i]+" ");
		}
		
		String ajesh = "AjeshAjesh";
		
		System.out.println();
		
		System.out.println(ajesh.toLowerCase());
		System.out.println(ajesh.toUpperCase());
		System.out.println(ajesh.charAt(0));
		System.out.println(ajesh.indexOf("A"));
		System.out.println(ajesh.lastIndexOf("A"));
		int len = ajesh.length();
		
		System.out.println(len);
		
		
		
		String aje = new String("Yogi");
		String yoge = new String("yogi");
		
		
		
	
		
		System.out.println(aje.equalsIgnoreCase(yoge));
		
		String firstC = "Aje";
		String secondC ="sh";
		
		String com;
		
		com = firstC.concat(secondC);
		
		System.out.println(com);
		
		System.out.println(firstC+"shyw");
		
		System.out.println("abc"+secondC);
		
		String subStringExample = "SUB String Example";
		
		String s[] = subStringExample.split(" ");
		
		for(int i=0 ; i<s.length ;i++)
		{
			System.out.println(s[i]);
		}
		
		for(int i= 0 ;i <5 ;i++)
		{
		   for(int j=0 ;j<=i ;j++)
		   {
		      System.out.print("*");
		   }
		 System.out.println();


		}
		
		
		
		
		
		
	}

}
