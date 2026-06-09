package br.com.brightspot.api.repository;

import br.com.brightspot.api.domain.Telemetria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelemetriaRepository extends JpaRepository<Telemetria, Long> {
    Page<Telemetria> findByGadgetId(Long gadgetId, Pageable pageable);
}
