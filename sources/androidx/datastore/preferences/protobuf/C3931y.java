package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3933z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: IntArrayList.java */
/* renamed from: androidx.datastore.preferences.protobuf.y */
/* loaded from: classes.dex */
public final class C3931y extends AbstractC3871c<Integer> implements C3933z.g, RandomAccess, InterfaceC3932y0 {

    /* renamed from: g */
    public static final C3931y f21824g;

    /* renamed from: e */
    public int[] f21825e;

    /* renamed from: f */
    public int f21826f;

    static {
        C3931y c3931y = new C3931y(new int[0], 0);
        f21824g = c3931y;
        c3931y.mo17101f();
    }

    public C3931y() {
        this(new int[10], 0);
    }

    /* renamed from: l */
    private void m17866l(int i14) {
        if (i14 < 0 || i14 >= this.f21826f) {
            throw new IndexOutOfBoundsException(m17867n(i14));
        }
    }

    /* renamed from: n */
    private String m17867n(int i14) {
        return "Index:" + i14 + ", Size:" + this.f21826f;
    }

    /* renamed from: C0 */
    public void m17868C0(int i14) {
        m17100b();
        int i15 = this.f21826f;
        int[] iArr = this.f21825e;
        if (i15 == iArr.length) {
            int[] iArr2 = new int[((i15 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i15);
            this.f21825e = iArr2;
        }
        int[] iArr3 = this.f21825e;
        int i16 = this.f21826f;
        this.f21826f = i16 + 1;
        iArr3[i16] = i14;
    }

    /* renamed from: O */
    public int m17869O(int i14, int i15) {
        m17100b();
        m17866l(i14);
        int[] iArr = this.f21825e;
        int i16 = iArr[i14];
        iArr[i14] = i15;
        return i16;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        m17100b();
        C3933z.m17877a(collection);
        if (!(collection instanceof C3931y)) {
            return super.addAll(collection);
        }
        C3931y c3931y = (C3931y) collection;
        int i14 = c3931y.f21826f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f21826f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        int[] iArr = this.f21825e;
        if (i16 > iArr.length) {
            this.f21825e = Arrays.copyOf(iArr, i16);
        }
        System.arraycopy(c3931y.f21825e, 0, this.f21825e, this.f21826f, c3931y.f21826f);
        this.f21826f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3931y)) {
            return super.equals(obj);
        }
        C3931y c3931y = (C3931y) obj;
        if (this.f21826f != c3931y.f21826f) {
            return false;
        }
        int[] iArr = c3931y.f21825e;
        for (int i14 = 0; i14 < this.f21826f; i14++) {
            if (this.f21825e[i14] != iArr[i14]) {
                return false;
            }
        }
        return true;
    }

    public int getInt(int i14) {
        m17866l(i14);
        return this.f21825e[i14];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i14 = 1;
        for (int i15 = 0; i15 < this.f21826f; i15++) {
            i14 = (i14 * 31) + this.f21825e[i15];
        }
        return i14;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Integer num) {
        m17872k(i14, num.intValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        m17868C0(num.intValue());
        return true;
    }

    /* renamed from: k */
    public final void m17872k(int i14, int i15) {
        int i16;
        m17100b();
        if (i14 < 0 || i14 > (i16 = this.f21826f)) {
            throw new IndexOutOfBoundsException(m17867n(i14));
        }
        int[] iArr = this.f21825e;
        if (i16 < iArr.length) {
            System.arraycopy(iArr, i14, iArr, i14 + 1, i16 - i14);
        } else {
            int[] iArr2 = new int[((i16 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i14);
            System.arraycopy(this.f21825e, i14, iArr2, i14 + 1, this.f21826f - i14);
            this.f21825e = iArr2;
        }
        this.f21825e[i14] = i15;
        this.f21826f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer get(int i14) {
        return Integer.valueOf(getInt(i14));
    }

    @Override // androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C3933z.g mo17098a(int i14) {
        if (i14 >= this.f21826f) {
            return new C3931y(Arrays.copyOf(this.f21825e, i14), this.f21826f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i14) {
        m17100b();
        m17866l(i14);
        int[] iArr = this.f21825e;
        int i15 = iArr[i14];
        if (i14 < this.f21826f - 1) {
            System.arraycopy(iArr, i14 + 1, iArr, i14, (r2 - i14) - 1);
        }
        this.f21826f--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i15);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer set(int i14, Integer num) {
        return Integer.valueOf(m17869O(i14, num.intValue()));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m17100b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f21825e;
        System.arraycopy(iArr, i15, iArr, i14, this.f21826f - i15);
        this.f21826f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21826f;
    }

    public C3931y(int[] iArr, int i14) {
        this.f21825e = iArr;
        this.f21826f = i14;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m17100b();
        for (int i14 = 0; i14 < this.f21826f; i14++) {
            if (obj.equals(Integer.valueOf(this.f21825e[i14]))) {
                int[] iArr = this.f21825e;
                System.arraycopy(iArr, i14 + 1, iArr, i14, (this.f21826f - i14) - 1);
                this.f21826f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
