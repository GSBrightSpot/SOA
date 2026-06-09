package br.com.brightspot.api.repository;

import br.com.brightspot.api.domain.Alerta;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertaRepository extends JpaRepository<Alerta, Long> {
    Page<Alerta> findByGadgetId(Long gadgetId, Pageable pageable);

}
