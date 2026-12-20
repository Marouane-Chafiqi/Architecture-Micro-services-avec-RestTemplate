package com.example.car.services;

import com.example.car.entities.Car;
import com.example.car.models.CarResponse;
import com.example.car.models.Client;
import com.example.car.repositories.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarService {

    // Nom du service dans Eureka (résolu par le LoadBalancer)
    private static final String CLIENT_SERVICE_URL = "http://SERVICE-CLIENT/api/client/";

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<CarResponse> findAll() {
        return carRepository.findAll().stream()
                .map(this::mapToCarResponse)
                .collect(Collectors.toList());
    }

    public CarResponse findById(Long id) throws Exception {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new Exception("Voiture non trouvée avec l'ID: " + id));
        return mapToCarResponse(car);
    }

    public Car save(Car car) {
        return carRepository.save(car);
    }

    private CarResponse mapToCarResponse(Car car) {
        Client client = null;
        try {
            if (car.getClientId() != null) {
                client = restTemplate.getForObject(CLIENT_SERVICE_URL + car.getClientId(), Client.class);
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération du client: " + e.getMessage());
        }
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .matricule(car.getMatricule())
                .client(client)
                .build();
    }
}
