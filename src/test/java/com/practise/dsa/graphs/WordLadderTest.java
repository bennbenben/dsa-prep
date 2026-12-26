package com.practise.dsa.graphs;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WordLadderTest {

  private final WordLadder wordLadder = new WordLadder();
  
  @Test
  void testWordLadder1() {
    String beginWord = "cat";
    String endWord = "sag";
    List<String> wordList = List.of("bat","bag","sag","dag","dot");
    
    int expected = 4;
    int actual = this.wordLadder.ladderLength(beginWord, endWord, wordList);
    Assertions.assertEquals(expected, actual);
  }
  
  @Test
  void testWordLadder2() {
    String beginWord = "cat";
    String endWord = "sag";
    List<String> wordList = List.of("bat","bag","sat","dag","dot");
    
    int expected = 0;
    int actual = this.wordLadder.ladderLength(beginWord, endWord, wordList);
    Assertions.assertEquals(expected, actual);
  }

}
