package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseScheduleTest {

  private final CourseSchedule courseSchedule = new CourseSchedule();

  @Test
  void testCanFinish1() {
    int numCourses = 2;
    int[][] prerequisites = new int[][] {
      {0, 1}
    };

    boolean actual = this.courseSchedule.canFinish(numCourses, prerequisites);
    Assertions.assertTrue(actual);
  }

  @Test
  void testCanFinish2() {
    int numCourses = 2;
    int[][] prerequisites = new int[][] {
      {0, 1},
      {1, 0}
    };

    boolean actual = this.courseSchedule.canFinish(numCourses, prerequisites);
    Assertions.assertFalse(actual);
  }

}
