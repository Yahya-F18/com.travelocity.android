package qn3;

import qn3.AbstractC62698g0;

/* compiled from: AutoValue_StaticSessionData_OsData.java */
/* renamed from: qn3.e0 */
/* loaded from: classes10.dex */
public final class C62694e0 extends AbstractC62698g0.c {

    /* renamed from: a */
    public final String f249851a;

    /* renamed from: b */
    public final String f249852b;

    /* renamed from: c */
    public final boolean f249853c;

    public C62694e0(String str, String str2, boolean z14) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f249851a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f249852b = str2;
        this.f249853c = z14;
    }

    @Override // qn3.AbstractC62698g0.c
    /* renamed from: b */
    public boolean mo195159b() {
        return this.f249853c;
    }

    @Override // qn3.AbstractC62698g0.c
    /* renamed from: c */
    public String mo195160c() {
        return this.f249852b;
    }

    @Override // qn3.AbstractC62698g0.c
    /* renamed from: d */
    public String mo195161d() {
        return this.f249851a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62698g0.c) {
            AbstractC62698g0.c cVar = (AbstractC62698g0.c) obj;
            if (this.f249851a.equals(cVar.mo195161d()) && this.f249852b.equals(cVar.mo195160c()) && this.f249853c == cVar.mo195159b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f249853c ? 1231 : 1237) ^ ((((this.f249851a.hashCode() ^ 1000003) * 1000003) ^ this.f249852b.hashCode()) * 1000003);
    }

    public String toString() {
        return "OsData{osRelease=" + this.f249851a + ", osCodeName=" + this.f249852b + ", isRooted=" + this.f249853c + "}";
    }
}
