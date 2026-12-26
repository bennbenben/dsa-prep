package com.practise.dsa.graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.practise.dsa.graphs.CloneGraph.Node;

public class CloneGraphTest {

  private final CloneGraph cloneGraph = new CloneGraph();

  @Test
  void testCloneGraph1() {
    int[][] adjList = new int[][] {
      { 2 },
      { 1, 3 },
      { 2 }
    };

    Node original = buildGraph(adjList);
    Node actual = this.cloneGraph.cloneGraph(original);

    assertDeepCopy(original, actual, adjList);
  }

  @Test
  void testCloneGraph2() {
    int[][] adjList = new int[][] {
      {}
    };

    Node original = buildGraph(adjList);
    Node actual = this.cloneGraph.cloneGraph(original);

    assertDeepCopy(original, actual, adjList);
  }

  @Test
  void testCloneGraph3() {
    int[][] adjList = new int[][] {};

    Node original = buildGraph(adjList);
    Node actual = this.cloneGraph.cloneGraph(original);

    assertDeepCopy(original, actual, adjList);
  }

  private Node buildGraph(int[][] adjList) {
    if (adjList == null || adjList.length == 0) {
      return null;
    }

    Node[] nodes = new Node[adjList.length];
    for (int i = 0; i < adjList.length; i++) {
      nodes[i] = new Node(i + 1);
    }

    for (int i = 0; i < adjList.length; i++) {
      for (int neighborVal : adjList[i]) {
        nodes[i].neighbors.add(nodes[neighborVal - 1]);
      }
    }

    return nodes[0];
  }

  private void assertDeepCopy(Node original, Node cloned, int[][] expectedAdjList) {
    if (expectedAdjList.length == 0) {
      Assertions.assertNull(cloned, "Expected null for empty graph");
      return;
    }

    Assertions.assertNotNull(cloned, "Expected non-null cloned node");
    Assertions.assertEquals(original.val, cloned.val, "Root node value mismatch");

    Set<Node> originalNodes = collectNodes(original);
    Set<Node> visitedClones = Collections.newSetFromMap(new IdentityHashMap<>());
    Map<Integer, List<Integer>> clonedAdjMap = new HashMap<>();
    Queue<Node> queue = new LinkedList<>();

    visitedClones.add(cloned);
    queue.offer(cloned);

    while (!queue.isEmpty()) {
      Node current = queue.poll();

      Assertions.assertFalse(
          originalNodes.contains(current),
          "Cloned node shares memory reference with original graph for val " + current.val);
      Assertions.assertFalse(
          clonedAdjMap.containsKey(current.val),
          "Duplicate cloned node found for val " + current.val);

      List<Integer> neighborVals = new ArrayList<>();
      for (Node neighbor : current.neighbors) {
        neighborVals.add(neighbor.val);
        if (visitedClones.add(neighbor)) {
          queue.offer(neighbor);
        }
      }
      clonedAdjMap.put(current.val, neighborVals);
    }

    Assertions.assertEquals(
        expectedAdjList.length,
        clonedAdjMap.size(),
        "Cloned graph node count mismatch");

    for (int i = 0; i < expectedAdjList.length; i++) {
      int nodeVal = i + 1;
      List<Integer> expectedNeighbors = new ArrayList<>();
      for (int neighborVal : expectedAdjList[i]) {
        expectedNeighbors.add(neighborVal);
      }

      List<Integer> actualNeighbors = clonedAdjMap.get(nodeVal);
      Assertions.assertNotNull(actualNeighbors, "Missing cloned node with val " + nodeVal);
      Assertions.assertEquals(
          new HashSet<>(expectedNeighbors),
          new HashSet<>(actualNeighbors),
          "Neighbor mismatch for node " + nodeVal);
      Assertions.assertEquals(
          expectedNeighbors.size(),
          actualNeighbors.size(),
          "Neighbor count mismatch for node " + nodeVal);
    }
  }

  private Set<Node> collectNodes(Node start) {
    Set<Node> visited = Collections.newSetFromMap(new IdentityHashMap<>());
    if (start == null) {
      return visited;
    }

    Queue<Node> queue = new LinkedList<>();
    visited.add(start);
    queue.offer(start);

    while (!queue.isEmpty()) {
      Node current = queue.poll();
      for (Node neighbor : current.neighbors) {
        if (visited.add(neighbor)) {
          queue.offer(neighbor);
        }
      }
    }

    return visited;
  }
}
