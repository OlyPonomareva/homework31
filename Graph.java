import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayDeque;
import java.util.Queue;

public class Graph {
    final List<Vertex> vertices = new ArrayList<>();
    private final boolean directed;

    public Graph(boolean directed) { this.directed = directed; }

    public Vertex addVertex(String name) {
        for (Vertex vertex : vertices) {
            if (vertex.name.equals(name)) throw new IllegalArgumentException("Вершина уже есть");
        }
        Vertex vertex = new Vertex(name, vertices.size());
        vertices.add(vertex);
        return vertex;
    }

    public Vertex get(String name) {
        for (Vertex vertex : vertices) if (vertex.name.equals(name)) return vertex;
        throw new IllegalArgumentException("Нет вершины " + name);
    }

    public void addEdge(String first, String second, int weight) {
        Vertex a = get(first), b = get(second);
        a.edges.add(new Edge(b, weight));
        a.edges.sort(Comparator.comparing(edge -> edge.target.name));
        if (!directed) {
            b.edges.add(new Edge(a, weight));
            b.edges.sort(Comparator.comparing(edge -> edge.target.name));
        }
    }

    public Result solve(String start) {
        Result result = new Result(vertices.size(), get(start).index);
        Queue<Vertex> queue = new ArrayDeque<>();
        Vertex source = get(start);
        result.distance[source.index] = 0;
        queue.add(source);
        while (!queue.isEmpty()) {
            Vertex current = queue.remove();
            result.order.add(current.name);
            for (Edge edge : current.edges) {
                int next = edge.target.index;
                if (result.distance[next] != Long.MAX_VALUE) continue;
                result.distance[next] = result.distance[current.index] + 1;
                result.previous[next] = current.index;
                queue.add(edge.target);
            }
        }
        return result;
    }

    public static Graph example() {
        Graph graph = new Graph(true);
        for (String name : new String[]{"A", "B", "C", "D", "E", "F"}) graph.addVertex(name);
        graph.addEdge("A", "B", 7);
        graph.addEdge("A", "C", 9);
        graph.addEdge("C", "B", -3);
        graph.addEdge("B", "D", -1);
        graph.addEdge("B", "E", -2);
        graph.addEdge("C", "E", 2);
        graph.addEdge("D", "E", 1);
        graph.addEdge("D", "F", 3);
        graph.addEdge("E", "F", 3);
        return graph;
    }
}
