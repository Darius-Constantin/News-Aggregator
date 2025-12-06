import java.util.Comparator;

public class PublishedComparator implements Comparator<Pair<String, String>> {
	@Override
	public int compare(Pair<String, String> o1, Pair<String, String> o2) {
		int cmp = o2.getB().compareTo(o1.getB());
		if (cmp != 0)
			return cmp;
		return o1.getA().compareTo(o2.getA());
	}
}
