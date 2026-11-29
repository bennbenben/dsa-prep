package com.practise.dsa.backtracking;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LetterCombinationsPhoneNumberTest {

  private final LetterCombinationsPhoneNumber letterCombinationsPhoneNumber = new LetterCombinationsPhoneNumber();
  
  @Test
  void testLetterCombinationsPhoneNumber1() {
    String digits = "34";
    List<String> actual = this.letterCombinationsPhoneNumber.letterCombinations(digits);
    List<String> expected = List.of("dg","dh","di","eg","eh","ei","fg","fh","fi"); 
    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
  
  @Test
  void testLetterCombinationsPhoneNumber2() {
    String digits = "";
    List<String> actual = this.letterCombinationsPhoneNumber.letterCombinations(digits);
    List<String> expected = List.of(); 
    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
}
