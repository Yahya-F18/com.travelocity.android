package hj3;

import hj3.InterfaceC32264h;

/* compiled from: JacksonFeatureSet.java */
/* renamed from: hj3.i */
/* loaded from: classes9.dex */
public final class C32265i<F extends InterfaceC32264h> {

    /* renamed from: a */
    public int f121281a;

    public C32265i(int i14) {
        this.f121281a = i14;
    }

    /* renamed from: a */
    public static <F extends InterfaceC32264h> C32265i<F> m95556a(F[] fArr) {
        if (fArr.length > 31) {
            throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", fArr[0].getClass().getName(), Integer.valueOf(fArr.length)));
        }
        int iMo28879a = 0;
        for (F f14 : fArr) {
            if (f14.mo28880b()) {
                iMo28879a |= f14.mo28879a();
            }
        }
        return new C32265i<>(iMo28879a);
    }

    /* renamed from: b */
    public boolean m95557b(F f14) {
        return (this.f121281a & f14.mo28879a()) != 0;
    }

    /* renamed from: c */
    public C32265i<F> m95558c(F f14) {
        int iMo28879a = f14.mo28879a() | this.f121281a;
        return iMo28879a == this.f121281a ? this : new C32265i<>(iMo28879a);
    }
}
