package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
       test();
    }
    public static int findMin(int[] nums)
    {
        int l=0 ,r=nums.length-1;
        while(l<r)
        {
            int mid=l+(r-l)/2;
            if(mid<r&&nums[mid]>nums[mid+1])
            {
                return nums[mid+1];
            }else if(mid>l&&nums[mid]<nums[mid-1])
            {
                return nums[mid];
            }else if(nums[l]<nums[mid])
            {
                l=mid+1;

            }
            else {
                r=mid;
            }
        }
        return nums[0];
    }

    public static int findMax(int[]nums)
    {
        int l=0 ,r=nums.length-1;
        while(l<r)
        {
            int mid =l+(r-l)/2;
            if(mid<r&&nums[mid]>nums[mid+1])
            {
                return mid+1;
            } else if (mid>l && nums[mid]<nums[mid-1]) {
                return mid-1;

            }
            else if (nums[l] > nums[mid]) {
                l = mid + 1;
            } else {
                r = mid-1;
            }
        }
        return -1;
    }
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res= new ArrayList<>();
        Set<List<Integer> > set = new HashSet<>();
        if(nums.length<3)
        {
            return res;
        }
        for (int i = 0; i < nums.length; i++) {

            for (int j = i+1; j < nums.length; j++) {
                for (int k = j+1; k < nums.length; k++) {
                        if(nums[i]+nums[j]+nums[k]==0)
                        {
                            List<Integer> list = Arrays.asList(nums[i],nums[j],nums[k]);
                            Collections.sort(list);
                            set.add(list);
                        }
                }


            }

        }
        res.addAll(set);
        return res;
    }

    public static  void test()
    {
        int arr[]={5,3,3,5,2,4,1};
        int tg=6;
        for (int i = 0; i < arr.length; i++) {
            int sum=arr[i];
            for (int j = i+1; j < arr.length; j++) {
                sum+= arr[j];
                if(sum==tg)
                {
                    System.out.println("Found at "+i+" "+j);
                    return;
                }
            }
        }
    }

}