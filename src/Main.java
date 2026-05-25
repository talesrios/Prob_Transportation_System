import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

// A classe da aresta que implementa Comparable para podermos ordenar pelo peso (distância)
class Edge implements Comparable<Edge> {
    int u, v;
    double weight;

    public Edge(int u, int v, double weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return Double.compare(this.weight, other.weight);
    }
}

// Estrutura Disjoint-Set (Union-Find) para o algoritmo de Kruskal
class UnionFind {
    int[] parent;

    public UnionFind(int size) {
        parent = new int[size];
        for (int i = 0; i < size; i++) {
            parent[i] = i; // Inicialmente, cada cidade é seu próprio componente
        }
    }

    // Encontra o representante do conjunto com compressão de caminho (Otimização)
    public int find(int i) {
        if (parent[i] == i) {
            return i;
        }
        return parent[i] = find(parent[i]);
    }

    // Une dois conjuntos distintos
    public void union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
        }
    }
}

// Classe principal obrigatória para o UVA (não mude o nome e não adicione 'package')
public class Main {
    public static void main(String[] args) throws IOException {
        // Usando BufferedReader e StringTokenizer para leitura ultra rápida (Evita Time Limit Exceeded)
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        
        if (line == null) return;
        
        int T = Integer.parseInt(line.trim());

        for (int t = 1; t <= T; t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            double r = Double.parseDouble(st.nextToken()); // Limiar que separa estrada de ferrovia

            int[][] cities = new int[n][2];

            // Lê as coordenadas de todas as cidades
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                cities[i][0] = Integer.parseInt(st.nextToken());
                cities[i][1] = Integer.parseInt(st.nextToken());
            }

            // 1. MODELAGEM: Construir o Grafo Implícito
            List<Edge> edges = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    // Calcula a distância euclidiana entre a cidade 'i' e a cidade 'j'
                    double dist = Math.hypot(cities[i][0] - cities[j][0], cities[i][1] - cities[j][1]);
                    edges.add(new Edge(i, j, dist));
                }
            }

            // 2. ESTRATÉGIA ALGORIÍTMICA: Ordena as arestas do menor para o maior peso (Kruskal)
            Collections.sort(edges);

            UnionFind uf = new UnionFind(n);
            int states = 1; // Começamos assumindo 1 único estado conectado
            double roads = 0.0;
            double railroads = 0.0;

            // 3. EXECUÇÃO DO KRUSKAL COM A VARIAÇÃO DO PROBLEMA
            for (Edge edge : edges) {
                // Se as cidades não estão conectadas (não forma ciclo)
                if (uf.find(edge.u) != uf.find(edge.v)) {
                    uf.union(edge.u, edge.v); // Adiciona a aresta na MST
                    
                    // Variação pedida no problema: Separação por limiar de distância 'r'
                    if (edge.weight <= r) {
                        roads += edge.weight;
                    } else {
                        railroads += edge.weight;
                        states++; // Se a distância é maior que 'r', quebra o estado em um novo
                    }
                }
            }

            // 4. SAÍDA: Imprime arredondando os valores conforme exigido pelo problema
            System.out.printf("Case #%d: %d %d %d\n", 
                t, 
                states, 
                Math.round(roads), 
                Math.round(railroads)
            );
        }
    }
}