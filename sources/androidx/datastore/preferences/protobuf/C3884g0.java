package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3933z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: LongArrayList.java */
/* renamed from: androidx.datastore.preferences.protobuf.g0 */
/* loaded from: classes.dex */
public final class C3884g0 extends AbstractC3871c<Long> implements C3933z.h, RandomAccess, InterfaceC3932y0 {

    /* renamed from: g */
    public static final C3884g0 f21524g;

    /* renamed from: e */
    public long[] f21525e;

    /* renamed from: f */
    public int f21526f;

    static {
        C3884g0 c3884g0 = new C3884g0(new long[0], 0);
        f21524g = c3884g0;
        c3884g0.mo17101f();
    }

    public C3884g0() {
        this(new long[10], 0);
    }

    /* renamed from: m */
    private void m17221m(int i14) {
        if (i14 < 0 || i14 >= this.f21526f) {
            throw new IndexOutOfBoundsException(m17222p(i14));
        }
    }

    /* renamed from: p */
    private String m17222p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f21526f;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        m17100b();
        C3933z.m17877a(collection);
        if (!(collection instanceof C3884g0)) {
            return super.addAll(collection);
        }
        C3884g0 c3884g0 = (C3884g0) collection;
        int i14 = c3884g0.f21526f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f21526f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        long[] jArr = this.f21525e;
        if (i16 > jArr.length) {
            this.f21525e = Arrays.copyOf(jArr, i16);
        }
        System.arraycopy(c3884g0.f21525e, 0, this.f21525e, this.f21526f, c3884g0.f21526f);
        this.f21526f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3884g0)) {
            return super.equals(obj);
        }
        C3884g0 c3884g0 = (C3884g0) obj;
        if (this.f21526f != c3884g0.f21526f) {
            return false;
        }
        long[] jArr = c3884g0.f21525e;
        for (int i14 = 0; i14 < this.f21526f; i14++) {
            if (this.f21525e[i14] != jArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM17882f = 1;
        for (int i14 = 0; i14 < this.f21526f; i14++) {
            iM17882f = (iM17882f * 31) + C3933z.m17882f(this.f21525e[i14]);
        }
        return iM17882f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Long l14) {
        m17225k(i14, l14.longValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l14) {
        m17226l(l14.longValue());
        return true;
    }

    /* renamed from: k */
    public final void m17225k(int i14, long j14) {
        int i15;
        m17100b();
        if (i14 < 0 || i14 > (i15 = this.f21526f)) {
            throw new IndexOutOfBoundsException(m17222p(i14));
        }
        long[] jArr = this.f21525e;
        if (i15 < jArr.length) {
            System.arraycopy(jArr, i14, jArr, i14 + 1, i15 - i14);
        } else {
            long[] jArr2 = new long[((i15 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            System.arraycopy(this.f21525e, i14, jArr2, i14 + 1, this.f21526f - i14);
            this.f21525e = jArr2;
        }
        this.f21525e[i14] = j14;
        this.f21526f++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: l */
    public void m17226l(long j14) {
        m17100b();
        int i14 = this.f21526f;
        long[] jArr = this.f21525e;
        if (i14 == jArr.length) {
            long[] jArr2 = new long[((i14 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            this.f21525e = jArr2;
        }
        long[] jArr3 = this.f21525e;
        int i15 = this.f21526f;
        this.f21526f = i15 + 1;
        jArr3[i15] = j14;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long get(int i14) {
        return Long.valueOf(m17228o(i14));
    }

    /* renamed from: o */
    public long m17228o(int i14) {
        m17221m(i14);
        return this.f21525e[i14];
    }

    @Override // androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C3933z.h mo17098a(int i14) {
        if (i14 >= this.f21526f) {
            return new C3884g0(Arrays.copyOf(this.f21525e, i14), this.f21526f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m17100b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f21525e;
        System.arraycopy(jArr, i15, jArr, i14, this.f21526f - i15);
        this.f21526f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Long remove(int i14) {
        m17100b();
        m17221m(i14);
        long[] jArr = this.f21525e;
        long j14 = jArr[i14];
        if (i14 < this.f21526f - 1) {
            System.arraycopy(jArr, i14 + 1, jArr, i14, (r3 - i14) - 1);
        }
        this.f21526f--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21526f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long set(int i14, Long l14) {
        return Long.valueOf(m17232u(i14, l14.longValue()));
    }

    /* renamed from: u */
    public long m17232u(int i14, long j14) {
        m17100b();
        m17221m(i14);
        long[] jArr = this.f21525e;
        long j15 = jArr[i14];
        jArr[i14] = j14;
        return j15;
    }

    public C3884g0(long[] jArr, int i14) {
        this.f21525e = jArr;
        this.f21526f = i14;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m17100b();
        for (int i14 = 0; i14 < this.f21526f; i14++) {
            if (obj.equals(Long.valueOf(this.f21525e[i14]))) {
                long[] jArr = this.f21525e;
                System.arraycopy(jArr, i14 + 1, jArr, i14, (this.f21526f - i14) - 1);
                this.f21526f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
