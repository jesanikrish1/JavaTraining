package krish;

public class Array1 {

	public static void main(String[] args) {
		int[] arr = new int[] {3,5,9,1,2,7};// new int[] is optional....
		int max = arr[0],smax=arr[0];
		int min = Integer.MAX_VALUE, smin = Integer.MAX_VALUE,tmin = Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				smax =max;
				max=arr[i];
			}
			else if (arr[i]>smax) {
				smax = arr[i];
			}
		if(arr[i]<min) {
			tmin = smin;
			smin = min;
			min =arr[i];
		}
		else if (arr[i]<smin) {
			tmin = smin;
			smin = arr[i];
		}
		else if (arr[i]<tmin);{
			tmin = arr[i];
		}
			
		}
		System.out.println("max =" + max);
		System.out.println("second max" + smax);
		System.out.println("min ="+ min);
		System.out.println("third min =" + tmin);

	}

}
