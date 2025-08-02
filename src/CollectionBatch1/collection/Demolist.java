package CollectionBatch1.collection;

import java.util.ArrayList;

public class Demolist {

	public static void main(String[] args) {
		ArrayList<Integer> num=new ArrayList<Integer>();
		num.add(100);
		num.add(23);
		num.add(35);
		num.add(51);
		num.add(1, 100);
		System.out.println(num);
		System.out.println(num.get(2));
	}

}
