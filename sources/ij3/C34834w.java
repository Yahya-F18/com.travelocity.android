package ij3;

import ak3.C1263h;
import bj3.InterfaceC6662m;
import ej3.C24970k;
import hj3.C32263g;
import java.io.Serializable;
import kj3.AbstractC40607m;

/* compiled from: PropertyName.java */
/* renamed from: ij3.w */
/* loaded from: classes10.dex */
public class C34834w implements Serializable {

    /* renamed from: g */
    public static final C34834w f132506g = new C34834w("", null);

    /* renamed from: h */
    public static final C34834w f132507h = new C34834w(new String(""), null);
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final String f132508d;

    /* renamed from: e */
    public final String f132509e;

    /* renamed from: f */
    public InterfaceC6662m f132510f;

    public C34834w(String str) {
        this(str, null);
    }

    /* renamed from: a */
    public static C34834w m104186a(String str) {
        return (str == null || str.isEmpty()) ? f132506g : new C34834w(C32263g.f121279e.m95555a(str), null);
    }

    /* renamed from: b */
    public static C34834w m104187b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return (str2 == null && str.isEmpty()) ? f132506g : new C34834w(C32263g.f121279e.m95555a(str), str2);
    }

    /* renamed from: c */
    public String m104188c() {
        return this.f132508d;
    }

    /* renamed from: d */
    public boolean m104189d() {
        return this.f132509e != null;
    }

    /* renamed from: e */
    public boolean m104190e() {
        return !this.f132508d.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C34834w c34834w = (C34834w) obj;
        String str = this.f132508d;
        if (str == null) {
            if (c34834w.f132508d != null) {
                return false;
            }
        } else if (!str.equals(c34834w.f132508d)) {
            return false;
        }
        String str2 = this.f132509e;
        return str2 == null ? c34834w.f132509e == null : str2.equals(c34834w.f132509e);
    }

    /* renamed from: f */
    public boolean m104191f(String str) {
        return this.f132508d.equals(str);
    }

    /* renamed from: g */
    public C34834w m104192g() {
        String strM95555a;
        return (this.f132508d.isEmpty() || (strM95555a = C32263g.f121279e.m95555a(this.f132508d)) == this.f132508d) ? this : new C34834w(strM95555a, this.f132509e);
    }

    /* renamed from: h */
    public boolean m104193h() {
        return this.f132509e == null && this.f132508d.isEmpty();
    }

    public int hashCode() {
        String str = this.f132509e;
        if (str == null) {
            return this.f132508d.hashCode();
        }
        return this.f132508d.hashCode() ^ str.hashCode();
    }

    /* renamed from: i */
    public InterfaceC6662m m104194i(AbstractC40607m<?> abstractC40607m) {
        InterfaceC6662m interfaceC6662m = this.f132510f;
        if (interfaceC6662m != null) {
            return interfaceC6662m;
        }
        InterfaceC6662m c24970k = abstractC40607m == null ? new C24970k(this.f132508d) : abstractC40607m.m121994d(this.f132508d);
        this.f132510f = c24970k;
        return c24970k;
    }

    /* renamed from: j */
    public C34834w m104195j(String str) {
        if (str == null) {
            str = "";
        }
        return str.equals(this.f132508d) ? this : new C34834w(str, this.f132509e);
    }

    public Object readResolve() {
        if (this.f132509e != null) {
            return this;
        }
        String str = this.f132508d;
        return (str == null || "".equals(str)) ? f132506g : this;
    }

    public String toString() {
        if (this.f132509e == null) {
            return this.f132508d;
        }
        return "{" + this.f132509e + "}" + this.f132508d;
    }

    public C34834w(String str, String str2) {
        this.f132508d = C1263h.m3879Z(str);
        this.f132509e = str2;
    }
}
