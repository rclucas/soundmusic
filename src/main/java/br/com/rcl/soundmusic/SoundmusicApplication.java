package br.com.rcl.soundmusic;

import br.com.rcl.soundmusic.principal.Principal;
import br.com.rcl.soundmusic.respository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoundmusicApplication implements CommandLineRunner {

	@Autowired
	private ArtistaRepository repositorio;

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(repositorio);
		principal.exibeMenu();
	}

	public static void main(String[] args) {
		SpringApplication.run(SoundmusicApplication.class, args);
	}

}
