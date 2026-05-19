package com.cointrack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Portfolio {
    private Map<String, Coin> coins;

    public Portfolio(){

        coins = new HashMap<>();


    }

    public void addCoin(Coin coin){
        coins.put(coin.getId(), coin);
    }

    public Coin getCoin(String id){
        return coins.get(id);
    }

    public boolean hasCoin(String id){
        return coins.containsKey(id);
    }


    public List<Coin> getAllCoins() {
        return new ArrayList<>(coins.values());
    }

    public double getTotalValue(){
        double total = 0;
        for (Map.Entry<String, Coin> entry : coins.entrySet()) {
            Coin current = entry.getValue();
            total += current.getCurrentPrice() * current.getTotalQuantity();

        }
        return total;
    }

    public int getTotalCoins(){
        return coins.size();
    }




















}
