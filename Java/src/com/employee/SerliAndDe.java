package com.employee;
import java.io.*;

public class SerliAndDe {
	public static void main(String[] args)throws IOException,ClassNotFoundException{
		FileOutputStream fos = new FileOutputStream("C:\\Users\\2481605\\eclipse-workspace\\guidewire\\Java\\src\\com\\employee\\Emp.java");
		ObjectOutputStream obs = new ObjectOutputStream(fos);
		obs.writeObject(new Emp(101,"kamal",18000));
		
		FileInputStream fis = new FileInputStream("C:\\Users\\2481605\\eclipse-workspace\\guidewire\\Java\\src\\com\\employee\\Emp.java");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Emp e =(Emp)ois.readObject();
		System.out.println(e.eid+":::"+e.name+":::"+e.sal);
	}

}
