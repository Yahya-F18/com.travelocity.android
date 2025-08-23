package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
/* renamed from: qn3.e */
/* loaded from: classes10.dex */
public final class C62693e extends AbstractC62696f0.c {

    /* renamed from: a */
    public final String f249847a;

    /* renamed from: b */
    public final String f249848b;

    /* compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
    /* renamed from: qn3.e$b */
    public static final class b extends AbstractC62696f0.c.a {

        /* renamed from: a */
        public String f249849a;

        /* renamed from: b */
        public String f249850b;

        @Override // qn3.AbstractC62696f0.c.a
        /* renamed from: a */
        public AbstractC62696f0.c mo195156a() {
            String str;
            String str2 = this.f249849a;
            if (str2 != null && (str = this.f249850b) != null) {
                return new C62693e(str2, str);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249849a == null) {
                sb4.append(" key");
            }
            if (this.f249850b == null) {
                sb4.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.c.a
        /* renamed from: b */
        public AbstractC62696f0.c.a mo195157b(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f249849a = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.c.a
        /* renamed from: c */
        public AbstractC62696f0.c.a mo195158c(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f249850b = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.c
    @NonNull
    /* renamed from: b */
    public String mo195154b() {
        return this.f249847a;
    }

    @Override // qn3.AbstractC62696f0.c
    @NonNull
    /* renamed from: c */
    public String mo195155c() {
        return this.f249848b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.c) {
            AbstractC62696f0.c cVar = (AbstractC62696f0.c) obj;
            if (this.f249847a.equals(cVar.mo195154b()) && this.f249848b.equals(cVar.mo195155c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f249848b.hashCode() ^ ((this.f249847a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f249847a + ", value=" + this.f249848b + "}";
    }

    public C62693e(String str, String str2) {
        this.f249847a = str;
        this.f249848b = str2;
    }
}
