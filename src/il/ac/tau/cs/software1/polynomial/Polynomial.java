package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;

	public Polynomial() {
		this.coefficients = new double[1];

	}

	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();

	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = coefficients.length - 1; i >= 0; i--) {
			if (coefficients[i] != 0) {
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < 0 || n >= coefficients.length) {
			return 0.0;
		}
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */

	public void setCoefficient(int n, double c) {
		if (n >= coefficients.length) {
			double[] bigger = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				bigger[i] = coefficients[i];
			}
			coefficients = bigger;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */

	public Polynomial adds(Polynomial polynomial) {
		int max = Math.max(this.coefficients.length, polynomial.coefficients.length);
		double[] sum = new double[max];
		for (int i = 0; i < max; i++) {
			sum[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] product = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			product[i] = coefficients[i] * a;
		}
		return new Polynomial(product);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = coefficients[0];
		double mult = x;
		for (int i = 1; i < coefficients.length; i++) {
			sum += coefficients[i] * mult;
			mult = mult * x;

		}

		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (coefficients.length == 1) {
			return new Polynomial();
		}
		double[] firstderivation = new double[this.coefficients.length - 1];
		for (int i = 0; i < firstderivation.length; i++)
			firstderivation[i] = (i + 1) * this.coefficients[i + 1];
		return new Polynomial(firstderivation);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		return first.computePolynomial(x) == 0 && second.computePolynomial(x) != 0;
	}
}
