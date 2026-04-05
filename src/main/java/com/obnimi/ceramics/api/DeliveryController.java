package com.obnimi.ceramics.api;

import com.obnimi.ceramics.clients.cdek.dto.CDEKDeliveryPoints;
import com.obnimi.ceramics.enums.Company;
import com.obnimi.ceramics.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/delivery")
@RestController
@RequiredArgsConstructor
public class DeliveryController {
    private final DeliveryService deliveryService;

    @GetMapping("/{company}")
    private ResponseEntity<List<CDEKDeliveryPoints>> getDeliveryPoints(@PathVariable String company) {
        return ResponseEntity.status(HttpStatus.OK).body(deliveryService.getAllOffices(company));
    }
}
