package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: ProtobufArrayList.java */
/* renamed from: com.google.protobuf.f1 */
/* loaded from: classes11.dex */
public final class C19475f1<E> extends AbstractC19464c<E> implements RandomAccess {

    /* renamed from: g */
    public static final C19475f1<Object> f64400g = new C19475f1<>(new Object[0], 0, false);

    /* renamed from: e */
    public E[] f64401e;

    /* renamed from: f */
    public int f64402f;

    public C19475f1(E[] eArr, int i14, boolean z14) {
        super(z14);
        this.f64401e = eArr;
        this.f64402f = i14;
    }

    /* renamed from: i */
    public static <E> E[] m54251i(int i14) {
        return (E[]) new Object[i14];
    }

    /* renamed from: j */
    public static <E> C19475f1<E> m54252j() {
        return (C19475f1<E>) f64400g;
    }

    /* renamed from: k */
    private void m54253k(int i14) {
        if (i14 < 0 || i14 >= this.f64402f) {
            throw new IndexOutOfBoundsException(m54254l(i14));
        }
    }

    /* renamed from: l */
    private String m54254l(int i14) {
        return "Index:" + i14 + ", Size:" + this.f64402f;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e14) {
        m54174b();
        int i14 = this.f64402f;
        E[] eArr = this.f64401e;
        if (i14 == eArr.length) {
            this.f64401e = (E[]) Arrays.copyOf(eArr, ((i14 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f64401e;
        int i15 = this.f64402f;
        this.f64402f = i15 + 1;
        eArr2[i15] = e14;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i14) {
        m54253k(i14);
        return this.f64401e[i14];
    }

    @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C19475f1<E> mo54234a(int i14) {
        if (i14 >= this.f64402f) {
            return new C19475f1<>(Arrays.copyOf(this.f64401e, i14), this.f64402f, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    public E remove(int i14) {
        m54174b();
        m54253k(i14);
        E[] eArr = this.f64401e;
        E e14 = eArr[i14];
        if (i14 < this.f64402f - 1) {
            System.arraycopy(eArr, i14 + 1, eArr, i14, (r2 - i14) - 1);
        }
        this.f64402f--;
        ((AbstractList) this).modCount++;
        return e14;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i14, E e14) {
        m54174b();
        m54253k(i14);
        E[] eArr = this.f64401e;
        E e15 = eArr[i14];
        eArr[i14] = e14;
        ((AbstractList) this).modCount++;
        return e15;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64402f;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i14, E e14) {
        int i15;
        m54174b();
        if (i14 >= 0 && i14 <= (i15 = this.f64402f)) {
            E[] eArr = this.f64401e;
            if (i15 < eArr.length) {
                System.arraycopy(eArr, i14, eArr, i14 + 1, i15 - i14);
            } else {
                E[] eArr2 = (E[]) m54251i(((i15 * 3) / 2) + 1);
                System.arraycopy(this.f64401e, 0, eArr2, 0, i14);
                System.arraycopy(this.f64401e, i14, eArr2, i14 + 1, this.f64402f - i14);
                this.f64401e = eArr2;
            }
            this.f64401e[i14] = e14;
            this.f64402f++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m54254l(i14));
    }
}
