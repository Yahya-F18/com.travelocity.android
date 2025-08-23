package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3933z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: DoubleArrayList.java */
/* renamed from: androidx.datastore.preferences.protobuf.l */
/* loaded from: classes.dex */
public final class C3898l extends AbstractC3871c<Double> implements C3933z.b, RandomAccess, InterfaceC3932y0 {

    /* renamed from: g */
    public static final C3898l f21611g;

    /* renamed from: e */
    public double[] f21612e;

    /* renamed from: f */
    public int f21613f;

    static {
        C3898l c3898l = new C3898l(new double[0], 0);
        f21611g = c3898l;
        c3898l.mo17101f();
    }

    public C3898l() {
        this(new double[10], 0);
    }

    /* renamed from: m */
    private void m17527m(int i14) {
        if (i14 < 0 || i14 >= this.f21613f) {
            throw new IndexOutOfBoundsException(m17528p(i14));
        }
    }

    /* renamed from: p */
    private String m17528p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f21613f;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        m17100b();
        C3933z.m17877a(collection);
        if (!(collection instanceof C3898l)) {
            return super.addAll(collection);
        }
        C3898l c3898l = (C3898l) collection;
        int i14 = c3898l.f21613f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f21613f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        double[] dArr = this.f21612e;
        if (i16 > dArr.length) {
            this.f21612e = Arrays.copyOf(dArr, i16);
        }
        System.arraycopy(c3898l.f21612e, 0, this.f21612e, this.f21613f, c3898l.f21613f);
        this.f21613f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3898l)) {
            return super.equals(obj);
        }
        C3898l c3898l = (C3898l) obj;
        if (this.f21613f != c3898l.f21613f) {
            return false;
        }
        double[] dArr = c3898l.f21612e;
        for (int i14 = 0; i14 < this.f21613f; i14++) {
            if (Double.doubleToLongBits(this.f21612e[i14]) != Double.doubleToLongBits(dArr[i14])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM17882f = 1;
        for (int i14 = 0; i14 < this.f21613f; i14++) {
            iM17882f = (iM17882f * 31) + C3933z.m17882f(Double.doubleToLongBits(this.f21612e[i14]));
        }
        return iM17882f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Double d14) {
        m17532l(i14, d14.doubleValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d14) {
        m17531k(d14.doubleValue());
        return true;
    }

    /* renamed from: k */
    public void m17531k(double d14) {
        m17100b();
        int i14 = this.f21613f;
        double[] dArr = this.f21612e;
        if (i14 == dArr.length) {
            double[] dArr2 = new double[((i14 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i14);
            this.f21612e = dArr2;
        }
        double[] dArr3 = this.f21612e;
        int i15 = this.f21613f;
        this.f21613f = i15 + 1;
        dArr3[i15] = d14;
    }

    /* renamed from: l */
    public final void m17532l(int i14, double d14) {
        int i15;
        m17100b();
        if (i14 < 0 || i14 > (i15 = this.f21613f)) {
            throw new IndexOutOfBoundsException(m17528p(i14));
        }
        double[] dArr = this.f21612e;
        if (i15 < dArr.length) {
            System.arraycopy(dArr, i14, dArr, i14 + 1, i15 - i14);
        } else {
            double[] dArr2 = new double[((i15 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i14);
            System.arraycopy(this.f21612e, i14, dArr2, i14 + 1, this.f21613f - i14);
            this.f21612e = dArr2;
        }
        this.f21612e[i14] = d14;
        this.f21613f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Double get(int i14) {
        return Double.valueOf(m17534o(i14));
    }

    /* renamed from: o */
    public double m17534o(int i14) {
        m17527m(i14);
        return this.f21612e[i14];
    }

    @Override // androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C3933z.b mo17098a(int i14) {
        if (i14 >= this.f21613f) {
            return new C3898l(Arrays.copyOf(this.f21612e, i14), this.f21613f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m17100b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f21612e;
        System.arraycopy(dArr, i15, dArr, i14, this.f21613f - i15);
        this.f21613f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Double remove(int i14) {
        m17100b();
        m17527m(i14);
        double[] dArr = this.f21612e;
        double d14 = dArr[i14];
        if (i14 < this.f21613f - 1) {
            System.arraycopy(dArr, i14 + 1, dArr, i14, (r3 - i14) - 1);
        }
        this.f21613f--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21613f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double set(int i14, Double d14) {
        return Double.valueOf(m17538u(i14, d14.doubleValue()));
    }

    /* renamed from: u */
    public double m17538u(int i14, double d14) {
        m17100b();
        m17527m(i14);
        double[] dArr = this.f21612e;
        double d15 = dArr[i14];
        dArr[i14] = d14;
        return d15;
    }

    public C3898l(double[] dArr, int i14) {
        this.f21612e = dArr;
        this.f21613f = i14;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m17100b();
        for (int i14 = 0; i14 < this.f21613f; i14++) {
            if (obj.equals(Double.valueOf(this.f21612e[i14]))) {
                double[] dArr = this.f21612e;
                System.arraycopy(dArr, i14 + 1, dArr, i14, (this.f21613f - i14) - 1);
                this.f21613f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
