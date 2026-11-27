class Solution {
    public boolean isAnagram(String s, String t) {

    int[] intArray1 = s.chars().toArray();
    int[] intArray2 = t.chars().toArray();


    List<Integer> s1 = new ArrayList<>();
    List<Integer> s2 = new ArrayList<>();

    for (int ele : intArray1){
        s1.add(ele);
    }

    for (int ele : intArray2){
        s2.add(ele);
    }

    s1.sort(Comparator.naturalOrder());
    s2.sort(Comparator.naturalOrder());

    return s1.equals(s2);



    }
}
