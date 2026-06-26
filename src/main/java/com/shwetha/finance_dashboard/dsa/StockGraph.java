package com.shwetha.finance_dashboard.dsa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class StockGraph {

    private Map<String, List<String>> graph;

    public StockGraph() {
        graph = new HashMap<>();
    }

    public void addConnection(String stock1, String stock2) {

        graph.putIfAbsent(stock1, new ArrayList<>());
        graph.putIfAbsent(stock2, new ArrayList<>());

        graph.get(stock1).add(stock2);
        graph.get(stock2).add(stock1);
    }

    public void recommendStocksBFS(String stock) {

        if (!graph.containsKey(stock)) {
            System.out.println("Stock not found.");
            return;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(stock);
        queue.offer(stock);

        System.out.println("BFS Recommendations for " + stock + ":");

        while (!queue.isEmpty()) {

            String current = queue.poll();

            for (String neighbor : graph.get(current)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    queue.offer(neighbor);

                    System.out.println(neighbor);
                }
            }
        }
    }
}