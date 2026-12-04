// Запуск Ольгиного задания по графу: подготовка примера, BFS и вывод результата.
public class HW31 {

    // Точка входа консольной программы. static позволяет Java вызвать main без создания объекта этого класса.
    public static void main(String[] args) {
        // Получаем граф своего варианта, описанный в методе example класса Graph.
        Graph graph = Graph.example();
        // Запускаем назначенный алгоритм из вершины A и сохраняем результат.
        Result result = graph.solve("A");
        // Выводим номер своего варианта и название назначенного алгоритма.
        System.out.println("Вариант 11 A11. Поиск в ширину");
        // Соединяем имена из порядка обработки пробелами и выводим полученную строку.
        System.out.println("Порядок: " + String.join(" ", result.order));
        // По очереди берём каждую вершину графа из общего списка.
        for (Vertex vertex : graph.vertices) {
            // Из массива результата получаем расстояние именно до текущей вершины.
            long distance = result.distance[vertex.index];
            // Выводим имя вершины и расстояние; для Long.MAX_VALUE показываем условное обозначение INF.
            System.out.println(vertex.name + ": " + (distance == Long.MAX_VALUE ? "INF" : distance));
        // Конец этого цикла.
        }
        // Получаем список вершин пути A–F; var просит Java определить тип переменной автоматически.
        var path = result.path(graph, "F");
        // Если пути нет, сообщаем об этом; иначе соединяем имена вершин стрелками.
        System.out.println(path.isEmpty() ? "Путь A-F отсутствует" : "Путь: " + String.join(" -> ", path));
        // Выводим длину найденного пути только тогда, когда конечная вершина достижима.
        if (!path.isEmpty()) System.out.println("Количество рёбер: " + result.distance[graph.get("F").index]);
    // Конец метода main.
    }
// Конец описания класса HW31.
}
