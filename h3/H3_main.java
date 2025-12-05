package h3;

public class H3_main {
	public static void main(String[]args) {
		Mensch person=new Mensch();
		
		 person.setName("Elsa");
	     person.setGebJahr(2010);
	     person.setAlter();
	     
	     System.out.println(person.getName());
	     System.out.println(person.getGebJahr());
	     System.out.println(person.getAlter());
	}
}
