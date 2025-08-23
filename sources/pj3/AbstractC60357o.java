package pj3;

import ij3.AbstractC34821j;

/* compiled from: AnnotatedWithParams.java */
/* renamed from: pj3.o */
/* loaded from: classes10.dex */
public abstract class AbstractC60357o extends AbstractC60351j {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final C60359q[] f240037f;

    public AbstractC60357o(InterfaceC60348h0 interfaceC60348h0, C60359q c60359q, C60359q[] c60359qArr) {
        super(interfaceC60348h0, c60359q);
        this.f240037f = c60359qArr;
    }

    /* renamed from: r */
    public abstract Object mo188382r() throws Exception;

    /* renamed from: s */
    public abstract Object mo188383s(Object[] objArr) throws Exception;

    /* renamed from: t */
    public abstract Object mo188384t(Object obj) throws Exception;

    /* renamed from: u */
    public final C60356n m188525u(int i14) {
        return new C60356n(this, mo188386x(i14), this.f240013d, m188526v(i14), i14);
    }

    /* renamed from: v */
    public final C60359q m188526v(int i14) {
        C60359q[] c60359qArr = this.f240037f;
        if (c60359qArr == null || i14 < 0 || i14 >= c60359qArr.length) {
            return null;
        }
        return c60359qArr[i14];
    }

    /* renamed from: w */
    public abstract int mo188385w();

    /* renamed from: x */
    public abstract AbstractC34821j mo188386x(int i14);

    /* renamed from: y */
    public abstract Class<?> mo188387y(int i14);

    /* renamed from: z */
    public C60356n m188527z(int i14, C60359q c60359q) {
        this.f240037f[i14] = c60359q;
        return m188525u(i14);
    }
}
