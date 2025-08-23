package nn3;

import androidx.annotation.NonNull;
import nn3.InterfaceC55705l0;

/* compiled from: AutoValue_InstallIdProvider_InstallIds.java */
/* renamed from: nn3.c */
/* loaded from: classes10.dex */
public final class C55685c extends InterfaceC55705l0.a {

    /* renamed from: a */
    public final String f220733a;

    /* renamed from: b */
    public final String f220734b;

    /* renamed from: c */
    public final String f220735c;

    public C55685c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f220733a = str;
        this.f220734b = str2;
        this.f220735c = str3;
    }

    @Override // nn3.InterfaceC55705l0.a
    @NonNull
    /* renamed from: c */
    public String mo173682c() {
        return this.f220733a;
    }

    @Override // nn3.InterfaceC55705l0.a
    /* renamed from: d */
    public String mo173683d() {
        return this.f220735c;
    }

    @Override // nn3.InterfaceC55705l0.a
    /* renamed from: e */
    public String mo173684e() {
        return this.f220734b;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC55705l0.a) {
            InterfaceC55705l0.a aVar = (InterfaceC55705l0.a) obj;
            if (this.f220733a.equals(aVar.mo173682c()) && ((str = this.f220734b) != null ? str.equals(aVar.mo173684e()) : aVar.mo173684e() == null) && ((str2 = this.f220735c) != null ? str2.equals(aVar.mo173683d()) : aVar.mo173683d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f220733a.hashCode() ^ 1000003) * 1000003;
        String str = this.f220734b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f220735c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f220733a + ", firebaseInstallationId=" + this.f220734b + ", firebaseAuthenticationToken=" + this.f220735c + "}";
    }
}
