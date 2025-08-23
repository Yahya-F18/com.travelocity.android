package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
/* renamed from: qn3.d */
/* loaded from: classes10.dex */
public final class C62691d extends AbstractC62696f0.a.AbstractC90067a {

    /* renamed from: a */
    public final String f249832a;

    /* renamed from: b */
    public final String f249833b;

    /* renamed from: c */
    public final String f249834c;

    /* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
    /* renamed from: qn3.d$b */
    public static final class b extends AbstractC62696f0.a.AbstractC90067a.AbstractC90068a {

        /* renamed from: a */
        public String f249835a;

        /* renamed from: b */
        public String f249836b;

        /* renamed from: c */
        public String f249837c;

        @Override // qn3.AbstractC62696f0.a.AbstractC90067a.AbstractC90068a
        /* renamed from: a */
        public AbstractC62696f0.a.AbstractC90067a mo195141a() {
            String str;
            String str2;
            String str3 = this.f249835a;
            if (str3 != null && (str = this.f249836b) != null && (str2 = this.f249837c) != null) {
                return new C62691d(str3, str, str2);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249835a == null) {
                sb4.append(" arch");
            }
            if (this.f249836b == null) {
                sb4.append(" libraryName");
            }
            if (this.f249837c == null) {
                sb4.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.a.AbstractC90067a.AbstractC90068a
        /* renamed from: b */
        public AbstractC62696f0.a.AbstractC90067a.AbstractC90068a mo195142b(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f249835a = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.AbstractC90067a.AbstractC90068a
        /* renamed from: c */
        public AbstractC62696f0.a.AbstractC90067a.AbstractC90068a mo195143c(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f249837c = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.AbstractC90067a.AbstractC90068a
        /* renamed from: d */
        public AbstractC62696f0.a.AbstractC90067a.AbstractC90068a mo195144d(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f249836b = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.a.AbstractC90067a
    @NonNull
    /* renamed from: b */
    public String mo195138b() {
        return this.f249832a;
    }

    @Override // qn3.AbstractC62696f0.a.AbstractC90067a
    @NonNull
    /* renamed from: c */
    public String mo195139c() {
        return this.f249834c;
    }

    @Override // qn3.AbstractC62696f0.a.AbstractC90067a
    @NonNull
    /* renamed from: d */
    public String mo195140d() {
        return this.f249833b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.a.AbstractC90067a) {
            AbstractC62696f0.a.AbstractC90067a abstractC90067a = (AbstractC62696f0.a.AbstractC90067a) obj;
            if (this.f249832a.equals(abstractC90067a.mo195138b()) && this.f249833b.equals(abstractC90067a.mo195140d()) && this.f249834c.equals(abstractC90067a.mo195139c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f249834c.hashCode() ^ ((((this.f249832a.hashCode() ^ 1000003) * 1000003) ^ this.f249833b.hashCode()) * 1000003);
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f249832a + ", libraryName=" + this.f249833b + ", buildId=" + this.f249834c + "}";
    }

    public C62691d(String str, String str2, String str3) {
        this.f249832a = str;
        this.f249833b = str2;
        this.f249834c = str3;
    }
}
