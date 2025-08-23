package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Application_Organization.java */
/* renamed from: qn3.j */
/* loaded from: classes10.dex */
public final class C62701j extends AbstractC62696f0.e.a.b {

    /* renamed from: a */
    public final String f249902a;

    @Override // qn3.AbstractC62696f0.e.a.b
    @NonNull
    /* renamed from: a */
    public String mo195219a() {
        return this.f249902a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.a.b) {
            return this.f249902a.equals(((AbstractC62696f0.e.a.b) obj).mo195219a());
        }
        return false;
    }

    public int hashCode() {
        return this.f249902a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f249902a + "}";
    }
}
