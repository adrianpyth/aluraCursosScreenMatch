/*
 * package com.aluracursos.screenmatch;
 * 
 * import com.aluracursos.screenmatch.model.Serie;
 * import com.aluracursos.screenmatch.principal.Principal;
 * import com.aluracursos.screenmatch.repository.SerieRepository;
 * import com.aluracursos.screenmatch.service.ConsultaGemini;
 * 
 * import javax.swing.Spring;
 * 
 * import org.springframework.beans.factory.annotation.Autowired;
 * import org.springframework.boot.CommandLineRunner;
 * import org.springframework.boot.SpringApplication;
 * import org.springframework.boot.autoconfigure.SpringBootApplication;
 * 
 * @SpringBootApplication
 * public class ScreenmatchApplication implements CommandLineRunner {
 */

// Inyectamos el repositorio de Serie para poder usarlo en la aplicación
// Esto permite que podamos guardar, buscar y manipular series en la base de
// datos
// usando las funcionalidades de Spring Data JPA.
// El repositorio se inyecta automáticamente por Spring gracias a la anotación
// @Autowired
// Se crea el constructor de la clase Principal que recibe el repositorio como
// parámetro
// Esto permite que la clase Principal tenga acceso al repositorio para realizar
// operaciones
// de base de datos, como guardar series o buscar episodios.
/*
 * @Autowired se utiliza para inyectar dependencias y permitir que Spring
 * gestione la creación y configuración de los objetos necesarios en la
 * aplicación.
 * El constructor predeterminado en la clase Serie es requerido por JPA para
 * poder crear instancias de la entidad al recuperar datos de la base de datos.
 */
/*
 * @Autowired
 * private SerieRepository repository;
 * 
 * @Autowired
 * private ConsultaGemini consultaGemini;
 * 
 * public static void main(String[] args) {
 * SpringApplication.run(ScreenmatchApplication.class, args);
 * }
 * 
 * @Override
 * public void run(String... args) throws Exception {
 * Principal principal = new Principal(repository, consultaGemini);
 * principal.muestraElMenu();
 * 
 * }
 * }
 */
