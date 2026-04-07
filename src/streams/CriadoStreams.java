package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class CriadoStreams {

	public static void main(String[] args) {
		Consumer<String> print = System.out::println;
		
		Stream<String> langs = Stream.of("Java", "JS", "Lua\n");
		langs.forEach(print);
		
		String[] maisLangs = {"Python", "C#", "Go\n"};
		
		Stream.of(maisLangs).forEach(print);
		Arrays.stream(maisLangs).forEach(print);
		Arrays.stream(maisLangs, 1, 2).forEach(print);
		
		List<String> outrasLangs = Arrays.asList("C", "PHP", "Kotlin");
		outrasLangs.parallelStream().forEach(print);
		
//		Stream.generate(() -> "a").forEach(print);
//		Stream.iterate(0, n -> n + 1).forEach(print);
	}

}
