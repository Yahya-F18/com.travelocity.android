package com.google.protobuf;

import com.google.protobuf.C19531z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: FloatArrayList.java */
/* renamed from: com.google.protobuf.v */
/* loaded from: classes11.dex */
public final class C19521v extends AbstractC19464c<Float> implements C19531z.f, RandomAccess, InterfaceC19466c1 {

    /* renamed from: g */
    public static final C19521v f64665g = new C19521v(new float[0], 0, false);

    /* renamed from: e */
    public float[] f64666e;

    /* renamed from: f */
    public int f64667f;

    public C19521v() {
        this(new float[10], 0, true);
    }

    /* renamed from: m */
    public static C19521v m54947m() {
        return f64665g;
    }

    /* renamed from: n */
    private void m54948n(int i14) {
        if (i14 < 0 || i14 >= this.f64667f) {
            throw new IndexOutOfBoundsException(m54949q(i14));
        }
    }

    /* renamed from: q */
    private String m54949q(int i14) {
        return "Index:" + i14 + ", Size:" + this.f64667f;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        m54174b();
        C19531z.m55059a(collection);
        if (!(collection instanceof C19521v)) {
            return super.addAll(collection);
        }
        C19521v c19521v = (C19521v) collection;
        int i14 = c19521v.f64667f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f64667f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        float[] fArr = this.f64666e;
        if (i16 > fArr.length) {
            this.f64666e = Arrays.copyOf(fArr, i16);
        }
        System.arraycopy(c19521v.f64666e, 0, this.f64666e, this.f64667f, c19521v.f64667f);
        this.f64667f = i16;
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
        if (!(obj instanceof C19521v)) {
            return super.equals(obj);
        }
        C19521v c19521v = (C19521v) obj;
        if (this.f64667f != c19521v.f64667f) {
            return false;
        }
        float[] fArr = c19521v.f64666e;
        for (int i14 = 0; i14 < this.f64667f; i14++) {
            if (Float.floatToIntBits(this.f64666e[i14]) != Float.floatToIntBits(fArr[i14])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i14 = 0; i14 < this.f64667f; i14++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f64666e[i14]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Float f14) {
        m54953l(i14, f14.floatValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.f64666e[i14] == fFloatValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f14) {
        m54952k(f14.floatValue());
        return true;
    }

    /* renamed from: k */
    public void m54952k(float f14) {
        m54174b();
        int i14 = this.f64667f;
        float[] fArr = this.f64666e;
        if (i14 == fArr.length) {
            float[] fArr2 = new float[((i14 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i14);
            this.f64666e = fArr2;
        }
        float[] fArr3 = this.f64666e;
        int i15 = this.f64667f;
        this.f64667f = i15 + 1;
        fArr3[i15] = f14;
    }

    /* renamed from: l */
    public final void m54953l(int i14, float f14) {
        int i15;
        m54174b();
        if (i14 < 0 || i14 > (i15 = this.f64667f)) {
            throw new IndexOutOfBoundsException(m54949q(i14));
        }
        float[] fArr = this.f64666e;
        if (i15 < fArr.length) {
            System.arraycopy(fArr, i14, fArr, i14 + 1, i15 - i14);
        } else {
            float[] fArr2 = new float[((i15 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i14);
            System.arraycopy(this.f64666e, i14, fArr2, i14 + 1, this.f64667f - i14);
            this.f64666e = fArr2;
        }
        this.f64666e[i14] = f14;
        this.f64667f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Float get(int i14) {
        return Float.valueOf(m54955p(i14));
    }

    /* renamed from: p */
    public float m54955p(int i14) {
        m54948n(i14);
        return this.f64666e[i14];
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m54174b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f64666e;
        System.arraycopy(fArr, i15, fArr, i14, this.f64667f - i15);
        this.f64667f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float remove(int i14) {
        m54174b();
        m54948n(i14);
        float[] fArr = this.f64666e;
        float f14 = fArr[i14];
        if (i14 < this.f64667f - 1) {
            System.arraycopy(fArr, i14 + 1, fArr, i14, (r2 - i14) - 1);
        }
        this.f64667f--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64667f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float set(int i14, Float f14) {
        return Float.valueOf(m54958u(i14, f14.floatValue()));
    }

    /* renamed from: u */
    public float m54958u(int i14, float f14) {
        m54174b();
        m54948n(i14);
        float[] fArr = this.f64666e;
        float f15 = fArr[i14];
        fArr[i14] = f14;
        return f15;
    }

    public C19521v(float[] fArr, int i14, boolean z14) {
        super(z14);
        this.f64666e = fArr;
        this.f64667f = i14;
    }

    @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
    /* renamed from: a */
    public C19531z.i<Float> mo54234a(int i14) {
        if (i14 >= this.f64667f) {
            return new C19521v(Arrays.copyOf(this.f64666e, i14), this.f64667f, true);
        }
        throw new IllegalArgumentException();
    }
}
