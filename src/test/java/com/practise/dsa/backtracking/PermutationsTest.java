package com.practise.dsa.backtracking;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PermutationsTest {

  private final Permutations permutations = new Permutations();
  
  @Test
  void testPermutations1() {
    int[] nums = new int[] {1,2,3};
    List<List<Integer>> expected = List.of(
        List.of(1,2,3),
        List.of(1,3,2),
        List.of(2,1,3),
        List.of(2,3,1),
        List.of(3,1,2),
        List.of(3,2,1)
        );
    List<List<Integer>> permutationsDfsRecursive = this.permutations.permutationsDfsRecursive(nums);
    
    Assertions.assertEquals(expected, permutationsDfsRecursive, "Error in testPermutations1.permutationsDfsRecursive");
  }
  
  @Test
  void testPermutations2() {
    int[] nums = new int[] {7};
    List<List<Integer>> expected = List.of(
        List.of(7)
        );
    List<List<Integer>> permutationsDfsRecursive = this.permutations.permutationsDfsRecursive(nums);
    
    Assertions.assertEquals(expected, permutationsDfsRecursive, "Error in testPermutations2.permutationsDfsRecursive");
  }
}
