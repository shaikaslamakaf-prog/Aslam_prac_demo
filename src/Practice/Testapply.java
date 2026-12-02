package Practice;

import java.util.PriorityQueue;

public class Testapply {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		char myCharacter ="piper".charAt(3);
//		System.out.println(myCharacter);
		
		PriorityQueue<Integer> queue = new PriorityQueue<>();
		queue.add(4);
		queue.add(2);
		queue.add(3);
		queue.add(1);
		while(queue.isEmpty()== false)
		{
			System.out.printf("%d", queue.remove());
		}
	}

}
