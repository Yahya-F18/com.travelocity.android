package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: IntArrayList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.z */
/* loaded from: classes10.dex */
public final class C19286z extends AbstractC19223c<Integer> implements C19218a0.g, RandomAccess, InterfaceC19287z0 {

    /* renamed from: g */
    public static final C19286z f63784g;

    /* renamed from: e */
    public int[] f63785e;

    /* renamed from: f */
    public int f63786f;

    static {
        C19286z c19286z = new C19286z(new int[0], 0);
        f63784g = c19286z;
        c19286z.mo52423f();
    }

    public C19286z() {
        this(new int[10], 0);
    }

    /* renamed from: l */
    private void m53229l(int i14) {
        if (i14 < 0 || i14 >= this.f63786f) {
            throw new IndexOutOfBoundsException(m53230n(i14));
        }
    }

    /* renamed from: n */
    private String m53230n(int i14) {
        return "Index:" + i14 + ", Size:" + this.f63786f;
    }

    /* renamed from: C0 */
    public void m53231C0(int i14) {
        m52436b();
        int i15 = this.f63786f;
        int[] iArr = this.f63785e;
        if (i15 == iArr.length) {
            int[] iArr2 = new int[((i15 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i15);
            this.f63785e = iArr2;
        }
        int[] iArr3 = this.f63785e;
        int i16 = this.f63786f;
        this.f63786f = i16 + 1;
        iArr3[i16] = i14;
    }

    /* renamed from: O */
    public int m53232O(int i14, int i15) {
        m52436b();
        m53229l(i14);
        int[] iArr = this.f63785e;
        int i16 = iArr[i14];
        iArr[i14] = i15;
        return i16;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        m52436b();
        C19218a0.m52412a(collection);
        if (!(collection instanceof C19286z)) {
            return super.addAll(collection);
        }
        C19286z c19286z = (C19286z) collection;
        int i14 = c19286z.f63786f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f63786f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        int[] iArr = this.f63785e;
        if (i16 > iArr.length) {
            this.f63785e = Arrays.copyOf(iArr, i16);
        }
        System.arraycopy(c19286z.f63785e, 0, this.f63785e, this.f63786f, c19286z.f63786f);
        this.f63786f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19286z)) {
            return super.equals(obj);
        }
        C19286z c19286z = (C19286z) obj;
        if (this.f63786f != c19286z.f63786f) {
            return false;
        }
        int[] iArr = c19286z.f63785e;
        for (int i14 = 0; i14 < this.f63786f; i14++) {
            if (this.f63785e[i14] != iArr[i14]) {
                return false;
            }
        }
        return true;
    }

    public int getInt(int i14) {
        m53229l(i14);
        return this.f63785e[i14];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i14 = 1;
        for (int i15 = 0; i15 < this.f63786f; i15++) {
            i14 = (i14 * 31) + this.f63785e[i15];
        }
        return i14;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Integer num) {
        m53235k(i14, num.intValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        m53231C0(num.intValue());
        return true;
    }

    /* renamed from: k */
    public final void m53235k(int i14, int i15) {
        int i16;
        m52436b();
        if (i14 < 0 || i14 > (i16 = this.f63786f)) {
            throw new IndexOutOfBoundsException(m53230n(i14));
        }
        int[] iArr = this.f63785e;
        if (i16 < iArr.length) {
            System.arraycopy(iArr, i14, iArr, i14 + 1, i16 - i14);
        } else {
            int[] iArr2 = new int[((i16 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i14);
            System.arraycopy(this.f63785e, i14, iArr2, i14 + 1, this.f63786f - i14);
            this.f63785e = iArr2;
        }
        this.f63785e[i14] = i15;
        this.f63786f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer get(int i14) {
        return Integer.valueOf(getInt(i14));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C19218a0.g mo52422a(int i14) {
        if (i14 >= this.f63786f) {
            return new C19286z(Arrays.copyOf(this.f63785e, i14), this.f63786f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i14) {
        m52436b();
        m53229l(i14);
        int[] iArr = this.f63785e;
        int i15 = iArr[i14];
        if (i14 < this.f63786f - 1) {
            System.arraycopy(iArr, i14 + 1, iArr, i14, (r2 - i14) - 1);
        }
        this.f63786f--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i15);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer set(int i14, Integer num) {
        return Integer.valueOf(m53232O(i14, num.intValue()));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m52436b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f63785e;
        System.arraycopy(iArr, i15, iArr, i14, this.f63786f - i15);
        this.f63786f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63786f;
    }

    public C19286z(int[] iArr, int i14) {
        this.f63785e = iArr;
        this.f63786f = i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m52436b();
        for (int i14 = 0; i14 < this.f63786f; i14++) {
            if (obj.equals(Integer.valueOf(this.f63785e[i14]))) {
                int[] iArr = this.f63785e;
                System.arraycopy(iArr, i14 + 1, iArr, i14, (this.f63786f - i14) - 1);
                this.f63786f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
