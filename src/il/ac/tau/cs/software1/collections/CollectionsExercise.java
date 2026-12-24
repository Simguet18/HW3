package il.ac.tau.cs.software1.collections;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14

		Map<Character, Map<String, Integer>> count = new HashMap<>();		//dictionary to count strings per char

		for(Map<Character, Set<String>> dict : mapsList){				//Run over maps
			for(Character c : dict.keySet()){							//Run over characters
				if(!count.containsKey(c)){
				count.put(c, new HashMap<>());
				}
				for(String str : dict.get(c)){							//Run over string set of c
					count.get(c).put(str, count.get(c).getOrDefault(str, 0) + 1) ;

				}

			}
		}
		Map<Character, Integer> output = new HashMap<>();
		for(Character c : count.keySet()){
			if (count.get(c).isEmpty()){
				output.put(c,0);
			}else{
			output.put(c, Collections.max(count.get(c).values()));
			}
		}
		return output;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15

		Comparator<Integer> weirdSort = new Comparator<Integer>() {
			@Override 
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a%p), Math.cos(b%p));
			}
		};

		List<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, weirdSort);

		return copy;
	}
}
