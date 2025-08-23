package p171d7;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import mm3.C52594c;

/* compiled from: WebvttCssStyle.java */
/* renamed from: d7.c */
/* loaded from: classes12.dex */
public final class C21298c {

    /* renamed from: f */
    public int f73424f;

    /* renamed from: h */
    public int f73426h;

    /* renamed from: o */
    public float f73433o;

    /* renamed from: a */
    public String f73419a = "";

    /* renamed from: b */
    public String f73420b = "";

    /* renamed from: c */
    public Set<String> f73421c = Collections.EMPTY_SET;

    /* renamed from: d */
    public String f73422d = "";

    /* renamed from: e */
    public String f73423e = null;

    /* renamed from: g */
    public boolean f73425g = false;

    /* renamed from: i */
    public boolean f73427i = false;

    /* renamed from: j */
    public int f73428j = -1;

    /* renamed from: k */
    public int f73429k = -1;

    /* renamed from: l */
    public int f73430l = -1;

    /* renamed from: m */
    public int f73431m = -1;

    /* renamed from: n */
    public int f73432n = -1;

    /* renamed from: p */
    public int f73434p = -1;

    /* renamed from: q */
    public boolean f73435q = false;

    /* renamed from: B */
    public static int m62541B(int i14, String str, String str2, int i15) {
        if (str.isEmpty() || i14 == -1) {
            return i14;
        }
        if (str.equals(str2)) {
            return i14 + i15;
        }
        return -1;
    }

    /* renamed from: A */
    public C21298c m62542A(boolean z14) {
        this.f73429k = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public int m62543a() {
        if (this.f73427i) {
            return this.f73426h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: b */
    public boolean m62544b() {
        return this.f73435q;
    }

    /* renamed from: c */
    public int m62545c() {
        if (this.f73425g) {
            return this.f73424f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: d */
    public String m62546d() {
        return this.f73423e;
    }

    /* renamed from: e */
    public float m62547e() {
        return this.f73433o;
    }

    /* renamed from: f */
    public int m62548f() {
        return this.f73432n;
    }

    /* renamed from: g */
    public int m62549g() {
        return this.f73434p;
    }

    /* renamed from: h */
    public int m62550h(String str, String str2, Set<String> set, String str3) {
        if (this.f73419a.isEmpty() && this.f73420b.isEmpty() && this.f73421c.isEmpty() && this.f73422d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM62541B = m62541B(m62541B(m62541B(0, this.f73419a, str, 1073741824), this.f73420b, str2, 2), this.f73422d, str3, 4);
        if (iM62541B == -1 || !set.containsAll(this.f73421c)) {
            return 0;
        }
        return iM62541B + (this.f73421c.size() * 4);
    }

    /* renamed from: i */
    public int m62551i() {
        int i14 = this.f73430l;
        if (i14 == -1 && this.f73431m == -1) {
            return -1;
        }
        return (i14 == 1 ? 1 : 0) | (this.f73431m == 1 ? 2 : 0);
    }

    /* renamed from: j */
    public boolean m62552j() {
        return this.f73427i;
    }

    /* renamed from: k */
    public boolean m62553k() {
        return this.f73425g;
    }

    /* renamed from: l */
    public boolean m62554l() {
        return this.f73428j == 1;
    }

    /* renamed from: m */
    public boolean m62555m() {
        return this.f73429k == 1;
    }

    /* renamed from: n */
    public C21298c m62556n(int i14) {
        this.f73426h = i14;
        this.f73427i = true;
        return this;
    }

    /* renamed from: o */
    public C21298c m62557o(boolean z14) {
        this.f73430l = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: p */
    public C21298c m62558p(boolean z14) {
        this.f73435q = z14;
        return this;
    }

    /* renamed from: q */
    public C21298c m62559q(int i14) {
        this.f73424f = i14;
        this.f73425g = true;
        return this;
    }

    /* renamed from: r */
    public C21298c m62560r(String str) {
        this.f73423e = str == null ? null : C52594c.m165221e(str);
        return this;
    }

    /* renamed from: s */
    public C21298c m62561s(float f14) {
        this.f73433o = f14;
        return this;
    }

    /* renamed from: t */
    public C21298c m62562t(int i14) {
        this.f73432n = i14;
        return this;
    }

    /* renamed from: u */
    public C21298c m62563u(boolean z14) {
        this.f73431m = z14 ? 1 : 0;
        return this;
    }

    /* renamed from: v */
    public C21298c m62564v(int i14) {
        this.f73434p = i14;
        return this;
    }

    /* renamed from: w */
    public void m62565w(String[] strArr) {
        this.f73421c = new HashSet(Arrays.asList(strArr));
    }

    /* renamed from: x */
    public void m62566x(String str) {
        this.f73419a = str;
    }

    /* renamed from: y */
    public void m62567y(String str) {
        this.f73420b = str;
    }

    /* renamed from: z */
    public void m62568z(String str) {
        this.f73422d = str;
    }
}
