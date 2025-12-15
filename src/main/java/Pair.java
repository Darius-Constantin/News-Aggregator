public class Pair<T1, T2> {
	private T1 a;
	private T2 b;

	Pair(T1 a, T2 b) {
		this.a = a;
		this.b = b;
	}

	public T1 getA() {
		return a;
	}

	public T2 getB() {
		return b;
	}

	public void setA(T1 a) {
		this.a = a;
	}

	public void setB(T2 b) {
		this.b = b;
	}

	@Override
	public String toString() {
		return "(" + a + ", " + b + ")";
	}
}
