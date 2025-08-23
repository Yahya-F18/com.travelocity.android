package ip3;

import androidx.annotation.NonNull;
import ip3.AbstractC35305d;

/* compiled from: AutoValue_RolloutAssignment.java */
/* renamed from: ip3.b */
/* loaded from: classes10.dex */
public final class C35303b extends AbstractC35305d {

    /* renamed from: b */
    public final String f134857b;

    /* renamed from: c */
    public final String f134858c;

    /* renamed from: d */
    public final String f134859d;

    /* renamed from: e */
    public final String f134860e;

    /* renamed from: f */
    public final long f134861f;

    /* compiled from: AutoValue_RolloutAssignment.java */
    /* renamed from: ip3.b$b */
    public static final class b extends AbstractC35305d.a {

        /* renamed from: a */
        public String f134862a;

        /* renamed from: b */
        public String f134863b;

        /* renamed from: c */
        public String f134864c;

        /* renamed from: d */
        public String f134865d;

        /* renamed from: e */
        public long f134866e;

        /* renamed from: f */
        public byte f134867f;

        @Override // ip3.AbstractC35305d.a
        /* renamed from: a */
        public AbstractC35305d mo105549a() {
            if (this.f134867f == 1 && this.f134862a != null && this.f134863b != null && this.f134864c != null && this.f134865d != null) {
                return new C35303b(this.f134862a, this.f134863b, this.f134864c, this.f134865d, this.f134866e);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f134862a == null) {
                sb4.append(" rolloutId");
            }
            if (this.f134863b == null) {
                sb4.append(" variantId");
            }
            if (this.f134864c == null) {
                sb4.append(" parameterKey");
            }
            if (this.f134865d == null) {
                sb4.append(" parameterValue");
            }
            if ((this.f134867f & 1) == 0) {
                sb4.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // ip3.AbstractC35305d.a
        /* renamed from: b */
        public AbstractC35305d.a mo105550b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f134864c = str;
            return this;
        }

        @Override // ip3.AbstractC35305d.a
        /* renamed from: c */
        public AbstractC35305d.a mo105551c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f134865d = str;
            return this;
        }

        @Override // ip3.AbstractC35305d.a
        /* renamed from: d */
        public AbstractC35305d.a mo105552d(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f134862a = str;
            return this;
        }

        @Override // ip3.AbstractC35305d.a
        /* renamed from: e */
        public AbstractC35305d.a mo105553e(long j14) {
            this.f134866e = j14;
            this.f134867f = (byte) (this.f134867f | 1);
            return this;
        }

        @Override // ip3.AbstractC35305d.a
        /* renamed from: f */
        public AbstractC35305d.a mo105554f(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f134863b = str;
            return this;
        }
    }

    @Override // ip3.AbstractC35305d
    @NonNull
    /* renamed from: b */
    public String mo105544b() {
        return this.f134859d;
    }

    @Override // ip3.AbstractC35305d
    @NonNull
    /* renamed from: c */
    public String mo105545c() {
        return this.f134860e;
    }

    @Override // ip3.AbstractC35305d
    @NonNull
    /* renamed from: d */
    public String mo105546d() {
        return this.f134857b;
    }

    @Override // ip3.AbstractC35305d
    /* renamed from: e */
    public long mo105547e() {
        return this.f134861f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC35305d) {
            AbstractC35305d abstractC35305d = (AbstractC35305d) obj;
            if (this.f134857b.equals(abstractC35305d.mo105546d()) && this.f134858c.equals(abstractC35305d.mo105548f()) && this.f134859d.equals(abstractC35305d.mo105544b()) && this.f134860e.equals(abstractC35305d.mo105545c()) && this.f134861f == abstractC35305d.mo105547e()) {
                return true;
            }
        }
        return false;
    }

    @Override // ip3.AbstractC35305d
    @NonNull
    /* renamed from: f */
    public String mo105548f() {
        return this.f134858c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f134857b.hashCode() ^ 1000003) * 1000003) ^ this.f134858c.hashCode()) * 1000003) ^ this.f134859d.hashCode()) * 1000003) ^ this.f134860e.hashCode()) * 1000003;
        long j14 = this.f134861f;
        return ((int) (j14 ^ (j14 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f134857b + ", variantId=" + this.f134858c + ", parameterKey=" + this.f134859d + ", parameterValue=" + this.f134860e + ", templateVersion=" + this.f134861f + "}";
    }

    public C35303b(String str, String str2, String str3, String str4, long j14) {
        this.f134857b = str;
        this.f134858c = str2;
        this.f134859d = str3;
        this.f134860e = str4;
        this.f134861f = j14;
    }
}
