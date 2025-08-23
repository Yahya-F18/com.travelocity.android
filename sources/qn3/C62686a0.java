package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_User.java */
/* renamed from: qn3.a0 */
/* loaded from: classes10.dex */
public final class C62686a0 extends AbstractC62696f0.e.f {

    /* renamed from: a */
    public final String f249777a;

    /* compiled from: AutoValue_CrashlyticsReport_Session_User.java */
    /* renamed from: qn3.a0$b */
    public static final class b extends AbstractC62696f0.e.f.a {

        /* renamed from: a */
        public String f249778a;

        @Override // qn3.AbstractC62696f0.e.f.a
        /* renamed from: a */
        public AbstractC62696f0.e.f mo195082a() {
            String str = this.f249778a;
            if (str != null) {
                return new C62686a0(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // qn3.AbstractC62696f0.e.f.a
        /* renamed from: b */
        public AbstractC62696f0.e.f.a mo195083b(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f249778a = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.f
    @NonNull
    /* renamed from: b */
    public String mo195081b() {
        return this.f249777a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.f) {
            return this.f249777a.equals(((AbstractC62696f0.e.f) obj).mo195081b());
        }
        return false;
    }

    public int hashCode() {
        return this.f249777a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f249777a + "}";
    }

    public C62686a0(String str) {
        this.f249777a = str;
    }
}
