package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: FloatArrayList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.w */
/* loaded from: classes10.dex */
public final class C19280w extends AbstractC19223c<Float> implements C19218a0.f, RandomAccess, InterfaceC19287z0 {

    /* renamed from: g */
    public static final C19280w f63759g;

    /* renamed from: e */
    public float[] f63760e;

    /* renamed from: f */
    public int f63761f;

    static {
        C19280w c19280w = new C19280w(new float[0], 0);
        f63759g = c19280w;
        c19280w.mo52423f();
    }

    public C19280w() {
        this(new float[10], 0);
    }

    /* renamed from: m */
    private void m53173m(int i14) {
        if (i14 < 0 || i14 >= this.f63761f) {
            throw new IndexOutOfBoundsException(m53174p(i14));
        }
    }

    /* renamed from: p */
    private String m53174p(int i14) {
        return "Index:" + i14 + ", Size:" + this.f63761f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        m52436b();
        C19218a0.m52412a(collection);
        if (!(collection instanceof C19280w)) {
            return super.addAll(collection);
        }
        C19280w c19280w = (C19280w) collection;
        int i14 = c19280w.f63761f;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.f63761f;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        float[] fArr = this.f63760e;
        if (i16 > fArr.length) {
            this.f63760e = Arrays.copyOf(fArr, i16);
        }
        System.arraycopy(c19280w.f63760e, 0, this.f63760e, this.f63761f, c19280w.f63761f);
        this.f63761f = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19280w)) {
            return super.equals(obj);
        }
        C19280w c19280w = (C19280w) obj;
        if (this.f63761f != c19280w.f63761f) {
            return false;
        }
        float[] fArr = c19280w.f63760e;
        for (int i14 = 0; i14 < this.f63761f; i14++) {
            if (Float.floatToIntBits(this.f63760e[i14]) != Float.floatToIntBits(fArr[i14])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i14 = 0; i14 < this.f63761f; i14++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f63760e[i14]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, Float f14) {
        m53178l(i14, f14.floatValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f14) {
        m53177k(f14.floatValue());
        return true;
    }

    /* renamed from: k */
    public void m53177k(float f14) {
        m52436b();
        int i14 = this.f63761f;
        float[] fArr = this.f63760e;
        if (i14 == fArr.length) {
            float[] fArr2 = new float[((i14 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i14);
            this.f63760e = fArr2;
        }
        float[] fArr3 = this.f63760e;
        int i15 = this.f63761f;
        this.f63761f = i15 + 1;
        fArr3[i15] = f14;
    }

    /* renamed from: l */
    public final void m53178l(int i14, float f14) {
        int i15;
        m52436b();
        if (i14 < 0 || i14 > (i15 = this.f63761f)) {
            throw new IndexOutOfBoundsException(m53174p(i14));
        }
        float[] fArr = this.f63760e;
        if (i15 < fArr.length) {
            System.arraycopy(fArr, i14, fArr, i14 + 1, i15 - i14);
        } else {
            float[] fArr2 = new float[((i15 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i14);
            System.arraycopy(this.f63760e, i14, fArr2, i14 + 1, this.f63761f - i14);
            this.f63760e = fArr2;
        }
        this.f63760e[i14] = f14;
        this.f63761f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Float get(int i14) {
        return Float.valueOf(m53180o(i14));
    }

    /* renamed from: o */
    public float m53180o(int i14) {
        m53173m(i14);
        return this.f63760e[i14];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C19218a0.f mo52422a(int i14) {
        if (i14 >= this.f63761f) {
            return new C19280w(Arrays.copyOf(this.f63760e, i14), this.f63761f);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i14, int i15) {
        m52436b();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f63760e;
        System.arraycopy(fArr, i15, fArr, i14, this.f63761f - i15);
        this.f63761f -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float remove(int i14) {
        m52436b();
        m53173m(i14);
        float[] fArr = this.f63760e;
        float f14 = fArr[i14];
        if (i14 < this.f63761f - 1) {
            System.arraycopy(fArr, i14 + 1, fArr, i14, (r2 - i14) - 1);
        }
        this.f63761f--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63761f;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float set(int i14, Float f14) {
        return Float.valueOf(m53184u(i14, f14.floatValue()));
    }

    /* renamed from: u */
    public float m53184u(int i14, float f14) {
        m52436b();
        m53173m(i14);
        float[] fArr = this.f63760e;
        float f15 = fArr[i14];
        fArr[i14] = f14;
        return f15;
    }

    public C19280w(float[] fArr, int i14) {
        this.f63760e = fArr;
        this.f63761f = i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m52436b();
        for (int i14 = 0; i14 < this.f63761f; i14++) {
            if (obj.equals(Float.valueOf(this.f63760e[i14]))) {
                float[] fArr = this.f63760e;
                System.arraycopy(fArr, i14 + 1, fArr, i14, (this.f63761f - i14) - 1);
                this.f63761f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
