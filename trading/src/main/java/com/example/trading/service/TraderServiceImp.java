package com.example.trading.service;

import com.example.trading.model.Trader;
import com.example.trading.repository.TraderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TraderServiceImp implements TraderService{
    TraderRepository traderRep;

    @Autowired
    public TraderServiceImp(TraderRepository traderRep) {
        this.traderRep = traderRep;
    }

    @Override
    public Trader register(Trader trader) {
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        trader.setCreatedAt(timestamp);
        return traderRep.save(trader);
    }

    @Override
    public List<Trader> getAllTrader() {
        return traderRep.findAllByOrderByIdAsc();
    }

    @Override
    public Trader getTraderByEmail(String email) {
        return traderRep.findByEmail(email).orElse(null);
    }

    @Override
    public Trader updateName(Trader trader) {
        Trader tra = getTraderByEmail(trader.getEmail());
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        trader.setUpdateAt(timestamp);
        tra.setEmail(trader.getEmail());
        return traderRep.save(tra);

    }

    @Override
    public Trader addMoney(Trader trader) {
        Trader tra = getTraderByEmail(trader.getEmail());
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        trader.setUpdateAt(timestamp);
        tra.setBalance(tra.getBalance() + trader.getBalance());
        return traderRep.save(tra);
    }
}
