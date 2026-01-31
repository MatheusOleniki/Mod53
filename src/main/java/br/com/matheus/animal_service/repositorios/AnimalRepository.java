package br.com.matheus.animal_service.repositorios;

import br.com.matheus.animal_service.entidades.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.sql.Date;
import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    @Query("SELECT a FROM Animal a WHERE a.dataAdocao is NULL ORDER BY dataEntrada")
    List<Animal> findNotAdopted();

    @Query("SELECT a FROM Animal a WHERE a.dataAdocao is NOT NULL ORDER BY dataEntrada")
    List<Animal> findAdopted();

    @Query("""
        SELECT a.nomeResgatador, COUNT(a)
        FROM Animal a
        WHERE a.dataEntrada BETWEEN :inicio AND :fim
        GROUP BY a.nomeResgatador
        """)
    List<Object[]> countResgatesPorFuncionario(
            Date inicio,
            Date fim
    );
}
