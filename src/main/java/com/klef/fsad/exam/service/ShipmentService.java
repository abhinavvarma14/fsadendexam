package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    public Shipment addShipment(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }

    public Shipment updateShipment(Integer id, Shipment shipment) {
        Shipment existingShipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipment not found with id: " + id));

        existingShipment.setName(shipment.getName());
        existingShipment.setShipmentDate(shipment.getShipmentDate());
        existingShipment.setStatus(shipment.getStatus());
        existingShipment.setDescription(shipment.getDescription());

        return shipmentRepository.save(existingShipment);
    }
}
