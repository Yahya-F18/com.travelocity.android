package ej3;

import bj3.EnumC6653d;
import hj3.C32257a;
import hj3.C32271o;

/* compiled from: IOContext.java */
/* renamed from: ej3.e */
/* loaded from: classes9.dex */
public class C24964e {

    /* renamed from: a */
    public final C24963d f89799a;

    /* renamed from: b */
    @Deprecated
    public final Object f89800b;

    /* renamed from: c */
    public EnumC6653d f89801c;

    /* renamed from: d */
    public final boolean f89802d;

    /* renamed from: e */
    public final C32257a f89803e;

    /* renamed from: f */
    public byte[] f89804f;

    /* renamed from: g */
    public byte[] f89805g;

    /* renamed from: h */
    public byte[] f89806h;

    /* renamed from: i */
    public char[] f89807i;

    /* renamed from: j */
    public char[] f89808j;

    /* renamed from: k */
    public char[] f89809k;

    public C24964e(C32257a c32257a, C24963d c24963d, boolean z14) {
        this.f89803e = c32257a;
        this.f89799a = c24963d;
        this.f89800b = c24963d.m74158m();
        this.f89802d = z14;
    }

    /* renamed from: a */
    public final void m74161a(Object obj) {
        if (obj != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
    }

    /* renamed from: b */
    public final void m74162b(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw m74182v();
        }
    }

    /* renamed from: c */
    public final void m74163c(char[] cArr, char[] cArr2) {
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw m74182v();
        }
    }

    /* renamed from: d */
    public byte[] m74164d() {
        m74161a(this.f89806h);
        byte[] bArrM95527a = this.f89803e.m95527a(3);
        this.f89806h = bArrM95527a;
        return bArrM95527a;
    }

    /* renamed from: e */
    public char[] m74165e() {
        m74161a(this.f89808j);
        char[] cArrM95529c = this.f89803e.m95529c(1);
        this.f89808j = cArrM95529c;
        return cArrM95529c;
    }

    /* renamed from: f */
    public char[] m74166f(int i14) {
        m74161a(this.f89809k);
        char[] cArrM95530d = this.f89803e.m95530d(3, i14);
        this.f89809k = cArrM95530d;
        return cArrM95530d;
    }

    /* renamed from: g */
    public byte[] m74167g() {
        m74161a(this.f89804f);
        byte[] bArrM95527a = this.f89803e.m95527a(0);
        this.f89804f = bArrM95527a;
        return bArrM95527a;
    }

    /* renamed from: h */
    public char[] m74168h() {
        m74161a(this.f89807i);
        char[] cArrM95529c = this.f89803e.m95529c(0);
        this.f89807i = cArrM95529c;
        return cArrM95529c;
    }

    /* renamed from: i */
    public char[] m74169i(int i14) {
        m74161a(this.f89807i);
        char[] cArrM95530d = this.f89803e.m95530d(0, i14);
        this.f89807i = cArrM95530d;
        return cArrM95530d;
    }

    /* renamed from: j */
    public byte[] m74170j() {
        m74161a(this.f89805g);
        byte[] bArrM95527a = this.f89803e.m95527a(1);
        this.f89805g = bArrM95527a;
        return bArrM95527a;
    }

    /* renamed from: k */
    public C32271o m74171k() {
        return new C32271o(this.f89803e);
    }

    /* renamed from: l */
    public C24963d m74172l() {
        return this.f89799a;
    }

    /* renamed from: m */
    public EnumC6653d m74173m() {
        return this.f89801c;
    }

    /* renamed from: n */
    public boolean m74174n() {
        return this.f89802d;
    }

    /* renamed from: o */
    public void m74175o(byte[] bArr) {
        if (bArr != null) {
            m74162b(bArr, this.f89806h);
            this.f89806h = null;
            this.f89803e.m95535i(3, bArr);
        }
    }

    /* renamed from: p */
    public void m74176p(char[] cArr) {
        if (cArr != null) {
            m74163c(cArr, this.f89808j);
            this.f89808j = null;
            this.f89803e.m95536j(1, cArr);
        }
    }

    /* renamed from: q */
    public void m74177q(char[] cArr) {
        if (cArr != null) {
            m74163c(cArr, this.f89809k);
            this.f89809k = null;
            this.f89803e.m95536j(3, cArr);
        }
    }

    /* renamed from: r */
    public void m74178r(byte[] bArr) {
        if (bArr != null) {
            m74162b(bArr, this.f89804f);
            this.f89804f = null;
            this.f89803e.m95535i(0, bArr);
        }
    }

    /* renamed from: s */
    public void m74179s(char[] cArr) {
        if (cArr != null) {
            m74163c(cArr, this.f89807i);
            this.f89807i = null;
            this.f89803e.m95536j(0, cArr);
        }
    }

    /* renamed from: t */
    public void m74180t(byte[] bArr) {
        if (bArr != null) {
            m74162b(bArr, this.f89805g);
            this.f89805g = null;
            this.f89803e.m95535i(1, bArr);
        }
    }

    /* renamed from: u */
    public void m74181u(EnumC6653d enumC6653d) {
        this.f89801c = enumC6653d;
    }

    /* renamed from: v */
    public final IllegalArgumentException m74182v() {
        return new IllegalArgumentException("Trying to release buffer smaller than original");
    }
}
