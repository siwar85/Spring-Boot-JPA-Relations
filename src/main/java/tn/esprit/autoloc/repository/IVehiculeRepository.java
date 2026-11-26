package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    // Véhicule -> reservations -> contrat -> idContrat
    List<Vehicule> findByReservationsContratIdContrat(Long idContrat);
    // SQL natif : véhicules liés à une maintenance
    @Query(value = """
            SELECT v.*
            FROM vehicule v
            INNER JOIN maintenance m ON m.vehicule_id_vehicule = v.id_vehicule
            WHERE m.id_maintenance = :idMaintenance
            """, nativeQuery = true)
    List<Vehicule> findVehiculesByMaintenanceId(@Param("idMaintenance") Long idMaintenance);

}