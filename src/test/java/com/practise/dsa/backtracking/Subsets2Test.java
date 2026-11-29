package com.practise.dsa.backtracking;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Subsets2Test {

  private final Subsets2 subsets2 = new Subsets2();
  
  @Test
  void testSubsetsII1() {
    int[] nums = new int[] {1, 2, 1};
    List<List<Integer>> expected = List.of(
        List.of(),
        List.of(1),
        List.of(1,2),
        List.of(1,1),
        List.of(1,1,2),
        List.of(2)
        );
    
    List<List<Integer>> actualWithSorted = this.subsets2.subsetsWithDupSorted(nums);
    
    Assertions.assertEquals(expected.size(), actualWithSorted.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actualWithSorted));
    
    List<List<Integer>> actualWithHashMap = this.subsets2.subsetsWithDupDfsRecursiveHashMap(nums);
    
    Assertions.assertEquals(expected.size(), actualWithHashMap.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actualWithHashMap));
  }
  
  @Test
  void testSubsetsII2() {
    int[] nums = new int[] {7, 7};
    List<List<Integer>> expected = List.of(
        List.of(),
        List.of(7),
        List.of(7,7)
        );
    
    List<List<Integer>> actualWithSorted = this.subsets2.subsetsWithDupSorted(nums);
    
    Assertions.assertEquals(expected.size(), actualWithSorted.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actualWithSorted));
    
    List<List<Integer>> actualWithHashMap = this.subsets2.subsetsWithDupDfsRecursiveHashMap(nums);
    
    Assertions.assertEquals(expected.size(), actualWithHashMap.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actualWithHashMap));
  }
}
