package ho3;

import androidx.annotation.NonNull;
import ho3.AbstractC32562k;

/* compiled from: AutoValue_InstallationTokenResult.java */
/* renamed from: ho3.a */
/* loaded from: classes10.dex */
public final class C32552a extends AbstractC32562k {

    /* renamed from: a */
    public final String f122363a;

    /* renamed from: b */
    public final long f122364b;

    /* renamed from: c */
    public final long f122365c;

    /* compiled from: AutoValue_InstallationTokenResult.java */
    /* renamed from: ho3.a$b */
    public static final class b extends AbstractC32562k.a {

        /* renamed from: a */
        public String f122366a;

        /* renamed from: b */
        public Long f122367b;

        /* renamed from: c */
        public Long f122368c;

        @Override // ho3.AbstractC32562k.a
        /* renamed from: a */
        public AbstractC32562k mo96403a() {
            String str = "";
            if (this.f122366a == null) {
                str = " token";
            }
            if (this.f122367b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f122368c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new C32552a(this.f122366a, this.f122367b.longValue(), this.f122368c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ho3.AbstractC32562k.a
        /* renamed from: b */
        public AbstractC32562k.a mo96404b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f122366a = str;
            return this;
        }

        @Override // ho3.AbstractC32562k.a
        /* renamed from: c */
        public AbstractC32562k.a mo96405c(long j14) {
            this.f122368c = Long.valueOf(j14);
            return this;
        }

        @Override // ho3.AbstractC32562k.a
        /* renamed from: d */
        public AbstractC32562k.a mo96406d(long j14) {
            this.f122367b = Long.valueOf(j14);
            return this;
        }
    }

    @Override // ho3.AbstractC32562k
    @NonNull
    /* renamed from: b */
    public String mo96400b() {
        return this.f122363a;
    }

    @Override // ho3.AbstractC32562k
    @NonNull
    /* renamed from: c */
    public long mo96401c() {
        return this.f122365c;
    }

    @Override // ho3.AbstractC32562k
    @NonNull
    /* renamed from: d */
    public long mo96402d() {
        return this.f122364b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC32562k) {
            AbstractC32562k abstractC32562k = (AbstractC32562k) obj;
            if (this.f122363a.equals(abstractC32562k.mo96400b()) && this.f122364b == abstractC32562k.mo96402d() && this.f122365c == abstractC32562k.mo96401c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f122363a.hashCode() ^ 1000003) * 1000003;
        long j14 = this.f122364b;
        long j15 = this.f122365c;
        return ((int) (j15 ^ (j15 >>> 32))) ^ ((iHashCode ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f122363a + ", tokenExpirationTimestamp=" + this.f122364b + ", tokenCreationTimestamp=" + this.f122365c + "}";
    }

    public C32552a(String str, long j14, long j15) {
        this.f122363a = str;
        this.f122364b = j14;
        this.f122365c = j15;
    }
}
