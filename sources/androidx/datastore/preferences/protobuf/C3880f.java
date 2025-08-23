package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3933z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: BooleanArrayList.java */
/* renamed from: androidx.datastore.preferences.protobuf.f */
/* loaded from: classes.dex */
public final class C3880f extends AbstractC3871c<Boolean> implements C3933z.a, RandomAccess, InterfaceC3932y0 {

    /* renamed from: g */
    public static final C3880f f21518g;

    /* renamed from: e */
    public boolean[] f21519e;

    /* renamed from: f */
    public int f21520f;

    static {
        C3880f c3880f = new C3880f(new boolean[0], 0);
        f21518g = c3880f;
        c3880f.mo17101f();
    }

    public C3880f() {
        this(new boolean[10], 0);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        m17100b();
        C3933z.m17877a(collection);
        if (!(collection instanceof C3880f)) {
            return super.addAll(collection);
        }
        C3880f c3880f = (C3880f) collection;
        int i14 = c3880f.f21520f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f21520f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        boolean[] zArr = this.f21519e;
        if (i16 > zArr.length) {
            this.f21519e = Arrays.copyOf(zArr, i16);
        }
        System.arraycopy(c3880f.f21519e, 0, this.f21519e, this.f21520f, c3880f.f21520f);
        this.f21520f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3880f)) {
            return super.equals(obj);
        }
        C3880f c3880f = (C3880f) obj;
        if (this.f21520f != c3880f.f21520f) {
            return false;
        }
        boolean[] zArr = c3880f.f21519e;
        for (int i14 = 0; i14 < this.f21520f; i14++) {
            if (this.f21519e[i14] != zArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM17879c = 1;
        for (int i14 = 0; i14 < this.f21520f; i14++) {
            iM17879c = (iM17879c * 31) + C3933z.m17879c(this.f21519e[i14]);
        }
        return iM17879c;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Boolean bool) {
        m17202k(i14, bool.booleanValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        m17203l(bool.booleanValue());
        return true;
    }

    /* renamed from: k */
    public final void m17202k(int i14, boolean z14) {
        int i15;
        m17100b();
        if (i14 < 0 || i14 > (i15 = this.f21520f)) {
            throw new IndexOutOfBoundsException(m17207p(i14));
        }
        boolean[] zArr = this.f21519e;
        if (i15 < zArr.length) {
            System.arraycopy(zArr, i14, zArr, i14 + 1, i15 - i14);
        } else {
            boolean[] zArr2 = new boolean[((i15 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i14);
            System.arraycopy(this.f21519e, i14, zArr2, i14 + 1, this.f21520f - i14);
            this.f21519e = zArr2;
        }
        this.f21519e[i14] = z14;
        this.f21520f++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: l */
    public void m17203l(boolean z14) {
        m17100b();
        int i14 = this.f21520f;
        boolean[] zArr = this.f21519e;
        if (i14 == zArr.length) {
            boolean[] zArr2 = new boolean[((i14 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i14);
            this.f21519e = zArr2;
        }
        boolean[] zArr3 = this.f21519e;
        int i15 = this.f21520f;
        this.f21520f = i15 + 1;
        zArr3[i15] = z14;
    }

    /* renamed from: m */
    public final void m17204m(int i14) {
        if (i14 < 0 || i14 >= this.f21520f) {
            throw new IndexOutOfBoundsException(m17207p(i14));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i14) {
        return Boolean.valueOf(m17206o(i14));
    }

    /* renamed from: o */
    public boolean m17206o(int i14) {
        m17204m(i14);
        return this.f21519e[i14];
    }

    /* renamed from: p */
    public final String m17207p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f21520f;
    }

    @Override // androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C3933z.a mo17098a(int i14) {
        if (i14 >= this.f21520f) {
            return new C3880f(Arrays.copyOf(this.f21519e, i14), this.f21520f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m17100b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f21519e;
        System.arraycopy(zArr, i15, zArr, i14, this.f21520f - i15);
        this.f21520f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i14) {
        m17100b();
        m17204m(i14);
        boolean[] zArr = this.f21519e;
        boolean z14 = zArr[i14];
        if (i14 < this.f21520f - 1) {
            System.arraycopy(zArr, i14 + 1, zArr, i14, (r2 - i14) - 1);
        }
        this.f21520f--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21520f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i14, Boolean bool) {
        return Boolean.valueOf(m17211u(i14, bool.booleanValue()));
    }

    /* renamed from: u */
    public boolean m17211u(int i14, boolean z14) {
        m17100b();
        m17204m(i14);
        boolean[] zArr = this.f21519e;
        boolean z15 = zArr[i14];
        zArr[i14] = z14;
        return z15;
    }

    public C3880f(boolean[] zArr, int i14) {
        this.f21519e = zArr;
        this.f21520f = i14;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m17100b();
        for (int i14 = 0; i14 < this.f21520f; i14++) {
            if (obj.equals(Boolean.valueOf(this.f21519e[i14]))) {
                boolean[] zArr = this.f21519e;
                System.arraycopy(zArr, i14 + 1, zArr, i14, (this.f21520f - i14) - 1);
                this.f21520f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
