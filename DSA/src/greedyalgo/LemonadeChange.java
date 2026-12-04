package greedyalgo;

public class LemonadeChange {

    static void main() {
        int[] arr1 = {5,5,5,10,20};
        int[] arr2 = {5,5,10,10,20};

        boolean ans1 = lemonadeChange(arr1);
        boolean ans2 = lemonadeChange(arr2);

        System.out.println(ans1);
        System.out.println(ans2);
    }

    public static boolean lemonadeChange(int[] bills) {

        int n = bills.length;
        int five = 0 , ten = 0;

        for (int i = 0; i < n; i++) {
            if(bills[i]==5){
                five++;
            }
            else if(bills[i]==10){
                if(five == 0){
                    return false;
                }
                five--;
                ten++;
            }
            else{
                if(ten > 0){
                    ten--;
                    if(five==0){
                        return false;
                    }
                    five--;
                }
                else{
                    if(five<3){
                        return false;
                    }
                    five = five - 3;
                }
            }

        }
        return true;
    }
}
