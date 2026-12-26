package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseSchedule2Test {

  private final CourseSchedule2 courseSchedule2 = new CourseSchedule2();

  @Test
  void testFindOrder1() {
    int numCourses = 3;
    int[][] prerequisites = new int[][] {
      {1, 0}
    };
    int[] expected = new int[] {0, 1, 2};

    int[] actual = this.courseSchedule2.findOrder(numCourses, prerequisites);
    Assertions.assertArrayEquals(expected, actual);
  }

  @Test
  void testFindOrder2() {
    int numCourses = 3;
    int[][] prerequisites = new int[][] {
      {0, 1},
      {1, 2},
      {2, 0}
    };
    int[] expected = new int[] {};

    int[] actual = this.courseSchedule2.findOrder(numCourses, prerequisites);
    Assertions.assertArrayEquals(expected, actual);
  }

}
