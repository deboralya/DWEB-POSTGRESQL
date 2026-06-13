package br.edu.ifpb.deb.DWEB;

import br.edu.ifpb.deb.DWEB.model.entity.Disciplina;
import br.edu.ifpb.deb.DWEB.model.entity.Estudante;
import br.edu.ifpb.deb.DWEB.repository.DisciplinaRepository;
import br.edu.ifpb.deb.DWEB.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DwebApplication implements CommandLineRunner {

    @Autowired
    private EstudanteRepository estudanteRepository;

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    public static void main(String[] args) {
        SpringApplication.run(DwebApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Adicionando dados iniciais ===");

        // Estudantes
        Estudante e1 = new Estudante("Debora", 2024002, "Alagoinha", "98888-2222");
        Estudante e2 = new Estudante("Isa", 2024003, "Araçagi", "97777-3333");
        estudanteRepository.save(e1);
        estudanteRepository.save(e2);
        
        // Disciplinas
        Disciplina d1 = new Disciplina("Matemática", 101, "Halisson", 40);
        Disciplina d2 = new Disciplina("Português", 102, "Aline", 35);
        disciplinaRepository.save(d1);
        disciplinaRepository.save(d2);

        System.out.println("Dados salvos com sucesso!");
    }
}