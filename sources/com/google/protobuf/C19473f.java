package com.google.protobuf;

import com.google.protobuf.C19531z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: BooleanArrayList.java */
/* renamed from: com.google.protobuf.f */
/* loaded from: classes11.dex */
public final class C19473f extends AbstractC19464c<Boolean> implements C19531z.a, RandomAccess, InterfaceC19466c1 {

    /* renamed from: g */
    public static final C19473f f64392g = new C19473f(new boolean[0], 0, false);

    /* renamed from: e */
    public boolean[] f64393e;

    /* renamed from: f */
    public int f64394f;

    public C19473f() {
        this(new boolean[10], 0, true);
    }

    /* renamed from: m */
    public static C19473f m54233m() {
        return f64392g;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        m54174b();
        C19531z.m55059a(collection);
        if (!(collection instanceof C19473f)) {
            return super.addAll(collection);
        }
        C19473f c19473f = (C19473f) collection;
        int i14 = c19473f.f64394f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f64394f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        boolean[] zArr = this.f64393e;
        if (i16 > zArr.length) {
            this.f64393e = Arrays.copyOf(zArr, i16);
        }
        System.arraycopy(c19473f.f64393e, 0, this.f64393e, this.f64394f, c19473f.f64394f);
        this.f64394f = i16;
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
        if (!(obj instanceof C19473f)) {
            return super.equals(obj);
        }
        C19473f c19473f = (C19473f) obj;
        if (this.f64394f != c19473f.f64394f) {
            return false;
        }
        boolean[] zArr = c19473f.f64393e;
        for (int i14 = 0; i14 < this.f64394f; i14++) {
            if (this.f64393e[i14] != zArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM55061c = 1;
        for (int i14 = 0; i14 < this.f64394f; i14++) {
            iM55061c = (iM55061c * 31) + C19531z.m55061c(this.f64393e[i14]);
        }
        return iM55061c;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Boolean bool) {
        m54237k(i14, bool.booleanValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.f64393e[i14] == zBooleanValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        m54238l(bool.booleanValue());
        return true;
    }

    /* renamed from: k */
    public final void m54237k(int i14, boolean z14) {
        int i15;
        m54174b();
        if (i14 < 0 || i14 > (i15 = this.f64394f)) {
            throw new IndexOutOfBoundsException(m54242q(i14));
        }
        boolean[] zArr = this.f64393e;
        if (i15 < zArr.length) {
            System.arraycopy(zArr, i14, zArr, i14 + 1, i15 - i14);
        } else {
            boolean[] zArr2 = new boolean[((i15 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i14);
            System.arraycopy(this.f64393e, i14, zArr2, i14 + 1, this.f64394f - i14);
            this.f64393e = zArr2;
        }
        this.f64393e[i14] = z14;
        this.f64394f++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: l */
    public void m54238l(boolean z14) {
        m54174b();
        int i14 = this.f64394f;
        boolean[] zArr = this.f64393e;
        if (i14 == zArr.length) {
            boolean[] zArr2 = new boolean[((i14 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i14);
            this.f64393e = zArr2;
        }
        boolean[] zArr3 = this.f64393e;
        int i15 = this.f64394f;
        this.f64394f = i15 + 1;
        zArr3[i15] = z14;
    }

    /* renamed from: n */
    public final void m54239n(int i14) {
        if (i14 < 0 || i14 >= this.f64394f) {
            throw new IndexOutOfBoundsException(m54242q(i14));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i14) {
        return Boolean.valueOf(m54241p(i14));
    }

    /* renamed from: p */
    public boolean m54241p(int i14) {
        m54239n(i14);
        return this.f64393e[i14];
    }

    /* renamed from: q */
    public final String m54242q(int i14) {
        return "Index:" + i14 + ", Size:" + this.f64394f;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m54174b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f64393e;
        System.arraycopy(zArr, i15, zArr, i14, this.f64394f - i15);
        this.f64394f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i14) {
        m54174b();
        m54239n(i14);
        boolean[] zArr = this.f64393e;
        boolean z14 = zArr[i14];
        if (i14 < this.f64394f - 1) {
            System.arraycopy(zArr, i14 + 1, zArr, i14, (r2 - i14) - 1);
        }
        this.f64394f--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64394f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i14, Boolean bool) {
        return Boolean.valueOf(m54245u(i14, bool.booleanValue()));
    }

    /* renamed from: u */
    public boolean m54245u(int i14, boolean z14) {
        m54174b();
        m54239n(i14);
        boolean[] zArr = this.f64393e;
        boolean z15 = zArr[i14];
        zArr[i14] = z14;
        return z15;
    }

    public C19473f(boolean[] zArr, int i14, boolean z14) {
        super(z14);
        this.f64393e = zArr;
        this.f64394f = i14;
    }

    @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
    /* renamed from: a */
    public C19531z.i<Boolean> mo54234a(int i14) {
        if (i14 >= this.f64394f) {
            return new C19473f(Arrays.copyOf(this.f64393e, i14), this.f64394f, true);
        }
        throw new IllegalArgumentException();
    }
}
