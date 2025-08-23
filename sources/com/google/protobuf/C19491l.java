package com.google.protobuf;

import com.google.protobuf.C19531z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: DoubleArrayList.java */
/* renamed from: com.google.protobuf.l */
/* loaded from: classes11.dex */
public final class C19491l extends AbstractC19464c<Double> implements C19531z.b, RandomAccess, InterfaceC19466c1 {

    /* renamed from: g */
    public static final C19491l f64499g = new C19491l(new double[0], 0, false);

    /* renamed from: e */
    public double[] f64500e;

    /* renamed from: f */
    public int f64501f;

    public C19491l() {
        this(new double[10], 0, true);
    }

    /* renamed from: m */
    public static C19491l m54557m() {
        return f64499g;
    }

    /* renamed from: n */
    private void m54558n(int i14) {
        if (i14 < 0 || i14 >= this.f64501f) {
            throw new IndexOutOfBoundsException(m54559q(i14));
        }
    }

    /* renamed from: q */
    private String m54559q(int i14) {
        return "Index:" + i14 + ", Size:" + this.f64501f;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        m54174b();
        C19531z.m55059a(collection);
        if (!(collection instanceof C19491l)) {
            return super.addAll(collection);
        }
        C19491l c19491l = (C19491l) collection;
        int i14 = c19491l.f64501f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f64501f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        double[] dArr = this.f64500e;
        if (i16 > dArr.length) {
            this.f64500e = Arrays.copyOf(dArr, i16);
        }
        System.arraycopy(c19491l.f64500e, 0, this.f64500e, this.f64501f, c19491l.f64501f);
        this.f64501f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19491l)) {
            return super.equals(obj);
        }
        C19491l c19491l = (C19491l) obj;
        if (this.f64501f != c19491l.f64501f) {
            return false;
        }
        double[] dArr = c19491l.f64500e;
        for (int i14 = 0; i14 < this.f64501f; i14++) {
            if (Double.doubleToLongBits(this.f64500e[i14]) != Double.doubleToLongBits(dArr[i14])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM55064f = 1;
        for (int i14 = 0; i14 < this.f64501f; i14++) {
            iM55064f = (iM55064f * 31) + C19531z.m55064f(Double.doubleToLongBits(this.f64500e[i14]));
        }
        return iM55064f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Double d14) {
        m54563l(i14, d14.doubleValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.f64500e[i14] == dDoubleValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d14) {
        m54562k(d14.doubleValue());
        return true;
    }

    /* renamed from: k */
    public void m54562k(double d14) {
        m54174b();
        int i14 = this.f64501f;
        double[] dArr = this.f64500e;
        if (i14 == dArr.length) {
            double[] dArr2 = new double[((i14 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i14);
            this.f64500e = dArr2;
        }
        double[] dArr3 = this.f64500e;
        int i15 = this.f64501f;
        this.f64501f = i15 + 1;
        dArr3[i15] = d14;
    }

    /* renamed from: l */
    public final void m54563l(int i14, double d14) {
        int i15;
        m54174b();
        if (i14 < 0 || i14 > (i15 = this.f64501f)) {
            throw new IndexOutOfBoundsException(m54559q(i14));
        }
        double[] dArr = this.f64500e;
        if (i15 < dArr.length) {
            System.arraycopy(dArr, i14, dArr, i14 + 1, i15 - i14);
        } else {
            double[] dArr2 = new double[((i15 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i14);
            System.arraycopy(this.f64500e, i14, dArr2, i14 + 1, this.f64501f - i14);
            this.f64500e = dArr2;
        }
        this.f64500e[i14] = d14;
        this.f64501f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Double get(int i14) {
        return Double.valueOf(m54565p(i14));
    }

    /* renamed from: p */
    public double m54565p(int i14) {
        m54558n(i14);
        return this.f64500e[i14];
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m54174b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f64500e;
        System.arraycopy(dArr, i15, dArr, i14, this.f64501f - i15);
        this.f64501f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Double remove(int i14) {
        m54174b();
        m54558n(i14);
        double[] dArr = this.f64500e;
        double d14 = dArr[i14];
        if (i14 < this.f64501f - 1) {
            System.arraycopy(dArr, i14 + 1, dArr, i14, (r3 - i14) - 1);
        }
        this.f64501f--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64501f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double set(int i14, Double d14) {
        return Double.valueOf(m54568u(i14, d14.doubleValue()));
    }

    /* renamed from: u */
    public double m54568u(int i14, double d14) {
        m54174b();
        m54558n(i14);
        double[] dArr = this.f64500e;
        double d15 = dArr[i14];
        dArr[i14] = d14;
        return d15;
    }

    public C19491l(double[] dArr, int i14, boolean z14) {
        super(z14);
        this.f64500e = dArr;
        this.f64501f = i14;
    }

    @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
    /* renamed from: a */
    public C19531z.i<Double> mo54234a(int i14) {
        if (i14 >= this.f64501f) {
            return new C19491l(Arrays.copyOf(this.f64500e, i14), this.f64501f, true);
        }
        throw new IllegalArgumentException();
    }
}
