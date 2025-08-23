package qn3;

import kn3.C40947f;
import qn3.AbstractC62698g0;

/* compiled from: AutoValue_StaticSessionData_AppData.java */
/* renamed from: qn3.c0 */
/* loaded from: classes10.dex */
public final class C62690c0 extends AbstractC62698g0.a {

    /* renamed from: a */
    public final String f249826a;

    /* renamed from: b */
    public final String f249827b;

    /* renamed from: c */
    public final String f249828c;

    /* renamed from: d */
    public final String f249829d;

    /* renamed from: e */
    public final int f249830e;

    /* renamed from: f */
    public final C40947f f249831f;

    public C62690c0(String str, String str2, String str3, String str4, int i14, C40947f c40947f) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f249826a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f249827b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f249828c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f249829d = str4;
        this.f249830e = i14;
        if (c40947f == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f249831f = c40947f;
    }

    @Override // qn3.AbstractC62698g0.a
    /* renamed from: a */
    public String mo195132a() {
        return this.f249826a;
    }

    @Override // qn3.AbstractC62698g0.a
    /* renamed from: c */
    public int mo195133c() {
        return this.f249830e;
    }

    @Override // qn3.AbstractC62698g0.a
    /* renamed from: d */
    public C40947f mo195134d() {
        return this.f249831f;
    }

    @Override // qn3.AbstractC62698g0.a
    /* renamed from: e */
    public String mo195135e() {
        return this.f249829d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62698g0.a) {
            AbstractC62698g0.a aVar = (AbstractC62698g0.a) obj;
            if (this.f249826a.equals(aVar.mo195132a()) && this.f249827b.equals(aVar.mo195136f()) && this.f249828c.equals(aVar.mo195137g()) && this.f249829d.equals(aVar.mo195135e()) && this.f249830e == aVar.mo195133c() && this.f249831f.equals(aVar.mo195134d())) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62698g0.a
    /* renamed from: f */
    public String mo195136f() {
        return this.f249827b;
    }

    @Override // qn3.AbstractC62698g0.a
    /* renamed from: g */
    public String mo195137g() {
        return this.f249828c;
    }

    public int hashCode() {
        return this.f249831f.hashCode() ^ ((((((((((this.f249826a.hashCode() ^ 1000003) * 1000003) ^ this.f249827b.hashCode()) * 1000003) ^ this.f249828c.hashCode()) * 1000003) ^ this.f249829d.hashCode()) * 1000003) ^ this.f249830e) * 1000003);
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f249826a + ", versionCode=" + this.f249827b + ", versionName=" + this.f249828c + ", installUuid=" + this.f249829d + ", deliveryMechanism=" + this.f249830e + ", developmentPlatformProvider=" + this.f249831f + "}";
    }
}
