package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class DesafioMap {

	public static void main(String[] args) {
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
		
		Function<Integer, String> converterBinario = num -> Integer.toBinaryString(num);
		UnaryOperator<String> binarioInverso = num -> new StringBuilder(num).reverse().toString();
		Function<String, Integer> binario = num -> Integer.parseInt(num, 2);
		
		nums.stream().map(converterBinario).map(binarioInverso).map(binario).forEach(System.out::println);
		
	}

}
