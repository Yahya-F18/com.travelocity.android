package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: ProtobufArrayList.java */
/* renamed from: androidx.datastore.preferences.protobuf.b1 */
/* loaded from: classes.dex */
public final class C3870b1<E> extends AbstractC3871c<E> implements RandomAccess {

    /* renamed from: g */
    public static final C3870b1<Object> f21492g;

    /* renamed from: e */
    public E[] f21493e;

    /* renamed from: f */
    public int f21494f;

    static {
        C3870b1<Object> c3870b1 = new C3870b1<>(new Object[0], 0);
        f21492g = c3870b1;
        c3870b1.mo17101f();
    }

    public C3870b1(E[] eArr, int i14) {
        this.f21493e = eArr;
        this.f21494f = i14;
    }

    /* renamed from: i */
    public static <E> E[] m17094i(int i14) {
        return (E[]) new Object[i14];
    }

    /* renamed from: j */
    public static <E> C3870b1<E> m17095j() {
        return (C3870b1<E>) f21492g;
    }

    /* renamed from: k */
    private void m17096k(int i14) {
        if (i14 < 0 || i14 >= this.f21494f) {
            throw new IndexOutOfBoundsException(m17097l(i14));
        }
    }

    /* renamed from: l */
    private String m17097l(int i14) {
        return "Index:" + i14 + ", Size:" + this.f21494f;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e14) {
        m17100b();
        int i14 = this.f21494f;
        E[] eArr = this.f21493e;
        if (i14 == eArr.length) {
            this.f21493e = (E[]) Arrays.copyOf(eArr, ((i14 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f21493e;
        int i15 = this.f21494f;
        this.f21494f = i15 + 1;
        eArr2[i15] = e14;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i14) {
        m17096k(i14);
        return this.f21493e[i14];
    }

    @Override // androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3870b1<E> mo17098a(int i14) {
        if (i14 >= this.f21494f) {
            return new C3870b1<>(Arrays.copyOf(this.f21493e, i14), this.f21494f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i14) {
        m17100b();
        m17096k(i14);
        E[] eArr = this.f21493e;
        E e14 = eArr[i14];
        if (i14 < this.f21494f - 1) {
            System.arraycopy(eArr, i14 + 1, eArr, i14, (r2 - i14) - 1);
        }
        this.f21494f--;
        ((AbstractList) this).modCount++;
        return e14;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i14, E e14) {
        m17100b();
        m17096k(i14);
        E[] eArr = this.f21493e;
        E e15 = eArr[i14];
        eArr[i14] = e14;
        ((AbstractList) this).modCount++;
        return e15;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21494f;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i14, E e14) {
        int i15;
        m17100b();
        if (i14 >= 0 && i14 <= (i15 = this.f21494f)) {
            E[] eArr = this.f21493e;
            if (i15 < eArr.length) {
                System.arraycopy(eArr, i14, eArr, i14 + 1, i15 - i14);
            } else {
                E[] eArr2 = (E[]) m17094i(((i15 * 3) / 2) + 1);
                System.arraycopy(this.f21493e, 0, eArr2, 0, i14);
                System.arraycopy(this.f21493e, i14, eArr2, i14 + 1, this.f21494f - i14);
                this.f21493e = eArr2;
            }
            this.f21493e[i14] = e14;
            this.f21494f++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m17097l(i14));
    }
}
