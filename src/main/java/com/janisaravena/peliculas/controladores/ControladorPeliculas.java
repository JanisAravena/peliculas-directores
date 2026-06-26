package com.janisaravena.peliculas.controladores;

import java.text.Normalizer;
import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/peliculas")
public class ControladorPeliculas {

	private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

	public ControladorPeliculas() {
		listaPeliculas.put("Winnie the Pooh", "Don Hall");
		listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
		listaPeliculas.put("Tarzán", "Kevin Lima");
		listaPeliculas.put("Mulán", "Barry Cook");
		listaPeliculas.put("Oliver", "Kevin Lima");
		listaPeliculas.put("Big Hero 6", "Don Hall");
	}

	private String normalizar(String texto) {
		String normalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);
		return normalizado.replaceAll("[\\p{InCombiningDiacriticalMarks}]", "").toLowerCase();
	}

	@GetMapping("")
	public String obtenerTodasLasPeliculas() {
		String resultado = "";

		for (String pelicula : listaPeliculas.keySet()) {
			resultado += pelicula + " - Director: " + listaPeliculas.get(pelicula) + "<br>";
		}

		return resultado;
	}

	@GetMapping("/{nombre}")
	public String obtenerPeliculaPorNombre(@PathVariable("nombre") String nombre) {
		String nombreNormalizado = normalizar(nombre);

		for (String pelicula : listaPeliculas.keySet()) {
			if (normalizar(pelicula).equals(nombreNormalizado)) {
				return "Película: " + pelicula + ", Director: " + listaPeliculas.get(pelicula);
			}
		}

		return "La película no se encuentra en nuestra lista.";
	}

	@GetMapping("/director/{nombre}")
	public String obtenerPeliculasPorDirector(@PathVariable("nombre") String nombre) {
		String resultado = "";

		for (String pelicula : listaPeliculas.keySet()) {
			String director = listaPeliculas.get(pelicula);
			if (director.equalsIgnoreCase(nombre)) {
				resultado += "Película: " + pelicula + ", dirigida por " + director + "<br>";
			}
		}

		if (resultado.isEmpty()) {
			return "No contamos con películas con ese director en nuestra lista.";
		}

		return resultado;
	}
}
