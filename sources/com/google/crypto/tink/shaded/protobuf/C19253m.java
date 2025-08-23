package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: DoubleArrayList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.m */
/* loaded from: classes10.dex */
public final class C19253m extends AbstractC19223c<Double> implements C19218a0.b, RandomAccess, InterfaceC19287z0 {

    /* renamed from: g */
    public static final C19253m f63571g;

    /* renamed from: e */
    public double[] f63572e;

    /* renamed from: f */
    public int f63573f;

    static {
        C19253m c19253m = new C19253m(new double[0], 0);
        f63571g = c19253m;
        c19253m.mo52423f();
    }

    public C19253m() {
        this(new double[10], 0);
    }

    /* renamed from: m */
    private void m52883m(int i14) {
        if (i14 < 0 || i14 >= this.f63573f) {
            throw new IndexOutOfBoundsException(m52884p(i14));
        }
    }

    /* renamed from: p */
    private String m52884p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f63573f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        m52436b();
        C19218a0.m52412a(collection);
        if (!(collection instanceof C19253m)) {
            return super.addAll(collection);
        }
        C19253m c19253m = (C19253m) collection;
        int i14 = c19253m.f63573f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f63573f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        double[] dArr = this.f63572e;
        if (i16 > dArr.length) {
            this.f63572e = Arrays.copyOf(dArr, i16);
        }
        System.arraycopy(c19253m.f63572e, 0, this.f63572e, this.f63573f, c19253m.f63573f);
        this.f63573f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19253m)) {
            return super.equals(obj);
        }
        C19253m c19253m = (C19253m) obj;
        if (this.f63573f != c19253m.f63573f) {
            return false;
        }
        double[] dArr = c19253m.f63572e;
        for (int i14 = 0; i14 < this.f63573f; i14++) {
            if (Double.doubleToLongBits(this.f63572e[i14]) != Double.doubleToLongBits(dArr[i14])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM52417f = 1;
        for (int i14 = 0; i14 < this.f63573f; i14++) {
            iM52417f = (iM52417f * 31) + C19218a0.m52417f(Double.doubleToLongBits(this.f63572e[i14]));
        }
        return iM52417f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Double d14) {
        m52888l(i14, d14.doubleValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d14) {
        m52887k(d14.doubleValue());
        return true;
    }

    /* renamed from: k */
    public void m52887k(double d14) {
        m52436b();
        int i14 = this.f63573f;
        double[] dArr = this.f63572e;
        if (i14 == dArr.length) {
            double[] dArr2 = new double[((i14 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i14);
            this.f63572e = dArr2;
        }
        double[] dArr3 = this.f63572e;
        int i15 = this.f63573f;
        this.f63573f = i15 + 1;
        dArr3[i15] = d14;
    }

    /* renamed from: l */
    public final void m52888l(int i14, double d14) {
        int i15;
        m52436b();
        if (i14 < 0 || i14 > (i15 = this.f63573f)) {
            throw new IndexOutOfBoundsException(m52884p(i14));
        }
        double[] dArr = this.f63572e;
        if (i15 < dArr.length) {
            System.arraycopy(dArr, i14, dArr, i14 + 1, i15 - i14);
        } else {
            double[] dArr2 = new double[((i15 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i14);
            System.arraycopy(this.f63572e, i14, dArr2, i14 + 1, this.f63573f - i14);
            this.f63572e = dArr2;
        }
        this.f63572e[i14] = d14;
        this.f63573f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Double get(int i14) {
        return Double.valueOf(m52890o(i14));
    }

    /* renamed from: o */
    public double m52890o(int i14) {
        m52883m(i14);
        return this.f63572e[i14];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C19218a0.b mo52422a(int i14) {
        if (i14 >= this.f63573f) {
            return new C19253m(Arrays.copyOf(this.f63572e, i14), this.f63573f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m52436b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f63572e;
        System.arraycopy(dArr, i15, dArr, i14, this.f63573f - i15);
        this.f63573f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Double remove(int i14) {
        m52436b();
        m52883m(i14);
        double[] dArr = this.f63572e;
        double d14 = dArr[i14];
        if (i14 < this.f63573f - 1) {
            System.arraycopy(dArr, i14 + 1, dArr, i14, (r3 - i14) - 1);
        }
        this.f63573f--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63573f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double set(int i14, Double d14) {
        return Double.valueOf(m52894u(i14, d14.doubleValue()));
    }

    /* renamed from: u */
    public double m52894u(int i14, double d14) {
        m52436b();
        m52883m(i14);
        double[] dArr = this.f63572e;
        double d15 = dArr[i14];
        dArr[i14] = d14;
        return d15;
    }

    public C19253m(double[] dArr, int i14) {
        this.f63572e = dArr;
        this.f63573f = i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m52436b();
        for (int i14 = 0; i14 < this.f63573f; i14++) {
            if (obj.equals(Double.valueOf(this.f63572e[i14]))) {
                double[] dArr = this.f63572e;
                System.arraycopy(dArr, i14 + 1, dArr, i14, (this.f63573f - i14) - 1);
                this.f63573f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
