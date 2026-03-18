package org.example;

import java.util.*;

class Solution {
    public int search(int[] nums, int target) {
//        if(nums.length==1)
//        {
//            if(nums[0]==target)
//            {
//                return 0;
//            }
//            else{
//                return -1;
//            }
//        }
        int idx=findMax(nums);
        System.out.println("max index"+idx);
        if(idx==-1)
        {
            return search( 0,nums.length-1,nums,target);
        }

        if(nums[idx]==target)
        {
            return idx;
        }

        if(nums[0]>target)
        {
            return search( idx,nums.length-1,nums,target);
        }
        return search( 0,idx-1,nums,target);
    }
    public  int findMax(int[]nums)
    {
        int l=0 ,r=nums.length-1;
        while(l<r)
        {
            int mid =l+(r-l)/2;
            if(mid<r&&nums[mid]>nums[mid+1] && mid>l && nums[mid]>nums[mid-1])
            {
                return mid;
            }
            else if(mid<r&&nums[mid]<nums[mid+1])
            {
                return mid+1;
            } else if (mid>l && nums[mid]<nums[mid-1]) {
                return mid-1;

            }
            else if (nums[l] >= nums[mid]) {
                r = mid-1;

            } else {
                l = mid + 1;
            }
        }
        return r;
    }
    public int search(int l,int r,int[] arr , int t)
    {

        while(l<r)
        {
            int mid=l+(r-l)/2;
            if(arr[mid]==t)
            {
                return mid;
            }else if(arr[mid]>t)
            {
                r=mid-1;
            }
            else
            {
                l=mid +1;
            }
        }
        return -1;
    }
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp=new HashMap<>();
        List<List<String>> ans = new ArrayList<>();
        for (String s:strs)
        {
            char[] chars =  s.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            if(!mp.containsKey(sorted))
            {
                mp.put(sorted,new ArrayList<>());
            }
            mp.get(sorted).add(s);


        }

//        System.out.println("Map: " + mp);
//        mp.forEach((key, value) -> {
//            ans.add(mp.get(key));
//        });
//        System.out.println("Anagrams grouped: " + ans);
        return new ArrayList<>(mp.values());
    }

    public static List<List<String>> groupAnagrams2(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Set<Integer> visited = new TreeSet<>();

        for (int i = 0; i < strs.length; i++) {
            List<String> res= new ArrayList<>();
            if(visited.contains(i)) {
                continue;
            }
            res.add(strs[i]);

            for (int j = i+1; j < strs.length; j++) {
                if( isAnagram(strs[i], strs[j])) {
                    System.out.println("Anagram found: " + strs[i] + " and " + strs[j]);
                    res.add(strs[j]);
                    visited.add(j);


                }

            }

            ans.add(res);
        }
        return ans;
    }
    public static boolean isAnagram(String s1,String s2)
    {
        int [] arr = new int[26];
        if(s1.length()!=s2.length())
        {
            return false;
        }
        for (int i = 0; i < s1.length(); i++) {
            arr[s1.charAt(i)-'a']++;
            arr[s2.charAt(i)-'a']--;
        }

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0)
            {
                return false;
            }
        }
        return true;
    }
}

