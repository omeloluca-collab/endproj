package com.ebac.printservice.controller;

import com.ebac.printservice.model.OrderEvent;
import com.ebac.printservice.service.PrintOrderConsumer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/prints")
public class PrintController {

    private final PrintOrderConsumer printOrderConsumer;

    public PrintController(PrintOrderConsumer printOrderConsumer) {
        this.printOrderConsumer = printOrderConsumer;
    }

    @GetMapping
    public List<OrderEvent> listPrintedOrders() {
        return printOrderConsumer.listPrintedOrders();
    }

    @GetMapping("/count")
    public Map<String, Long> countPrintedOrders() {
        return Map.of("total", printOrderConsumer.countPrintedOrders());
    }
}
