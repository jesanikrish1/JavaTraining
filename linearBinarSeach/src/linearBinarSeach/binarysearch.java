package linearBinarSeach;

public class binarysearch {
	public static void main(String[] args) {
	    int[] arr = {10,20,30,40,50	};
	    int key =20;
	    int l =0, r = arr.length-1;
	    while (1<=r) {
	    	int mid = 1+(r-1)/2;
	    	if(arr[mid] == key) {
	    		System.out.println("Index :" +mid);
	    		return;
	    	}
	    	else if (arr[mid]<key) {
	    		l=mid+1;
	    	}else {
	    		r = mid-1;
	    	}
	    }
	    
	}
		

}
