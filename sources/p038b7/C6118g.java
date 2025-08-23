package p038b7;

import android.text.Layout;

/* compiled from: TtmlStyle.java */
/* renamed from: b7.g */
/* loaded from: classes12.dex */
public final class C6118g {

    /* renamed from: a */
    public String f32018a;

    /* renamed from: b */
    public int f32019b;

    /* renamed from: c */
    public boolean f32020c;

    /* renamed from: d */
    public int f32021d;

    /* renamed from: e */
    public boolean f32022e;

    /* renamed from: k */
    public float f32028k;

    /* renamed from: l */
    public String f32029l;

    /* renamed from: o */
    public Layout.Alignment f32032o;

    /* renamed from: p */
    public Layout.Alignment f32033p;

    /* renamed from: r */
    public C6113b f32035r;

    /* renamed from: f */
    public int f32023f = -1;

    /* renamed from: g */
    public int f32024g = -1;

    /* renamed from: h */
    public int f32025h = -1;

    /* renamed from: i */
    public int f32026i = -1;

    /* renamed from: j */
    public int f32027j = -1;

    /* renamed from: m */
    public int f32030m = -1;

    /* renamed from: n */
    public int f32031n = -1;

    /* renamed from: q */
    public int f32034q = -1;

    /* renamed from: s */
    public float f32036s = Float.MAX_VALUE;

    /* renamed from: A */
    public C6118g m27151A(String str) {
        this.f32029l = str;
        return this;
    }

    /* renamed from: B */
    public C6118g m27152B(boolean z14) {
        this.f32026i = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: C */
    public C6118g m27153C(boolean z14) {
        this.f32023f = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: D */
    public C6118g m27154D(Layout.Alignment alignment) {
        this.f32033p = alignment;
        return this;
    }

    /* renamed from: E */
    public C6118g m27155E(int i14) {
        this.f32031n = i14;
        return this;
    }

    /* renamed from: F */
    public C6118g m27156F(int i14) {
        this.f32030m = i14;
        return this;
    }

    /* renamed from: G */
    public C6118g m27157G(float f14) {
        this.f32036s = f14;
        return this;
    }

    /* renamed from: H */
    public C6118g m27158H(Layout.Alignment alignment) {
        this.f32032o = alignment;
        return this;
    }

    /* renamed from: I */
    public C6118g m27159I(boolean z14) {
        this.f32034q = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: J */
    public C6118g m27160J(C6113b c6113b) {
        this.f32035r = c6113b;
        return this;
    }

    /* renamed from: K */
    public C6118g m27161K(boolean z14) {
        this.f32024g = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public C6118g m27162a(C6118g c6118g) {
        return m27179r(c6118g, true);
    }

    /* renamed from: b */
    public int m27163b() {
        if (this.f32022e) {
            return this.f32021d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: c */
    public int m27164c() {
        if (this.f32020c) {
            return this.f32019b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: d */
    public String m27165d() {
        return this.f32018a;
    }

    /* renamed from: e */
    public float m27166e() {
        return this.f32028k;
    }

    /* renamed from: f */
    public int m27167f() {
        return this.f32027j;
    }

    /* renamed from: g */
    public String m27168g() {
        return this.f32029l;
    }

    /* renamed from: h */
    public Layout.Alignment m27169h() {
        return this.f32033p;
    }

    /* renamed from: i */
    public int m27170i() {
        return this.f32031n;
    }

    /* renamed from: j */
    public int m27171j() {
        return this.f32030m;
    }

    /* renamed from: k */
    public float m27172k() {
        return this.f32036s;
    }

    /* renamed from: l */
    public int m27173l() {
        int i14 = this.f32025h;
        if (i14 == -1 && this.f32026i == -1) {
            return -1;
        }
        return (i14 == 1 ? 1 : 0) | (this.f32026i == 1 ? 2 : 0);
    }

    /* renamed from: m */
    public Layout.Alignment m27174m() {
        return this.f32032o;
    }

    /* renamed from: n */
    public boolean m27175n() {
        return this.f32034q == 1;
    }

    /* renamed from: o */
    public C6113b m27176o() {
        return this.f32035r;
    }

    /* renamed from: p */
    public boolean m27177p() {
        return this.f32022e;
    }

    /* renamed from: q */
    public boolean m27178q() {
        return this.f32020c;
    }

    /* renamed from: r */
    public final C6118g m27179r(C6118g c6118g, boolean z14) {
        int i14;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c6118g != null) {
            if (!this.f32020c && c6118g.f32020c) {
                m27184w(c6118g.f32019b);
            }
            if (this.f32025h == -1) {
                this.f32025h = c6118g.f32025h;
            }
            if (this.f32026i == -1) {
                this.f32026i = c6118g.f32026i;
            }
            if (this.f32018a == null && (str = c6118g.f32018a) != null) {
                this.f32018a = str;
            }
            if (this.f32023f == -1) {
                this.f32023f = c6118g.f32023f;
            }
            if (this.f32024g == -1) {
                this.f32024g = c6118g.f32024g;
            }
            if (this.f32031n == -1) {
                this.f32031n = c6118g.f32031n;
            }
            if (this.f32032o == null && (alignment2 = c6118g.f32032o) != null) {
                this.f32032o = alignment2;
            }
            if (this.f32033p == null && (alignment = c6118g.f32033p) != null) {
                this.f32033p = alignment;
            }
            if (this.f32034q == -1) {
                this.f32034q = c6118g.f32034q;
            }
            if (this.f32027j == -1) {
                this.f32027j = c6118g.f32027j;
                this.f32028k = c6118g.f32028k;
            }
            if (this.f32035r == null) {
                this.f32035r = c6118g.f32035r;
            }
            if (this.f32036s == Float.MAX_VALUE) {
                this.f32036s = c6118g.f32036s;
            }
            if (z14 && !this.f32022e && c6118g.f32022e) {
                m27182u(c6118g.f32021d);
            }
            if (z14 && this.f32030m == -1 && (i14 = c6118g.f32030m) != -1) {
                this.f32030m = i14;
            }
        }
        return this;
    }

    /* renamed from: s */
    public boolean m27180s() {
        return this.f32023f == 1;
    }

    /* renamed from: t */
    public boolean m27181t() {
        return this.f32024g == 1;
    }

    /* renamed from: u */
    public C6118g m27182u(int i14) {
        this.f32021d = i14;
        this.f32022e = true;
        return this;
    }

    /* renamed from: v */
    public C6118g m27183v(boolean z14) {
        this.f32025h = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: w */
    public C6118g m27184w(int i14) {
        this.f32019b = i14;
        this.f32020c = true;
        return this;
    }

    /* renamed from: x */
    public C6118g m27185x(String str) {
        this.f32018a = str;
        return this;
    }

    /* renamed from: y */
    public C6118g m27186y(float f14) {
        this.f32028k = f14;
        return this;
    }

    /* renamed from: z */
    public C6118g m27187z(int i14) {
        this.f32027j = i14;
        return this;
    }
}
