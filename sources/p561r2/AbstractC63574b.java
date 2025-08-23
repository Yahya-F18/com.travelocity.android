package p561r2;

/* compiled from: CurveFit.java */
/* renamed from: r2.b */
/* loaded from: classes.dex */
public abstract class AbstractC63574b {

    /* compiled from: CurveFit.java */
    /* renamed from: r2.b$a */
    public static class a extends AbstractC63574b {

        /* renamed from: a */
        public double f253622a;

        /* renamed from: b */
        public double[] f253623b;

        public a(double d14, double[] dArr) {
            this.f253622a = d14;
            this.f253623b = dArr;
        }

        @Override // p561r2.AbstractC63574b
        /* renamed from: c */
        public double mo197949c(double d14, int i14) {
            return this.f253623b[i14];
        }

        @Override // p561r2.AbstractC63574b
        /* renamed from: d */
        public void mo197950d(double d14, double[] dArr) {
            double[] dArr2 = this.f253623b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p561r2.AbstractC63574b
        /* renamed from: e */
        public void mo197951e(double d14, float[] fArr) {
            int i14 = 0;
            while (true) {
                double[] dArr = this.f253623b;
                if (i14 >= dArr.length) {
                    return;
                }
                fArr[i14] = (float) dArr[i14];
                i14++;
            }
        }

        @Override // p561r2.AbstractC63574b
        /* renamed from: f */
        public void mo197952f(double d14, double[] dArr) {
            for (int i14 = 0; i14 < this.f253623b.length; i14++) {
                dArr[i14] = 0.0d;
            }
        }

        @Override // p561r2.AbstractC63574b
        /* renamed from: g */
        public double[] mo197953g() {
            return new double[]{this.f253622a};
        }
    }

    /* renamed from: a */
    public static AbstractC63574b m197965a(int i14, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i14 = 2;
        }
        return i14 != 0 ? i14 != 2 ? new C63578f(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new C63579g(dArr, dArr2);
    }

    /* renamed from: b */
    public static AbstractC63574b m197966b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C63573a(iArr, dArr, dArr2);
    }

    /* renamed from: c */
    public abstract double mo197949c(double d14, int i14);

    /* renamed from: d */
    public abstract void mo197950d(double d14, double[] dArr);

    /* renamed from: e */
    public abstract void mo197951e(double d14, float[] fArr);

    /* renamed from: f */
    public abstract void mo197952f(double d14, double[] dArr);

    /* renamed from: g */
    public abstract double[] mo197953g();
}
