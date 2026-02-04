package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CourseSchedule {

    public boolean canFinish(int n, int[][] prerequisites) {
        // number of adjacencies of each prerequisite course
        List<Integer>[] adj = new List[n];
        // number of courses needed to take a course
        int[] indegree = new int[n];
        // ans vector to keep track of the topological order.
        List<Integer> ans = new ArrayList<>();

        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            if (adj[prerequisite] == null) {
                adj[prerequisite] = new ArrayList<>();
            }
            adj[prerequisite].add(course);
            indegree[course]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int current = queue.poll();
            ans.add(current);

            if (adj[current] != null) {
                for (int next : adj[current]) {
                    indegree[next]--;
                    if (indegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }
        }

        return ans.size() == n;
    
    }

    public boolean canFinishDfs(int numCourses, int[][] prerequisites) {
        // cria o grafo de dependências: curso -> lista de pré-requisitos
        Map<Integer, List<Integer>> pre = new HashMap<>();

        for (int i = 0; i < numCourses; i++) {
            pre.put(i, new ArrayList<>());
        }

        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            pre.get(course).add(prerequisite);
        }

        // conjunto de cursos sendo visitados no momento (para detectar ciclos)
        Set<Integer> visiting = new HashSet<>();

        // cache para cursos já verificados como "sem ciclos"
        Set<Integer> visited = new HashSet<>();

        // percorre todos os cursos
        for (int course = 0; course < numCourses; course++) {
            if (!dfs(course, pre, visiting, visited)) {
                return false; // ciclo encontrado
            }
        }

        return true; // nenhum ciclo encontrado
    }

    private boolean dfs(int course, Map<Integer, List<Integer>> pre,
                        Set<Integer> visiting, Set<Integer> visited) {

        // já verificamos esse curso antes e está tudo certo
        if (visited.contains(course)) {
            return true;
        }

        // se estamos tentando visitar de novo um curso que já está sendo visitado → ciclo!
        if (visiting.contains(course)) {
            return false;
        }

        // marca como em visita
        visiting.add(course);

        // verifica todos os pré-requisitos deste curso
        for (int p : pre.get(course)) {
            if (!dfs(p, pre, visiting, visited)) {
                return false; // ciclo detectado
            }
        }

        // remove de "visitando" e marca como "visitado"
        visiting.remove(course);
        visited.add(course);

        // limpa a lista (opcional, como no Python)
        pre.get(course).clear();

        return true;
    }
}
