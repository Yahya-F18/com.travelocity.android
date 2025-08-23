package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
/* renamed from: qn3.v */
/* loaded from: classes10.dex */
public final class C62713v extends AbstractC62696f0.e.d.AbstractC90082d {

    /* renamed from: a */
    public final String f250027a;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
    /* renamed from: qn3.v$b */
    public static final class b extends AbstractC62696f0.e.d.AbstractC90082d.a {

        /* renamed from: a */
        public String f250028a;

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90082d.a
        /* renamed from: a */
        public AbstractC62696f0.e.d.AbstractC90082d mo195376a() {
            String str = this.f250028a;
            if (str != null) {
                return new C62713v(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90082d.a
        /* renamed from: b */
        public AbstractC62696f0.e.d.AbstractC90082d.a mo195377b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f250028a = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.AbstractC90082d
    @NonNull
    /* renamed from: b */
    public String mo195375b() {
        return this.f250027a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.AbstractC90082d) {
            return this.f250027a.equals(((AbstractC62696f0.e.d.AbstractC90082d) obj).mo195375b());
        }
        return false;
    }

    public int hashCode() {
        return this.f250027a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f250027a + "}";
    }

    public C62713v(String str) {
        this.f250027a = str;
    }
}
