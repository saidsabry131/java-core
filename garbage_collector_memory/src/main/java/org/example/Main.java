package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        int []nums={2,2,1,1,1,2,2};
        int target=0;
        List<List<Integer>> res= fourSum(nums, target);
        System.out.println(majorityElement(nums));
//        int x=100;
//        m1();
//
//        System.out.println("Hello, World!");

        Cat cat = new Cat();
        cat.age=10;
        cat.name="Tom";
        Cat cat2 = cat;
        cat2.age=5;
        cat2.name="Jerry";

        cat2=null;

        cat=new Cat();

        System.gc();// Garbage collector


        System.out.println(cat2); // true
    }
    static void m1(){
        int y=200;
        m2();
    }
    static void m2(){
        m3();
    }
    static void m3(){
        new RuntimeException().printStackTrace();
    }

    public static int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA=0 ,sumB=0;
        sumA=Arrays.stream(aliceSizes).sum();
        sumB=Arrays.stream(bobSizes).sum();
        System.out.println(sumA);
        System.out.println(sumB);
        int diff = (sumB-sumA)/2; // 1
        System.out.println(diff);

        Set<Integer> bob=new HashSet<>();

        for (int i:bobSizes)
        {
            bob.add(i);
        }

        // 1,2,5  --> -1+1
        // 2,4
        for (int i:aliceSizes)
        {
            int x=i+diff;
            if(bob.contains(x))
            {
                return new int[]{i,x};
            }
        }

        return null;
    }

    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res= new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i <nums.length-3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i+1; j <nums.length-2 ; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                for (int k = j+1; k < nums.length-1; k++) {
                    if (k > j + 1 && nums[k] == nums[k - 1]) continue;
                    for (int l = k+1; l < nums.length; l++) {
                        if (l > k + 1 && nums[l] == nums[l - 1]) continue;
                        long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
                        if (sum == target) {
                            res.add(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
                        }
                    }
                }

            }

        }

        return res;
    }

    public static int majorityElement(int[] nums) {

       Map<Integer,Integer> mp=new HashMap<>();
       for (int i:nums)
       {
           mp.put(i,mp.getOrDefault(i,0) + 1);
       }

       for (Map.Entry<Integer,Integer> entry: mp.entrySet())
       {
           if(entry.getKey()> nums.length/2)
           {
               return entry.getKey();
           }
       }
         return 0;
    }
}