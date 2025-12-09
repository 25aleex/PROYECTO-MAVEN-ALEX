package com.alexgonzalez.demo_maven;

import com.google.gson.Gson;

public class ClasePrueba {

	public static void main (String [] args) {
		Gson gson = new Gson();
		String json = gson.toJson("Hola mundo");
		System.out.print(json);
	
}
}
