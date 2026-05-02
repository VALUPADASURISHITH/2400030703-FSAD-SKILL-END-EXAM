package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Override
    public String addDelivery(Delivery delivery) {
        if (delivery.getDeliveryId() == null) {
            return "Delivery ID must not be null and must be provided manually.";
        }
        deliveryRepository.save(delivery);
        return "Delivery added successfully.";
    }

    @Override
    public String deleteDelivery(Long id) {
        Optional<Delivery> delivery = deliveryRepository.findById(id);
        if (delivery.isPresent()) {
            deliveryRepository.deleteById(id);
            return "Delivery deleted successfully.";
        } else {
            return "Delivery not found with ID: " + id;
        }
    }
}
