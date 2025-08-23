package ba;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: KeyPath.java */
/* renamed from: ba.e */
/* loaded from: classes12.dex */
public class C6262e {

    /* renamed from: c */
    public static final C6262e f32562c = new C6262e("COMPOSITION");

    /* renamed from: a */
    public final List<String> f32563a;

    /* renamed from: b */
    public InterfaceC6263f f32564b;

    public C6262e(String... strArr) {
        this.f32563a = Arrays.asList(strArr);
    }

    /* renamed from: a */
    public C6262e m27525a(String str) {
        C6262e c6262e = new C6262e(this);
        c6262e.f32563a.add(str);
        return c6262e;
    }

    /* renamed from: b */
    public final boolean m27526b() {
        return this.f32563a.get(r1.size() - 1).equals("**");
    }

    /* renamed from: c */
    public boolean m27527c(String str, int i14) {
        if (i14 >= this.f32563a.size()) {
            return false;
        }
        boolean z14 = i14 == this.f32563a.size() - 1;
        String str2 = this.f32563a.get(i14);
        if (!str2.equals("**")) {
            return (z14 || (i14 == this.f32563a.size() + (-2) && m27526b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z14 && this.f32563a.get(i14 + 1).equals(str)) {
            return i14 == this.f32563a.size() + (-2) || (i14 == this.f32563a.size() + (-3) && m27526b());
        }
        if (z14) {
            return true;
        }
        int i15 = i14 + 1;
        if (i15 < this.f32563a.size() - 1) {
            return false;
        }
        return this.f32563a.get(i15).equals(str);
    }

    /* renamed from: d */
    public InterfaceC6263f m27528d() {
        return this.f32564b;
    }

    /* renamed from: e */
    public int m27529e(String str, int i14) {
        if (m27530f(str)) {
            return 0;
        }
        if (this.f32563a.get(i14).equals("**")) {
            return (i14 != this.f32563a.size() - 1 && this.f32563a.get(i14 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C6262e c6262e = (C6262e) obj;
            if (!this.f32563a.equals(c6262e.f32563a)) {
                return false;
            }
            InterfaceC6263f interfaceC6263f = this.f32564b;
            if (interfaceC6263f != null) {
                return interfaceC6263f.equals(c6262e.f32564b);
            }
            if (c6262e.f32564b == null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m27530f(String str) {
        return "__container".equals(str);
    }

    /* renamed from: g */
    public boolean m27531g(String str, int i14) {
        if (m27530f(str)) {
            return true;
        }
        if (i14 >= this.f32563a.size()) {
            return false;
        }
        return this.f32563a.get(i14).equals(str) || this.f32563a.get(i14).equals("**") || this.f32563a.get(i14).equals("*");
    }

    /* renamed from: h */
    public boolean m27532h(String str, int i14) {
        return "__container".equals(str) || i14 < this.f32563a.size() - 1 || this.f32563a.get(i14).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f32563a.hashCode() * 31;
        InterfaceC6263f interfaceC6263f = this.f32564b;
        return iHashCode + (interfaceC6263f != null ? interfaceC6263f.hashCode() : 0);
    }

    /* renamed from: i */
    public C6262e m27533i(InterfaceC6263f interfaceC6263f) {
        C6262e c6262e = new C6262e(this);
        c6262e.f32564b = interfaceC6263f;
        return c6262e;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("KeyPath{keys=");
        sb4.append(this.f32563a);
        sb4.append(",resolved=");
        sb4.append(this.f32564b != null);
        sb4.append('}');
        return sb4.toString();
    }

    public C6262e(C6262e c6262e) {
        this.f32563a = new ArrayList(c6262e.f32563a);
        this.f32564b = c6262e.f32564b;
    }
}
