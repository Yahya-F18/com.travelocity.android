package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
/* renamed from: qn3.x */
/* loaded from: classes10.dex */
public final class C62715x extends AbstractC62696f0.e.d.AbstractC90083e.b {

    /* renamed from: a */
    public final String f250038a;

    /* renamed from: b */
    public final String f250039b;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
    /* renamed from: qn3.x$b */
    public static final class b extends AbstractC62696f0.e.d.AbstractC90083e.b.a {

        /* renamed from: a */
        public String f250040a;

        /* renamed from: b */
        public String f250041b;

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.b.a
        /* renamed from: a */
        public AbstractC62696f0.e.d.AbstractC90083e.b mo195391a() {
            String str;
            String str2 = this.f250040a;
            if (str2 != null && (str = this.f250041b) != null) {
                return new C62715x(str2, str);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f250040a == null) {
                sb4.append(" rolloutId");
            }
            if (this.f250041b == null) {
                sb4.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.b.a
        /* renamed from: b */
        public AbstractC62696f0.e.d.AbstractC90083e.b.a mo195392b(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f250040a = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.b.a
        /* renamed from: c */
        public AbstractC62696f0.e.d.AbstractC90083e.b.a mo195393c(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f250041b = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.b
    @NonNull
    /* renamed from: b */
    public String mo195389b() {
        return this.f250038a;
    }

    @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.b
    @NonNull
    /* renamed from: c */
    public String mo195390c() {
        return this.f250039b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.AbstractC90083e.b) {
            AbstractC62696f0.e.d.AbstractC90083e.b bVar = (AbstractC62696f0.e.d.AbstractC90083e.b) obj;
            if (this.f250038a.equals(bVar.mo195389b()) && this.f250039b.equals(bVar.mo195390c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f250039b.hashCode() ^ ((this.f250038a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f250038a + ", variantId=" + this.f250039b + "}";
    }

    public C62715x(String str, String str2) {
        this.f250038a = str;
        this.f250039b = str2;
    }
}
