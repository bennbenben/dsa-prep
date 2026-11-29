package com.practise.dsa.backtracking;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GenerateParenthesisTest {
  
  private final GenerateParenthesis generateParenthesis = new GenerateParenthesis();
  
  @Test
  void testGenerateParenthesis1() {
    int n = 1;
    List<String> expected = List.of("()");
    List<String> actual = this.generateParenthesis.generateParenthesis(n);
    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
  
  @Test
  void testGenerateParenthesis2() {
    int n = 3;
    List<String> expected = List.of("((()))", "(()())", "(())()", "()(())", "()()()");
    List<String> actual = this.generateParenthesis.generateParenthesis(n);

    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
}
