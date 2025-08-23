package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: LongArrayList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.h0 */
/* loaded from: classes10.dex */
public final class C19239h0 extends AbstractC19223c<Long> implements C19218a0.h, RandomAccess, InterfaceC19287z0 {

    /* renamed from: g */
    public static final C19239h0 f63500g;

    /* renamed from: e */
    public long[] f63501e;

    /* renamed from: f */
    public int f63502f;

    static {
        C19239h0 c19239h0 = new C19239h0(new long[0], 0);
        f63500g = c19239h0;
        c19239h0.mo52423f();
    }

    public C19239h0() {
        this(new long[10], 0);
    }

    /* renamed from: m */
    private void m52603m(int i14) {
        if (i14 < 0 || i14 >= this.f63502f) {
            throw new IndexOutOfBoundsException(m52604p(i14));
        }
    }

    /* renamed from: p */
    private String m52604p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f63502f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        m52436b();
        C19218a0.m52412a(collection);
        if (!(collection instanceof C19239h0)) {
            return super.addAll(collection);
        }
        C19239h0 c19239h0 = (C19239h0) collection;
        int i14 = c19239h0.f63502f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f63502f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        long[] jArr = this.f63501e;
        if (i16 > jArr.length) {
            this.f63501e = Arrays.copyOf(jArr, i16);
        }
        System.arraycopy(c19239h0.f63501e, 0, this.f63501e, this.f63502f, c19239h0.f63502f);
        this.f63502f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19239h0)) {
            return super.equals(obj);
        }
        C19239h0 c19239h0 = (C19239h0) obj;
        if (this.f63502f != c19239h0.f63502f) {
            return false;
        }
        long[] jArr = c19239h0.f63501e;
        for (int i14 = 0; i14 < this.f63502f; i14++) {
            if (this.f63501e[i14] != jArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM52417f = 1;
        for (int i14 = 0; i14 < this.f63502f; i14++) {
            iM52417f = (iM52417f * 31) + C19218a0.m52417f(this.f63501e[i14]);
        }
        return iM52417f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Long l14) {
        m52607k(i14, l14.longValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l14) {
        m52608l(l14.longValue());
        return true;
    }

    /* renamed from: k */
    public final void m52607k(int i14, long j14) {
        int i15;
        m52436b();
        if (i14 < 0 || i14 > (i15 = this.f63502f)) {
            throw new IndexOutOfBoundsException(m52604p(i14));
        }
        long[] jArr = this.f63501e;
        if (i15 < jArr.length) {
            System.arraycopy(jArr, i14, jArr, i14 + 1, i15 - i14);
        } else {
            long[] jArr2 = new long[((i15 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            System.arraycopy(this.f63501e, i14, jArr2, i14 + 1, this.f63502f - i14);
            this.f63501e = jArr2;
        }
        this.f63501e[i14] = j14;
        this.f63502f++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: l */
    public void m52608l(long j14) {
        m52436b();
        int i14 = this.f63502f;
        long[] jArr = this.f63501e;
        if (i14 == jArr.length) {
            long[] jArr2 = new long[((i14 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            this.f63501e = jArr2;
        }
        long[] jArr3 = this.f63501e;
        int i15 = this.f63502f;
        this.f63502f = i15 + 1;
        jArr3[i15] = j14;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long get(int i14) {
        return Long.valueOf(m52610o(i14));
    }

    /* renamed from: o */
    public long m52610o(int i14) {
        m52603m(i14);
        return this.f63501e[i14];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C19218a0.h mo52422a(int i14) {
        if (i14 >= this.f63502f) {
            return new C19239h0(Arrays.copyOf(this.f63501e, i14), this.f63502f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m52436b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f63501e;
        System.arraycopy(jArr, i15, jArr, i14, this.f63502f - i15);
        this.f63502f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Long remove(int i14) {
        m52436b();
        m52603m(i14);
        long[] jArr = this.f63501e;
        long j14 = jArr[i14];
        if (i14 < this.f63502f - 1) {
            System.arraycopy(jArr, i14 + 1, jArr, i14, (r3 - i14) - 1);
        }
        this.f63502f--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63502f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long set(int i14, Long l14) {
        return Long.valueOf(m52614u(i14, l14.longValue()));
    }

    /* renamed from: u */
    public long m52614u(int i14, long j14) {
        m52436b();
        m52603m(i14);
        long[] jArr = this.f63501e;
        long j15 = jArr[i14];
        jArr[i14] = j14;
        return j15;
    }

    public C19239h0(long[] jArr, int i14) {
        this.f63501e = jArr;
        this.f63502f = i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m52436b();
        for (int i14 = 0; i14 < this.f63502f; i14++) {
            if (obj.equals(Long.valueOf(this.f63501e[i14]))) {
                long[] jArr = this.f63501e;
                System.arraycopy(jArr, i14 + 1, jArr, i14, (this.f63502f - i14) - 1);
                this.f63502f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
