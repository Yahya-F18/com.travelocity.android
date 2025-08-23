package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3933z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: FloatArrayList.java */
/* renamed from: androidx.datastore.preferences.protobuf.v */
/* loaded from: classes.dex */
public final class C3925v extends AbstractC3871c<Float> implements C3933z.f, RandomAccess, InterfaceC3932y0 {

    /* renamed from: g */
    public static final C3925v f21800g;

    /* renamed from: e */
    public float[] f21801e;

    /* renamed from: f */
    public int f21802f;

    static {
        C3925v c3925v = new C3925v(new float[0], 0);
        f21800g = c3925v;
        c3925v.mo17101f();
    }

    public C3925v() {
        this(new float[10], 0);
    }

    /* renamed from: m */
    private void m17814m(int i14) {
        if (i14 < 0 || i14 >= this.f21802f) {
            throw new IndexOutOfBoundsException(m17815p(i14));
        }
    }

    /* renamed from: p */
    private String m17815p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f21802f;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        m17100b();
        C3933z.m17877a(collection);
        if (!(collection instanceof C3925v)) {
            return super.addAll(collection);
        }
        C3925v c3925v = (C3925v) collection;
        int i14 = c3925v.f21802f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f21802f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        float[] fArr = this.f21801e;
        if (i16 > fArr.length) {
            this.f21801e = Arrays.copyOf(fArr, i16);
        }
        System.arraycopy(c3925v.f21801e, 0, this.f21801e, this.f21802f, c3925v.f21802f);
        this.f21802f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3925v)) {
            return super.equals(obj);
        }
        C3925v c3925v = (C3925v) obj;
        if (this.f21802f != c3925v.f21802f) {
            return false;
        }
        float[] fArr = c3925v.f21801e;
        for (int i14 = 0; i14 < this.f21802f; i14++) {
            if (Float.floatToIntBits(this.f21801e[i14]) != Float.floatToIntBits(fArr[i14])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i14 = 0; i14 < this.f21802f; i14++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f21801e[i14]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Float f14) {
        m17819l(i14, f14.floatValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f14) {
        m17818k(f14.floatValue());
        return true;
    }

    /* renamed from: k */
    public void m17818k(float f14) {
        m17100b();
        int i14 = this.f21802f;
        float[] fArr = this.f21801e;
        if (i14 == fArr.length) {
            float[] fArr2 = new float[((i14 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i14);
            this.f21801e = fArr2;
        }
        float[] fArr3 = this.f21801e;
        int i15 = this.f21802f;
        this.f21802f = i15 + 1;
        fArr3[i15] = f14;
    }

    /* renamed from: l */
    public final void m17819l(int i14, float f14) {
        int i15;
        m17100b();
        if (i14 < 0 || i14 > (i15 = this.f21802f)) {
            throw new IndexOutOfBoundsException(m17815p(i14));
        }
        float[] fArr = this.f21801e;
        if (i15 < fArr.length) {
            System.arraycopy(fArr, i14, fArr, i14 + 1, i15 - i14);
        } else {
            float[] fArr2 = new float[((i15 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i14);
            System.arraycopy(this.f21801e, i14, fArr2, i14 + 1, this.f21802f - i14);
            this.f21801e = fArr2;
        }
        this.f21801e[i14] = f14;
        this.f21802f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Float get(int i14) {
        return Float.valueOf(m17821o(i14));
    }

    /* renamed from: o */
    public float m17821o(int i14) {
        m17814m(i14);
        return this.f21801e[i14];
    }

    @Override // androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C3933z.f mo17098a(int i14) {
        if (i14 >= this.f21802f) {
            return new C3925v(Arrays.copyOf(this.f21801e, i14), this.f21802f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m17100b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f21801e;
        System.arraycopy(fArr, i15, fArr, i14, this.f21802f - i15);
        this.f21802f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float remove(int i14) {
        m17100b();
        m17814m(i14);
        float[] fArr = this.f21801e;
        float f14 = fArr[i14];
        if (i14 < this.f21802f - 1) {
            System.arraycopy(fArr, i14 + 1, fArr, i14, (r2 - i14) - 1);
        }
        this.f21802f--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21802f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float set(int i14, Float f14) {
        return Float.valueOf(m17825u(i14, f14.floatValue()));
    }

    /* renamed from: u */
    public float m17825u(int i14, float f14) {
        m17100b();
        m17814m(i14);
        float[] fArr = this.f21801e;
        float f15 = fArr[i14];
        fArr[i14] = f14;
        return f15;
    }

    public C3925v(float[] fArr, int i14) {
        this.f21801e = fArr;
        this.f21802f = i14;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m17100b();
        for (int i14 = 0; i14 < this.f21802f; i14++) {
            if (obj.equals(Float.valueOf(this.f21801e[i14]))) {
                float[] fArr = this.f21801e;
                System.arraycopy(fArr, i14 + 1, fArr, i14, (this.f21802f - i14) - 1);
                this.f21802f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
