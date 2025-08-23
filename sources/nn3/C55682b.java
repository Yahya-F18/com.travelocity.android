package nn3;

import java.io.File;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReportWithSessionId.java */
/* renamed from: nn3.b */
/* loaded from: classes10.dex */
public final class C55682b extends AbstractC55686c0 {

    /* renamed from: a */
    public final AbstractC62696f0 f220721a;

    /* renamed from: b */
    public final String f220722b;

    /* renamed from: c */
    public final File f220723c;

    public C55682b(AbstractC62696f0 abstractC62696f0, String str, File file) {
        if (abstractC62696f0 == null) {
            throw new NullPointerException("Null report");
        }
        this.f220721a = abstractC62696f0;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f220722b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f220723c = file;
    }

    @Override // nn3.AbstractC55686c0
    /* renamed from: b */
    public AbstractC62696f0 mo173652b() {
        return this.f220721a;
    }

    @Override // nn3.AbstractC55686c0
    /* renamed from: c */
    public File mo173653c() {
        return this.f220723c;
    }

    @Override // nn3.AbstractC55686c0
    /* renamed from: d */
    public String mo173654d() {
        return this.f220722b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC55686c0) {
            AbstractC55686c0 abstractC55686c0 = (AbstractC55686c0) obj;
            if (this.f220721a.equals(abstractC55686c0.mo173652b()) && this.f220722b.equals(abstractC55686c0.mo173654d()) && this.f220723c.equals(abstractC55686c0.mo173653c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f220723c.hashCode() ^ ((((this.f220721a.hashCode() ^ 1000003) * 1000003) ^ this.f220722b.hashCode()) * 1000003);
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f220721a + ", sessionId=" + this.f220722b + ", reportFile=" + this.f220723c + "}";
    }
}
