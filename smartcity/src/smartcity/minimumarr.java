package smartcity;

import java.util.HashMap;

public class minimumarr {

	public static void main(String[] args) {
		int[] arr = new int[] {-2,1,-3,4,-1,2,1,-5,4};
		int k =0;
		int sum =0;
		int max=0;
		HashMap<Integer,Integer> map=new HashMap <>();
		map.put(0,-1);
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
			if(map.containsKey(sum-k)) {
				int len =i-map.get(sum-k);
				max=max<len?len:max;
			}
			
		}
		System.out.println(max);
	}

}
