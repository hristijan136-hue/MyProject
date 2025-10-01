package bkos.com.mk;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class MojTest {

	public static void main(String[] args) throws IOException {
		try { System.out.print("Vnesete eden zbor: ");
			BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in)); 
			String a = br1.readLine().toUpperCase();
			System.out.println("So golemi bukvi: " + a);

		} catch (Exception e) {
			System.out.println(e.toString());
		}

	}

}


