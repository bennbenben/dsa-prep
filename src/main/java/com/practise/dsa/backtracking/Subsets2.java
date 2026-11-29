package com.practise.dsa.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Subsets2 {
  
  List<List<Integer>> subsets = new ArrayList<List<Integer>>();
  
  // DFS - Recursive, for-loop method with sorting
  public List<List<Integer>> subsetsWithDupSorted(int[] nums) {
    this.subsets.clear();
    List<Integer> currentSubset = new ArrayList<Integer>();
    Arrays.sort(nums);
    this.dfsRecursiveSorted(0, nums, currentSubset);
    return this.subsets;
  }
  
  private void dfsRecursiveSorted(int index, int[] nums, List<Integer> subset) {
    this.subsets.add(new ArrayList<Integer>(subset));
    if (index >= nums.length) {
      return;
    }
    
    for (int i=index; i<nums.length; i++) {
      if (i>index && nums[i] == nums[i-1]) {
        continue;
      
      } else {
        subset.add(nums[i]);
        this.dfsRecursiveSorted(i+1, nums, subset);
        subset.remove(subset.size()-1);
      }
    }
  }
  
  // DFS - Recursive, for-loop method with hashmap 
  public List<List<Integer>> subsetsWithDupDfsRecursiveHashMap(int[] nums) {
    this.subsets.clear();
    List<Integer> currentSubset = new ArrayList<Integer>();
    Map<Integer, Integer> freqMap = new HashMap<Integer, Integer>();
    for (int num : nums) {
      int numFreq = freqMap.getOrDefault(num,0);
      freqMap.put(num,  numFreq+1);
    }
    List<Integer> uniqNums = new ArrayList<Integer>(freqMap.keySet());
    this.dfsRecursiveHashMap(0, uniqNums, currentSubset, freqMap);
    return this.subsets;
  }
  
  private void dfsRecursiveHashMap(int index, List<Integer> uniqNums, List<Integer> subset, Map<Integer, Integer> freqMap) {
    this.subsets.add(new ArrayList<Integer>(subset));
    
    if (index >= uniqNums.size()) {
      return;
    }
    
    for (int i=index; i<uniqNums.size(); i++) {
      int num = uniqNums.get(i);
      int numFreq = freqMap.get(num);
      if (numFreq>0) {
       subset.add(num);
       freqMap.put(num, numFreq-1);
       
       this.dfsRecursiveHashMap(i, uniqNums, subset, freqMap);
       
       subset.remove(subset.size()-1);
       freqMap.put(num, numFreq);
      }
    }
  }
}
