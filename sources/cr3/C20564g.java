package cr3;

import dr3.C23051j;

/* compiled from: Challenge.java */
/* renamed from: cr3.g */
/* loaded from: classes11.dex */
public final class C20564g {

    /* renamed from: a */
    public final String f70688a;

    /* renamed from: b */
    public final String f70689b;

    public C20564g(String str, String str2) {
        this.f70688a = str;
        this.f70689b = str2;
    }

    /* renamed from: a */
    public String m60120a() {
        return this.f70689b;
    }

    /* renamed from: b */
    public String m60121b() {
        return this.f70688a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20564g)) {
            return false;
        }
        C20564g c20564g = (C20564g) obj;
        return C23051j.m67553h(this.f70688a, c20564g.f70688a) && C23051j.m67553h(this.f70689b, c20564g.f70689b);
    }

    public int hashCode() {
        String str = this.f70689b;
        int iHashCode = (899 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f70688a;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return this.f70688a + " realm=\"" + this.f70689b + "\"";
    }
}
