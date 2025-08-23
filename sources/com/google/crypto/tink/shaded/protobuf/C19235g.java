package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: BooleanArrayList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.g */
/* loaded from: classes10.dex */
public final class C19235g extends AbstractC19223c<Boolean> implements C19218a0.a, RandomAccess, InterfaceC19287z0 {

    /* renamed from: g */
    public static final C19235g f63494g;

    /* renamed from: e */
    public boolean[] f63495e;

    /* renamed from: f */
    public int f63496f;

    static {
        C19235g c19235g = new C19235g(new boolean[0], 0);
        f63494g = c19235g;
        c19235g.mo52423f();
    }

    public C19235g() {
        this(new boolean[10], 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        m52436b();
        C19218a0.m52412a(collection);
        if (!(collection instanceof C19235g)) {
            return super.addAll(collection);
        }
        C19235g c19235g = (C19235g) collection;
        int i14 = c19235g.f63496f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f63496f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        boolean[] zArr = this.f63495e;
        if (i16 > zArr.length) {
            this.f63495e = Arrays.copyOf(zArr, i16);
        }
        System.arraycopy(c19235g.f63495e, 0, this.f63495e, this.f63496f, c19235g.f63496f);
        this.f63496f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19235g)) {
            return super.equals(obj);
        }
        C19235g c19235g = (C19235g) obj;
        if (this.f63496f != c19235g.f63496f) {
            return false;
        }
        boolean[] zArr = c19235g.f63495e;
        for (int i14 = 0; i14 < this.f63496f; i14++) {
            if (this.f63495e[i14] != zArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM52414c = 1;
        for (int i14 = 0; i14 < this.f63496f; i14++) {
            iM52414c = (iM52414c * 31) + C19218a0.m52414c(this.f63495e[i14]);
        }
        return iM52414c;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Boolean bool) {
        m52584k(i14, bool.booleanValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        m52585l(bool.booleanValue());
        return true;
    }

    /* renamed from: k */
    public final void m52584k(int i14, boolean z14) {
        int i15;
        m52436b();
        if (i14 < 0 || i14 > (i15 = this.f63496f)) {
            throw new IndexOutOfBoundsException(m52589p(i14));
        }
        boolean[] zArr = this.f63495e;
        if (i15 < zArr.length) {
            System.arraycopy(zArr, i14, zArr, i14 + 1, i15 - i14);
        } else {
            boolean[] zArr2 = new boolean[((i15 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i14);
            System.arraycopy(this.f63495e, i14, zArr2, i14 + 1, this.f63496f - i14);
            this.f63495e = zArr2;
        }
        this.f63495e[i14] = z14;
        this.f63496f++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: l */
    public void m52585l(boolean z14) {
        m52436b();
        int i14 = this.f63496f;
        boolean[] zArr = this.f63495e;
        if (i14 == zArr.length) {
            boolean[] zArr2 = new boolean[((i14 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i14);
            this.f63495e = zArr2;
        }
        boolean[] zArr3 = this.f63495e;
        int i15 = this.f63496f;
        this.f63496f = i15 + 1;
        zArr3[i15] = z14;
    }

    /* renamed from: m */
    public final void m52586m(int i14) {
        if (i14 < 0 || i14 >= this.f63496f) {
            throw new IndexOutOfBoundsException(m52589p(i14));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i14) {
        return Boolean.valueOf(m52588o(i14));
    }

    /* renamed from: o */
    public boolean m52588o(int i14) {
        m52586m(i14);
        return this.f63495e[i14];
    }

    /* renamed from: p */
    public final String m52589p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f63496f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C19218a0.a mo52422a(int i14) {
        if (i14 >= this.f63496f) {
            return new C19235g(Arrays.copyOf(this.f63495e, i14), this.f63496f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m52436b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f63495e;
        System.arraycopy(zArr, i15, zArr, i14, this.f63496f - i15);
        this.f63496f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i14) {
        m52436b();
        m52586m(i14);
        boolean[] zArr = this.f63495e;
        boolean z14 = zArr[i14];
        if (i14 < this.f63496f - 1) {
            System.arraycopy(zArr, i14 + 1, zArr, i14, (r2 - i14) - 1);
        }
        this.f63496f--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63496f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i14, Boolean bool) {
        return Boolean.valueOf(m52593u(i14, bool.booleanValue()));
    }

    /* renamed from: u */
    public boolean m52593u(int i14, boolean z14) {
        m52436b();
        m52586m(i14);
        boolean[] zArr = this.f63495e;
        boolean z15 = zArr[i14];
        zArr[i14] = z14;
        return z15;
    }

    public C19235g(boolean[] zArr, int i14) {
        this.f63495e = zArr;
        this.f63496f = i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m52436b();
        for (int i14 = 0; i14 < this.f63496f; i14++) {
            if (obj.equals(Boolean.valueOf(this.f63495e[i14]))) {
                boolean[] zArr = this.f63495e;
                System.arraycopy(zArr, i14 + 1, zArr, i14, (this.f63496f - i14) - 1);
                this.f63496f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
