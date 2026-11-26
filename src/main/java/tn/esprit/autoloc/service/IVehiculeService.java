package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule create(Vehicule vehicule);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    Vehicule affecterAAgence(Long idVehicule, Long idAgence);

    Vehicule affecterVehiculeAEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> findVehiculesByContrat(Long idContrat);

    List<Vehicule> findVehiculesByMaintenance(Long idMaintenance);
}