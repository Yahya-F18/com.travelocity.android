package com.google.protobuf;

import com.google.protobuf.C19531z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: IntArrayList.java */
/* renamed from: com.google.protobuf.y */
/* loaded from: classes11.dex */
public final class C19529y extends AbstractC19464c<Integer> implements C19531z.g, RandomAccess, InterfaceC19466c1 {

    /* renamed from: g */
    public static final C19529y f64750g = new C19529y(new int[0], 0, false);

    /* renamed from: e */
    public int[] f64751e;

    /* renamed from: f */
    public int f64752f;

    public C19529y() {
        this(new int[10], 0, true);
    }

    /* renamed from: l */
    public static C19529y m55048l() {
        return f64750g;
    }

    /* renamed from: m */
    private void m55049m(int i14) {
        if (i14 < 0 || i14 >= this.f64752f) {
            throw new IndexOutOfBoundsException(m55050o(i14));
        }
    }

    /* renamed from: o */
    private String m55050o(int i14) {
        return "Index:" + i14 + ", Size:" + this.f64752f;
    }

    @Override // com.google.protobuf.C19531z.g
    /* renamed from: C0 */
    public void mo55051C0(int i14) {
        m54174b();
        int i15 = this.f64752f;
        int[] iArr = this.f64751e;
        if (i15 == iArr.length) {
            int[] iArr2 = new int[((i15 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i15);
            this.f64751e = iArr2;
        }
        int[] iArr3 = this.f64751e;
        int i16 = this.f64752f;
        this.f64752f = i16 + 1;
        iArr3[i16] = i14;
    }

    @Override // com.google.protobuf.C19531z.g
    /* renamed from: O */
    public int mo55052O(int i14, int i15) {
        m54174b();
        m55049m(i14);
        int[] iArr = this.f64751e;
        int i16 = iArr[i14];
        iArr[i14] = i15;
        return i16;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        m54174b();
        C19531z.m55059a(collection);
        if (!(collection instanceof C19529y)) {
            return super.addAll(collection);
        }
        C19529y c19529y = (C19529y) collection;
        int i14 = c19529y.f64752f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f64752f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        int[] iArr = this.f64751e;
        if (i16 > iArr.length) {
            this.f64751e = Arrays.copyOf(iArr, i16);
        }
        System.arraycopy(c19529y.f64751e, 0, this.f64751e, this.f64752f, c19529y.f64752f);
        this.f64752f = i16;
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
        if (!(obj instanceof C19529y)) {
            return super.equals(obj);
        }
        C19529y c19529y = (C19529y) obj;
        if (this.f64752f != c19529y.f64752f) {
            return false;
        }
        int[] iArr = c19529y.f64751e;
        for (int i14 = 0; i14 < this.f64752f; i14++) {
            if (this.f64751e[i14] != iArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.C19531z.g
    public int getInt(int i14) {
        m55049m(i14);
        return this.f64751e[i14];
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i14 = 1;
        for (int i15 = 0; i15 < this.f64752f; i15++) {
            i14 = (i14 * 31) + this.f64751e[i15];
        }
        return i14;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Integer num) {
        m55055k(i14, num.intValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.f64751e[i14] == iIntValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        mo55051C0(num.intValue());
        return true;
    }

    /* renamed from: k */
    public final void m55055k(int i14, int i15) {
        int i16;
        m54174b();
        if (i14 < 0 || i14 > (i16 = this.f64752f)) {
            throw new IndexOutOfBoundsException(m55050o(i14));
        }
        int[] iArr = this.f64751e;
        if (i16 < iArr.length) {
            System.arraycopy(iArr, i14, iArr, i14 + 1, i16 - i14);
        } else {
            int[] iArr2 = new int[((i16 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i14);
            System.arraycopy(this.f64751e, i14, iArr2, i14 + 1, this.f64752f - i14);
            this.f64751e = iArr2;
        }
        this.f64751e[i14] = i15;
        this.f64752f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer get(int i14) {
        return Integer.valueOf(getInt(i14));
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i14) {
        m54174b();
        m55049m(i14);
        int[] iArr = this.f64751e;
        int i15 = iArr[i14];
        if (i14 < this.f64752f - 1) {
            System.arraycopy(iArr, i14 + 1, iArr, i14, (r2 - i14) - 1);
        }
        this.f64752f--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i15);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer set(int i14, Integer num) {
        return Integer.valueOf(mo55052O(i14, num.intValue()));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m54174b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f64751e;
        System.arraycopy(iArr, i15, iArr, i14, this.f64752f - i15);
        this.f64752f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64752f;
    }

    public C19529y(int[] iArr, int i14, boolean z14) {
        super(z14);
        this.f64751e = iArr;
        this.f64752f = i14;
    }

    @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
    /* renamed from: a */
    public C19531z.i<Integer> mo54234a(int i14) {
        if (i14 >= this.f64752f) {
            return new C19529y(Arrays.copyOf(this.f64751e, i14), this.f64752f, true);
        }
        throw new IllegalArgumentException();
    }
}
