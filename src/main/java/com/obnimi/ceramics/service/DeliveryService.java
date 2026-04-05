package com.obnimi.ceramics.service;


import com.obnimi.ceramics.clients.cdek.dto.CDEKDeliveryPoints;
import com.obnimi.ceramics.clients.cdek.service.CDEKService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final CDEKService cdekService;

    @Transactional
    public List<CDEKDeliveryPoints> getAllOffices(String company) {
        return switch (company.toLowerCase()) {
            case "cdek" ->  cdekService.getAllOffices();
            default -> throw new IllegalArgumentException("Неизвестная компания: " + company);
        };
    }
}
