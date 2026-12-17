package Mastery;

public class Searches {

	public static int binarySearch(int[] items, int start, int end, int goal) {
		if (start > end) {
			return(-1);
		} else {
			int mid = (start + end) / 2;
			if (goal == items[mid]) {
				return(mid);
			} else if (goal < items[mid]) {
				return(binarySearch(items, start, mid-1, goal));
			} else {
				return(binarySearch(items, mid+1, end, goal));
			}
		}
	}

	public static int ternarySearch(int[] items, int start, int end, int goal) {
		int point1, point2;
		if (start > end) {
			return(-1);
		} else {
			point1 = (start + end) / 3;
			point2 = 2 * (start + end) / 3;
			if (point2 > end) {
				point2 = end;
			}
			if (goal == items[point1]) {
				return(point1);
			} else if (goal < items[point1]) {
				return(ternarySearch(items, start, point1-1, goal));
			} else if (goal == items[point2]) {
				return(point2);
			} else if (goal < items[point2]) {
				return(ternarySearch(items, point1+1, point2-1, goal));
			} else {
				return(ternarySearch(items, point2+1, end, goal));
			}
		}
	}

	public static void main(String[] args) {
		int[] numbers = {2, 4, 12, 15, 19, 23, 31, 35, 39, 44, 48, 52};
		int goal = 31;
		int ternIndex = ternarySearch(numbers, 0, numbers.length - 1, goal);
		int binIndex = binarySearch(numbers, 0, numbers.length - 1, goal);
		System.out.println("Ternarysearch: " + goal + " index " + ternIndex);
		System.out.println("binary search: " + goal + " index " + binIndex);
	}
}
