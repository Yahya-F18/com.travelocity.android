package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* renamed from: qn3.f */
/* loaded from: classes10.dex */
public final class C62695f extends AbstractC62696f0.d {

    /* renamed from: a */
    public final List<AbstractC62696f0.d.b> f249854a;

    /* renamed from: b */
    public final String f249855b;

    /* compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
    /* renamed from: qn3.f$b */
    public static final class b extends AbstractC62696f0.d.a {

        /* renamed from: a */
        public List<AbstractC62696f0.d.b> f249856a;

        /* renamed from: b */
        public String f249857b;

        @Override // qn3.AbstractC62696f0.d.a
        /* renamed from: a */
        public AbstractC62696f0.d mo195164a() {
            List<AbstractC62696f0.d.b> list = this.f249856a;
            if (list != null) {
                return new C62695f(list, this.f249857b);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // qn3.AbstractC62696f0.d.a
        /* renamed from: b */
        public AbstractC62696f0.d.a mo195165b(List<AbstractC62696f0.d.b> list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f249856a = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.d.a
        /* renamed from: c */
        public AbstractC62696f0.d.a mo195166c(String str) {
            this.f249857b = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.d
    @NonNull
    /* renamed from: b */
    public List<AbstractC62696f0.d.b> mo195162b() {
        return this.f249854a;
    }

    @Override // qn3.AbstractC62696f0.d
    /* renamed from: c */
    public String mo195163c() {
        return this.f249855b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.d) {
            AbstractC62696f0.d dVar = (AbstractC62696f0.d) obj;
            if (this.f249854a.equals(dVar.mo195162b()) && ((str = this.f249855b) != null ? str.equals(dVar.mo195163c()) : dVar.mo195163c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f249854a.hashCode() ^ 1000003) * 1000003;
        String str = this.f249855b;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "FilesPayload{files=" + this.f249854a + ", orgId=" + this.f249855b + "}";
    }

    public C62695f(List<AbstractC62696f0.d.b> list, String str) {
        this.f249854a = list;
        this.f249855b = str;
    }
}
