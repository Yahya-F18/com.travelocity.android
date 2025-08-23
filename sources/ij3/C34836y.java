package ij3;

import ak3.C1277v;
import bj3.AbstractC6655f;
import bj3.InterfaceC6661l;
import hj3.C32261e;
import hj3.InterfaceC32262f;
import java.io.Serializable;
import java.text.DateFormat;
import kj3.AbstractC40604j;
import kj3.AbstractC40607m;
import kj3.AbstractC40608n;
import kj3.C40595a;
import kj3.C40602h;
import pj3.C60346g0;
import sj3.AbstractC68908d;
import wj3.AbstractC79583k;

/* compiled from: SerializationConfig.java */
/* renamed from: ij3.y */
/* loaded from: classes10.dex */
public final class C34836y extends AbstractC40608n<EnumC34837z, C34836y> implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: x */
    public static final InterfaceC6661l f132519x = new C32261e();

    /* renamed from: y */
    public static final int f132520y = AbstractC40607m.m121983c(EnumC34837z.class);

    /* renamed from: r */
    public final InterfaceC6661l f132521r;

    /* renamed from: s */
    public final int f132522s;

    /* renamed from: t */
    public final int f132523t;

    /* renamed from: u */
    public final int f132524u;

    /* renamed from: v */
    public final int f132525v;

    /* renamed from: w */
    public final int f132526w;

    public C34836y(C40595a c40595a, AbstractC68908d abstractC68908d, C60346g0 c60346g0, C1277v c1277v, C40602h c40602h) {
        super(c40595a, abstractC68908d, c60346g0, c1277v, c40602h);
        this.f132522s = f132520y;
        this.f132521r = f132519x;
        this.f132523t = 0;
        this.f132524u = 0;
        this.f132525v = 0;
        this.f132526w = 0;
    }

    @Override // kj3.AbstractC40608n
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final C34836y mo103912J(C40595a c40595a) {
        return this.f158088e == c40595a ? this : new C34836y(this, c40595a);
    }

    @Override // kj3.AbstractC40608n
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final C34836y mo103913K(long j14) {
        return new C34836y(this, j14, this.f132522s, this.f132523t, this.f132524u, this.f132525v, this.f132526w);
    }

    /* renamed from: f0 */
    public InterfaceC6661l m104204f0() {
        InterfaceC6661l interfaceC6661l = this.f132521r;
        return interfaceC6661l instanceof InterfaceC32262f ? (InterfaceC6661l) ((InterfaceC32262f) interfaceC6661l).mo95552h() : interfaceC6661l;
    }

    /* renamed from: g0 */
    public InterfaceC6661l m104205g0() {
        return this.f132521r;
    }

    /* renamed from: h0 */
    public AbstractC79583k m104206h0() {
        return null;
    }

    /* renamed from: i0 */
    public void m104207i0(AbstractC6655f abstractC6655f) {
        InterfaceC6661l interfaceC6661lM104204f0;
        if (EnumC34837z.INDENT_OUTPUT.m104214i(this.f132522s) && abstractC6655f.m28900s() == null && (interfaceC6661lM104204f0 = m104204f0()) != null) {
            abstractC6655f.m28883J(interfaceC6661lM104204f0);
        }
        boolean zM104214i = EnumC34837z.WRITE_BIGDECIMAL_AS_PLAIN.m104214i(this.f132522s);
        int i14 = this.f132524u;
        if (i14 != 0 || zM104214i) {
            int i15 = this.f132523t;
            if (zM104214i) {
                int iM28910l = AbstractC6655f.b.WRITE_BIGDECIMAL_AS_PLAIN.m28910l();
                i15 |= iM28910l;
                i14 |= iM28910l;
            }
            abstractC6655f.mo4099y(i15, i14);
        }
        int i16 = this.f132526w;
        if (i16 != 0) {
            abstractC6655f.m28904x(this.f132525v, i16);
        }
    }

    /* renamed from: j0 */
    public AbstractC34814c m104208j0(AbstractC34821j abstractC34821j) {
        return m121999i().mo188553e(this, abstractC34821j, this);
    }

    /* renamed from: k0 */
    public final boolean m104209k0(EnumC34837z enumC34837z) {
        return (this.f132522s & enumC34837z.mo104015a()) != 0;
    }

    /* renamed from: l0 */
    public C34836y m104210l0(EnumC34837z enumC34837z) {
        int iMo104015a = this.f132522s | enumC34837z.mo104015a();
        return iMo104015a == this.f132522s ? this : new C34836y(this, this.f158087d, iMo104015a, this.f132523t, this.f132524u, this.f132525v, this.f132526w);
    }

    /* renamed from: m0 */
    public C34836y m104211m0(DateFormat dateFormat) {
        C34836y c34836y = (C34836y) super.m122029Y(dateFormat);
        return dateFormat == null ? c34836y.m104210l0(EnumC34837z.WRITE_DATES_AS_TIMESTAMPS) : c34836y.m104213o0(EnumC34837z.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override // kj3.AbstractC40608n
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C34836y mo103914Z(AbstractC40604j abstractC40604j) {
        return abstractC40604j == this.f158096l ? this : new C34836y(this, abstractC40604j);
    }

    /* renamed from: o0 */
    public C34836y m104213o0(EnumC34837z enumC34837z) {
        int i14 = this.f132522s & (~enumC34837z.mo104015a());
        return i14 == this.f132522s ? this : new C34836y(this, this.f158087d, i14, this.f132523t, this.f132524u, this.f132525v, this.f132526w);
    }

    public C34836y(C34836y c34836y, long j14, int i14, int i15, int i16, int i17, int i18) {
        super(c34836y, j14);
        this.f132522s = i14;
        c34836y.getClass();
        this.f132521r = c34836y.f132521r;
        this.f132523t = i15;
        this.f132524u = i16;
        this.f132525v = i17;
        this.f132526w = i18;
    }

    public C34836y(C34836y c34836y, C40595a c40595a) {
        super(c34836y, c40595a);
        this.f132522s = c34836y.f132522s;
        this.f132521r = c34836y.f132521r;
        this.f132523t = c34836y.f132523t;
        this.f132524u = c34836y.f132524u;
        this.f132525v = c34836y.f132525v;
        this.f132526w = c34836y.f132526w;
    }

    public C34836y(C34836y c34836y, AbstractC40604j abstractC40604j) {
        super(c34836y, abstractC40604j);
        this.f132522s = c34836y.f132522s;
        this.f132521r = c34836y.f132521r;
        this.f132523t = c34836y.f132523t;
        this.f132524u = c34836y.f132524u;
        this.f132525v = c34836y.f132525v;
        this.f132526w = c34836y.f132526w;
    }
}
