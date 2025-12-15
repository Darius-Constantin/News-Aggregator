import java.util.Comparator;

public class KeywordComparator implements Comparator<Pair<String, Integer>> {
	@Override
	public int compare(Pair<String, Integer> o1, Pair<String, Integer> o2) {
		int cmp = o2.getB().compareTo(o1.getB());
		if (cmp == 0) {
			return o1.getA().compareTo(o2.getA());
		}
		return cmp;
	}
}
