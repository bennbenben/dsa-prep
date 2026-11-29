package com.practise.dsa.backtracking;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PalindromePartitioningTest {

  private final PalindromePartitioning palindromePartitioning = new PalindromePartitioning();
  
  @Test
  void testPalindromePartitioning1() {
    String s = "aab";
    List<List<String>> expected = List.of(
        List.of("a","a","b"),
        List.of("aa","b")
        );
    List<List<String>> actual = this.palindromePartitioning.partition(s);
    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
  
  @Test
  void testPalindromePartitioning2() {
    String s = "a";
    List<List<String>> expected = List.of(
        List.of("a")
        );
    List<List<String>> actual = this.palindromePartitioning.partition(s);
    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
}
