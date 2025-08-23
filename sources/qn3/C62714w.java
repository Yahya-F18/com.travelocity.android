package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
/* renamed from: qn3.w */
/* loaded from: classes10.dex */
public final class C62714w extends AbstractC62696f0.e.d.AbstractC90083e {

    /* renamed from: a */
    public final AbstractC62696f0.e.d.AbstractC90083e.b f250029a;

    /* renamed from: b */
    public final String f250030b;

    /* renamed from: c */
    public final String f250031c;

    /* renamed from: d */
    public final long f250032d;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
    /* renamed from: qn3.w$b */
    public static final class b extends AbstractC62696f0.e.d.AbstractC90083e.a {

        /* renamed from: a */
        public AbstractC62696f0.e.d.AbstractC90083e.b f250033a;

        /* renamed from: b */
        public String f250034b;

        /* renamed from: c */
        public String f250035c;

        /* renamed from: d */
        public long f250036d;

        /* renamed from: e */
        public byte f250037e;

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.a
        /* renamed from: a */
        public AbstractC62696f0.e.d.AbstractC90083e mo195383a() {
            AbstractC62696f0.e.d.AbstractC90083e.b bVar;
            String str;
            String str2;
            if (this.f250037e == 1 && (bVar = this.f250033a) != null && (str = this.f250034b) != null && (str2 = this.f250035c) != null) {
                return new C62714w(bVar, str, str2, this.f250036d);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f250033a == null) {
                sb4.append(" rolloutVariant");
            }
            if (this.f250034b == null) {
                sb4.append(" parameterKey");
            }
            if (this.f250035c == null) {
                sb4.append(" parameterValue");
            }
            if ((this.f250037e & 1) == 0) {
                sb4.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.a
        /* renamed from: b */
        public AbstractC62696f0.e.d.AbstractC90083e.a mo195384b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f250034b = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.a
        /* renamed from: c */
        public AbstractC62696f0.e.d.AbstractC90083e.a mo195385c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f250035c = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.a
        /* renamed from: d */
        public AbstractC62696f0.e.d.AbstractC90083e.a mo195386d(AbstractC62696f0.e.d.AbstractC90083e.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f250033a = bVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e.a
        /* renamed from: e */
        public AbstractC62696f0.e.d.AbstractC90083e.a mo195387e(long j14) {
            this.f250036d = j14;
            this.f250037e = (byte) (this.f250037e | 1);
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e
    @NonNull
    /* renamed from: b */
    public String mo195379b() {
        return this.f250030b;
    }

    @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e
    @NonNull
    /* renamed from: c */
    public String mo195380c() {
        return this.f250031c;
    }

    @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e
    @NonNull
    /* renamed from: d */
    public AbstractC62696f0.e.d.AbstractC90083e.b mo195381d() {
        return this.f250029a;
    }

    @Override // qn3.AbstractC62696f0.e.d.AbstractC90083e
    @NonNull
    /* renamed from: e */
    public long mo195382e() {
        return this.f250032d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.AbstractC90083e) {
            AbstractC62696f0.e.d.AbstractC90083e abstractC90083e = (AbstractC62696f0.e.d.AbstractC90083e) obj;
            if (this.f250029a.equals(abstractC90083e.mo195381d()) && this.f250030b.equals(abstractC90083e.mo195379b()) && this.f250031c.equals(abstractC90083e.mo195380c()) && this.f250032d == abstractC90083e.mo195382e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.f250029a.hashCode() ^ 1000003) * 1000003) ^ this.f250030b.hashCode()) * 1000003) ^ this.f250031c.hashCode()) * 1000003;
        long j14 = this.f250032d;
        return ((int) (j14 ^ (j14 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f250029a + ", parameterKey=" + this.f250030b + ", parameterValue=" + this.f250031c + ", templateVersion=" + this.f250032d + "}";
    }

    public C62714w(AbstractC62696f0.e.d.AbstractC90083e.b bVar, String str, String str2, long j14) {
        this.f250029a = bVar;
        this.f250030b = str;
        this.f250031c = str2;
        this.f250032d = j14;
    }
}
