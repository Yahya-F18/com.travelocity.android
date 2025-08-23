package dp3;

/* compiled from: AutoValue_LibraryVersion.java */
/* renamed from: dp3.a */
/* loaded from: classes10.dex */
public final class C22888a extends AbstractC22893f {

    /* renamed from: a */
    public final String f79254a;

    /* renamed from: b */
    public final String f79255b;

    public C22888a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f79254a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f79255b = str2;
    }

    @Override // dp3.AbstractC22893f
    /* renamed from: b */
    public String mo67050b() {
        return this.f79254a;
    }

    @Override // dp3.AbstractC22893f
    /* renamed from: c */
    public String mo67051c() {
        return this.f79255b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC22893f) {
            AbstractC22893f abstractC22893f = (AbstractC22893f) obj;
            if (this.f79254a.equals(abstractC22893f.mo67050b()) && this.f79255b.equals(abstractC22893f.mo67051c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f79255b.hashCode() ^ ((this.f79254a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f79254a + ", version=" + this.f79255b + "}";
    }
}
