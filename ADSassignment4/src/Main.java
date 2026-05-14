import java.util.*;

class Edge {

    String destination;
    int weight;

    public Edge(String destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }
}

public class Main {

    private Map<String, List<String>> graph;
    private Map<String, List<Edge>> weightedGraph;

    public Main() {

        graph = new HashMap<>();

        graph.put("A", Arrays.asList("C", "B", "D"));
        graph.put("B", Arrays.asList("A", "C", "E", "G"));
        graph.put("C", Arrays.asList("A", "B", "D"));
        graph.put("D", Arrays.asList("C", "A"));
        graph.put("E", Arrays.asList("G", "F", "B"));
        graph.put("F", Arrays.asList("G", "E"));
        graph.put("G", Arrays.asList("F", "B"));

        weightedGraph = new HashMap<>();

        weightedGraph.put("Edinburgh", Arrays.asList(
                new Edge("Stirling", 50),
                new Edge("Glasgow", 70),
                new Edge("Perth", 100)
        ));

        weightedGraph.put("Stirling", Arrays.asList(
                new Edge("Perth", 40),
                new Edge("Glasgow", 50)
        ));

        weightedGraph.put("Glasgow", new ArrayList<>());

        weightedGraph.put("Perth", Arrays.asList(
                new Edge("Dundee", 60)
        ));

        weightedGraph.put("Dundee", new ArrayList<>());
    }

    public void dfs(String start) {

        Set<String> visited = new HashSet<>();

        System.out.println("DFS Traversal:");

        dfsRecursive(start, visited);

        System.out.println();
    }

    private void dfsRecursive(String node, Set<String> visited) {

        visited.add(node);

        System.out.print(node + " ");

        for (String neighbor : graph.get(node)) {

            if (!visited.contains(neighbor)) {

                dfsRecursive(neighbor, visited);
            }
        }
    }

    public void bfs(String start) {

        Set<String> visited = new HashSet<>();

        Queue<String> queue = new LinkedList<>();

        visited.add(start);

        queue.add(start);

        System.out.println("BFS Traversal:");

        while (!queue.isEmpty()) {

            String current = queue.poll();

            System.out.print(current + " ");

            for (String neighbor : graph.get(current)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);

                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    public void dijkstra(String start) {

        Map<String, Integer> distance = new HashMap<>();

        Map<String, String> previous = new HashMap<>();

        for (String city : weightedGraph.keySet()) {

            distance.put(city, Integer.MAX_VALUE);
        }

        distance.put(start, 0);

        PriorityQueue<String> queue =
                new PriorityQueue<>(Comparator.comparingInt(distance::get));

        queue.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            for (Edge edge : weightedGraph.get(current)) {

                int newDistance =
                        distance.get(current) + edge.weight;

                if (newDistance < distance.get(edge.destination)) {

                    distance.put(edge.destination, newDistance);

                    previous.put(edge.destination, current);

                    queue.add(edge.destination);
                }
            }
        }

        System.out.println("\nShortest distance to Dundee: "
                + distance.get("Dundee"));

        List<String> path = new ArrayList<>();

        String current = "Dundee";

        while (current != null) {

            path.add(current);

            current = previous.get(current);
        }

        Collections.reverse(path);

        System.out.println("Shortest path:");

        for (String city : path) {

            System.out.print(city + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Main graph = new Main();

        graph.dfs("A");

        graph.bfs("A");

        graph.dijkstra("Edinburgh");
    }
}
