package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: ProtobufArrayList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.c1 */
/* loaded from: classes10.dex */
public final class C19225c1<E> extends AbstractC19223c<E> implements RandomAccess {

    /* renamed from: g */
    public static final C19225c1<Object> f63465g;

    /* renamed from: e */
    public E[] f63466e;

    /* renamed from: f */
    public int f63467f;

    static {
        C19225c1<Object> c19225c1 = new C19225c1<>(new Object[0], 0);
        f63465g = c19225c1;
        c19225c1.mo52423f();
    }

    public C19225c1(E[] eArr, int i14) {
        this.f63466e = eArr;
        this.f63467f = i14;
    }

    /* renamed from: i */
    public static <E> E[] m52440i(int i14) {
        return (E[]) new Object[i14];
    }

    /* renamed from: j */
    public static <E> C19225c1<E> m52441j() {
        return (C19225c1<E>) f63465g;
    }

    /* renamed from: k */
    private void m52442k(int i14) {
        if (i14 < 0 || i14 >= this.f63467f) {
            throw new IndexOutOfBoundsException(m52443l(i14));
        }
    }

    /* renamed from: l */
    private String m52443l(int i14) {
        return "Index:" + i14 + ", Size:" + this.f63467f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e14) {
        m52436b();
        int i14 = this.f63467f;
        E[] eArr = this.f63466e;
        if (i14 == eArr.length) {
            this.f63466e = (E[]) Arrays.copyOf(eArr, ((i14 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f63466e;
        int i15 = this.f63467f;
        this.f63467f = i15 + 1;
        eArr2[i15] = e14;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i14) {
        m52442k(i14);
        return this.f63466e[i14];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C19225c1<E> mo52422a(int i14) {
        if (i14 >= this.f63467f) {
            return new C19225c1<>(Arrays.copyOf(this.f63466e, i14), this.f63467f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i14) {
        m52436b();
        m52442k(i14);
        E[] eArr = this.f63466e;
        E e14 = eArr[i14];
        if (i14 < this.f63467f - 1) {
            System.arraycopy(eArr, i14 + 1, eArr, i14, (r2 - i14) - 1);
        }
        this.f63467f--;
        ((AbstractList) this).modCount++;
        return e14;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i14, E e14) {
        m52436b();
        m52442k(i14);
        E[] eArr = this.f63466e;
        E e15 = eArr[i14];
        eArr[i14] = e14;
        ((AbstractList) this).modCount++;
        return e15;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63467f;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i14, E e14) {
        int i15;
        m52436b();
        if (i14 >= 0 && i14 <= (i15 = this.f63467f)) {
            E[] eArr = this.f63466e;
            if (i15 < eArr.length) {
                System.arraycopy(eArr, i14, eArr, i14 + 1, i15 - i14);
            } else {
                E[] eArr2 = (E[]) m52440i(((i15 * 3) / 2) + 1);
                System.arraycopy(this.f63466e, 0, eArr2, 0, i14);
                System.arraycopy(this.f63466e, i14, eArr2, i14 + 1, this.f63467f - i14);
                this.f63466e = eArr2;
            }
            this.f63466e[i14] = e14;
            this.f63467f++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m52443l(i14));
    }
}
