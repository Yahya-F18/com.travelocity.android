package lx3;

import java.util.regex.Pattern;

/* compiled from: Protocol.java */
/* renamed from: lx3.b */
/* loaded from: classes11.dex */
public class C45592b implements InterfaceC45591a {

    /* renamed from: b */
    public static final Pattern f183100b = Pattern.compile(" ");

    /* renamed from: c */
    public static final Pattern f183101c = Pattern.compile(",");

    /* renamed from: a */
    public final String f183102a;

    public C45592b(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        this.f183102a = str;
    }

    @Override // lx3.InterfaceC45591a
    /* renamed from: a */
    public InterfaceC45591a mo143554a() {
        return new C45592b(mo143556c());
    }

    @Override // lx3.InterfaceC45591a
    /* renamed from: b */
    public boolean mo143555b(String str) {
        if ("".equals(this.f183102a)) {
            return true;
        }
        for (String str2 : f183101c.split(f183100b.matcher(str).replaceAll(""))) {
            if (this.f183102a.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // lx3.InterfaceC45591a
    /* renamed from: c */
    public String mo143556c() {
        return this.f183102a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f183102a.equals(((C45592b) obj).f183102a);
    }

    public int hashCode() {
        return this.f183102a.hashCode();
    }

    @Override // lx3.InterfaceC45591a
    public String toString() {
        return mo143556c();
    }
}
