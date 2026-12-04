package greedyalgo;

import java.util.Arrays;

public class AssignCookies {

    static void main() {

        int[] childrens1 = {1,2,3};
        int[] cookies1 = {1,1};

        int[] childrens2 = {1,2};
        int[] cookies2 = {1,2,3};

        int ans1 =findContentChildren(childrens1,cookies1);
        int ans2 =findContentChildren(childrens2,cookies2);

        System.out.println(ans1);
        System.out.println(ans2);

    }


        public static int findContentChildren(int[] g, int[] s) {
            Arrays.sort(g);
            Arrays.sort(s);
            int i=0;
            int j=0;


            while(i<g.length && j<s.length){
                if(s[j]>=g[i]){
                    j++;
                    i++;

                }
                else{
                    j++;

                }
            }
            return i;
        }

}

