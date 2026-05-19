package com.cointrack;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CoinGeckoService {

        private static final String BASE_URL = "https://api.coingecko.com/api/v3/simple/price";


        public static Map<String, Double> getPrices(List<String> coinIds) {
            Map<String, Double> prices = new HashMap<>();

            try {
                //join the ids into bitcoin ethereum
                String ids = String.join(",", coinIds);


                //build url
                String url = BASE_URL + "?ids=" + ids + "&vs_currencies=usd";



                //creating client and request
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .build();




                //sending request and get the response body as a String
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());



                //parse Json and fill the map
                JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

                for (String id : coinIds) {
                    double price = json.getAsJsonObject(id).get("usd").getAsDouble();
                    prices.put(id, price);
                }

            }
            catch (Exception e) {
                System.out.println("APi error"+e.getMessage());
            }
            return prices;

        }


        public static Map<String, Double> get24hChanges(List<String> coinIds){
            Map<String, Double> changes = new HashMap<>();

            try {
                //join the ids into bitcoin ethereum
                String ids = String.join(",", coinIds);


                //build url
                String url = BASE_URL + "?ids=" + ids + "&vs_currencies=usd&include_24h_change=true";



                //creating client and request
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .build();




                //sending request and get the response body as a String
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());



                //parse Json and fill the map
                JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

                for (String id : coinIds) {
                    double price = json.getAsJsonObject(id).get("usd_24h_change").getAsDouble();
                    changes.put(id, price);
                }

            }
            catch (Exception e) {
                System.out.println("API error: " + e.getMessage());
            }

            return changes;
        }


    public static String getCoinDescription(String coinId){
            try {
            HttpClient client = HttpClient.newHttpClient();
            String url = "https://api.coingecko.com/api/v3/coins/" + coinId + "?localization=false&tickers=false&market_data=false&community_data=false&developer_data=false";

                //creating client and request

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .build();


                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                JsonObject json =  JsonParser.parseString(response.body()).getAsJsonObject();

                String desciption = json.getAsJsonObject("description").get("en").getAsString();


                return desciption;


            } catch (Exception e) {
                return "No description available.";
            }


    }
















}
