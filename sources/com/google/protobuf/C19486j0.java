package com.google.protobuf;

import com.google.protobuf.C19531z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: LongArrayList.java */
/* renamed from: com.google.protobuf.j0 */
/* loaded from: classes11.dex */
public final class C19486j0 extends AbstractC19464c<Long> implements C19531z.h, RandomAccess, InterfaceC19466c1 {

    /* renamed from: g */
    public static final C19486j0 f64490g = new C19486j0(new long[0], 0, false);

    /* renamed from: e */
    public long[] f64491e;

    /* renamed from: f */
    public int f64492f;

    public C19486j0() {
        this(new long[10], 0, true);
    }

    /* renamed from: m */
    public static C19486j0 m54480m() {
        return f64490g;
    }

    /* renamed from: n */
    private void m54481n(int i14) {
        if (i14 < 0 || i14 >= this.f64492f) {
            throw new IndexOutOfBoundsException(m54482q(i14));
        }
    }

    /* renamed from: q */
    private String m54482q(int i14) {
        return "Index:" + i14 + ", Size:" + this.f64492f;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        m54174b();
        C19531z.m55059a(collection);
        if (!(collection instanceof C19486j0)) {
            return super.addAll(collection);
        }
        C19486j0 c19486j0 = (C19486j0) collection;
        int i14 = c19486j0.f64492f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f64492f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        long[] jArr = this.f64491e;
        if (i16 > jArr.length) {
            this.f64491e = Arrays.copyOf(jArr, i16);
        }
        System.arraycopy(c19486j0.f64491e, 0, this.f64491e, this.f64492f, c19486j0.f64492f);
        this.f64492f = i16;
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
        if (!(obj instanceof C19486j0)) {
            return super.equals(obj);
        }
        C19486j0 c19486j0 = (C19486j0) obj;
        if (this.f64492f != c19486j0.f64492f) {
            return false;
        }
        long[] jArr = c19486j0.f64491e;
        for (int i14 = 0; i14 < this.f64492f; i14++) {
            if (this.f64491e[i14] != jArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM55064f = 1;
        for (int i14 = 0; i14 < this.f64492f; i14++) {
            iM55064f = (iM55064f * 31) + C19531z.m55064f(this.f64491e[i14]);
        }
        return iM55064f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Long l14) {
        m54485k(i14, l14.longValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.f64491e[i14] == jLongValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l14) {
        m54486l(l14.longValue());
        return true;
    }

    /* renamed from: k */
    public final void m54485k(int i14, long j14) {
        int i15;
        m54174b();
        if (i14 < 0 || i14 > (i15 = this.f64492f)) {
            throw new IndexOutOfBoundsException(m54482q(i14));
        }
        long[] jArr = this.f64491e;
        if (i15 < jArr.length) {
            System.arraycopy(jArr, i14, jArr, i14 + 1, i15 - i14);
        } else {
            long[] jArr2 = new long[((i15 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            System.arraycopy(this.f64491e, i14, jArr2, i14 + 1, this.f64492f - i14);
            this.f64491e = jArr2;
        }
        this.f64491e[i14] = j14;
        this.f64492f++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: l */
    public void m54486l(long j14) {
        m54174b();
        int i14 = this.f64492f;
        long[] jArr = this.f64491e;
        if (i14 == jArr.length) {
            long[] jArr2 = new long[((i14 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            this.f64491e = jArr2;
        }
        long[] jArr3 = this.f64491e;
        int i15 = this.f64492f;
        this.f64492f = i15 + 1;
        jArr3[i15] = j14;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long get(int i14) {
        return Long.valueOf(m54488p(i14));
    }

    /* renamed from: p */
    public long m54488p(int i14) {
        m54481n(i14);
        return this.f64491e[i14];
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m54174b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f64491e;
        System.arraycopy(jArr, i15, jArr, i14, this.f64492f - i15);
        this.f64492f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Long remove(int i14) {
        m54174b();
        m54481n(i14);
        long[] jArr = this.f64491e;
        long j14 = jArr[i14];
        if (i14 < this.f64492f - 1) {
            System.arraycopy(jArr, i14 + 1, jArr, i14, (r3 - i14) - 1);
        }
        this.f64492f--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64492f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long set(int i14, Long l14) {
        return Long.valueOf(m54491u(i14, l14.longValue()));
    }

    /* renamed from: u */
    public long m54491u(int i14, long j14) {
        m54174b();
        m54481n(i14);
        long[] jArr = this.f64491e;
        long j15 = jArr[i14];
        jArr[i14] = j14;
        return j15;
    }

    public C19486j0(long[] jArr, int i14, boolean z14) {
        super(z14);
        this.f64491e = jArr;
        this.f64492f = i14;
    }

    @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
    /* renamed from: a */
    public C19531z.i<Long> mo54234a(int i14) {
        if (i14 >= this.f64492f) {
            return new C19486j0(Arrays.copyOf(this.f64491e, i14), this.f64492f, true);
        }
        throw new IllegalArgumentException();
    }
}
