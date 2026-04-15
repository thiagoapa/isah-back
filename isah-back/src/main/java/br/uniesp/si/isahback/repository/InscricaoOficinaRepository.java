package br.uniesp.si.isahback.repository;

import br.uniesp.si.isahback.model.InscricaoOficina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InscricaoOficinaRepository extends JpaRepository<InscricaoOficina, Long> {

}
