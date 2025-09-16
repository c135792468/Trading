package com.example.trading.controllers;

import com.example.trading.model.Trader;
import com.example.trading.service.TraderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trading/traders")
public class TraderController {
    TraderService traderService;

    @Autowired
    public TraderController(TraderService traderService) {
        this.traderService = traderService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Trader trader){
        if(traderService.getTraderByEmail(trader.getEmail()) != null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email already Exists");
        }
        else{
            Trader registered = traderService.register(trader);
            return ResponseEntity.status(HttpStatus.CREATED).body(registered);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Trader>> getAllTrader(){
       return ResponseEntity.ok(traderService.getAllTrader());
    }

    @GetMapping
    public ResponseEntity<?> getTraderByEmail(@RequestParam String email){
        Trader trader = traderService.getTraderByEmail(email);
        if (trader == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        }
        else{
            return ResponseEntity.ok(trader);
        }
    }

    @PutMapping
    public ResponseEntity<?> updateName(@RequestBody Trader trader){
        if(traderService.getTraderByEmail(trader.getEmail()) == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        }
        else{
            Trader updated = traderService.updateName(trader);
            return ResponseEntity.ok(updated);
        }
    }

    @PutMapping("/add")
    public ResponseEntity<?> addMoney(@RequestBody Trader trader){
        if(traderService.getTraderByEmail(trader.getEmail()) == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        }
        else{
            Trader updated = traderService.addMoney(trader);
            return ResponseEntity.ok(updated);
        }
    }



}
