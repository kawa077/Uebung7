package h1;

public class H1_main {
	public static void main(String[] args) {
		Zahl a=new Zahl();
		a.num = -121;
		a.setEven();
        a.setSmall();
        a.setPositive();
		System.out.println(a.even);
		System.out.println(a.small);
		System.out.println(a.positive);
	}

}
