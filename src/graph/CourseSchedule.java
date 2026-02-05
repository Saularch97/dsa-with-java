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

        // adjacency:  course -> list of courses that depend on it
        List<List<Integer>> adj = new ArrayList<>();

        // indegree of each course (number of prerequisites)
        int[] indegree = new int[n];

        // just to store the order of courses (not required for the problem, but useful for understanding)
        List<Integer> ans = new ArrayList<>();

        // initialize adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // build the graph course -> list of courses that depend on it
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];

            adj.get(prerequisite).add(course);
            indegree[course]++;
        }
        
        // queue for courses with no prerequisites
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        // process courses in topological order
        // we can say that here we are "taking" the courses
        while (!queue.isEmpty()) {
            int current = queue.poll();
            // add to answer list (not necessary for the problem) the list is an possible solution order
            ans.add(current);
            
            // for each course that depends on the current course we decrease its indegree because we have "taken" the current course
            for (int next : adj.get(current)) {
                indegree[next]--;
                // if indegree becomes 0, it means we can take this course now
                if (indegree[next] == 0) {
                    // then we add it to the queue to start the process again
                    queue.offer(next);
                }
            }
        }
        
        // if we were able to take all courses, then it's possible to finish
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
