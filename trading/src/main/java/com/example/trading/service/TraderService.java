package com.example.trading.service;

import com.example.trading.model.Trader;

import java.util.List;

public interface TraderService {
    public Trader register(Trader trader);
    public List<Trader> getAllTrader();
    public Trader getTraderByEmail(String email);
    public Trader updateName(Trader trader);
    public Trader addMoney(Trader trader);
}
