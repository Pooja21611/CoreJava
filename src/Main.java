//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static int binarySearch(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) {
                return mid;
            }

        if (arr[mid] < target)  {
            left = mid + 1;
        }
        else {
            right = mid - 1;
        }
        }
        return -1;
    }
    public static void main(String[] args) {

        int[] nums = {2,5,8,12,16,20,25,30};
        int target = 16;
        int index = binarySearch(nums, target);

        if (index == -1) {
            System.out.println("Element not found");
        }else  {
            System.out.println("Element found at index: " + index);
        }
        }
}