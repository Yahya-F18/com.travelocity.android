package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* renamed from: qn3.l */
/* loaded from: classes10.dex */
public final class C62703l extends AbstractC62696f0.e.d {

    /* renamed from: a */
    public final long f249922a;

    /* renamed from: b */
    public final String f249923b;

    /* renamed from: c */
    public final AbstractC62696f0.e.d.a f249924c;

    /* renamed from: d */
    public final AbstractC62696f0.e.d.c f249925d;

    /* renamed from: e */
    public final AbstractC62696f0.e.d.AbstractC90082d f249926e;

    /* renamed from: f */
    public final AbstractC62696f0.e.d.f f249927f;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    /* renamed from: qn3.l$b */
    public static final class b extends AbstractC62696f0.e.d.b {

        /* renamed from: a */
        public long f249928a;

        /* renamed from: b */
        public String f249929b;

        /* renamed from: c */
        public AbstractC62696f0.e.d.a f249930c;

        /* renamed from: d */
        public AbstractC62696f0.e.d.c f249931d;

        /* renamed from: e */
        public AbstractC62696f0.e.d.AbstractC90082d f249932e;

        /* renamed from: f */
        public AbstractC62696f0.e.d.f f249933f;

        /* renamed from: g */
        public byte f249934g;

        @Override // qn3.AbstractC62696f0.e.d.b
        /* renamed from: a */
        public AbstractC62696f0.e.d mo195353a() {
            String str;
            AbstractC62696f0.e.d.a aVar;
            AbstractC62696f0.e.d.c cVar;
            if (this.f249934g == 1 && (str = this.f249929b) != null && (aVar = this.f249930c) != null && (cVar = this.f249931d) != null) {
                return new C62703l(this.f249928a, str, aVar, cVar, this.f249932e, this.f249933f);
            }
            StringBuilder sb4 = new StringBuilder();
            if ((1 & this.f249934g) == 0) {
                sb4.append(" timestamp");
            }
            if (this.f249929b == null) {
                sb4.append(" type");
            }
            if (this.f249930c == null) {
                sb4.append(" app");
            }
            if (this.f249931d == null) {
                sb4.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.b
        /* renamed from: b */
        public AbstractC62696f0.e.d.b mo195354b(AbstractC62696f0.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f249930c = aVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.b
        /* renamed from: c */
        public AbstractC62696f0.e.d.b mo195355c(AbstractC62696f0.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.f249931d = cVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.b
        /* renamed from: d */
        public AbstractC62696f0.e.d.b mo195356d(AbstractC62696f0.e.d.AbstractC90082d abstractC90082d) {
            this.f249932e = abstractC90082d;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.b
        /* renamed from: e */
        public AbstractC62696f0.e.d.b mo195357e(AbstractC62696f0.e.d.f fVar) {
            this.f249933f = fVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.b
        /* renamed from: f */
        public AbstractC62696f0.e.d.b mo195358f(long j14) {
            this.f249928a = j14;
            this.f249934g = (byte) (this.f249934g | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.b
        /* renamed from: g */
        public AbstractC62696f0.e.d.b mo195359g(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f249929b = str;
            return this;
        }

        public b() {
        }

        public b(AbstractC62696f0.e.d dVar) {
            this.f249928a = dVar.mo195259f();
            this.f249929b = dVar.mo195260g();
            this.f249930c = dVar.mo195255b();
            this.f249931d = dVar.mo195256c();
            this.f249932e = dVar.mo195257d();
            this.f249933f = dVar.mo195258e();
            this.f249934g = (byte) 1;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d
    @NonNull
    /* renamed from: b */
    public AbstractC62696f0.e.d.a mo195255b() {
        return this.f249924c;
    }

    @Override // qn3.AbstractC62696f0.e.d
    @NonNull
    /* renamed from: c */
    public AbstractC62696f0.e.d.c mo195256c() {
        return this.f249925d;
    }

    @Override // qn3.AbstractC62696f0.e.d
    /* renamed from: d */
    public AbstractC62696f0.e.d.AbstractC90082d mo195257d() {
        return this.f249926e;
    }

    @Override // qn3.AbstractC62696f0.e.d
    /* renamed from: e */
    public AbstractC62696f0.e.d.f mo195258e() {
        return this.f249927f;
    }

    public boolean equals(Object obj) {
        AbstractC62696f0.e.d.AbstractC90082d abstractC90082d;
        AbstractC62696f0.e.d.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d) {
            AbstractC62696f0.e.d dVar = (AbstractC62696f0.e.d) obj;
            if (this.f249922a == dVar.mo195259f() && this.f249923b.equals(dVar.mo195260g()) && this.f249924c.equals(dVar.mo195255b()) && this.f249925d.equals(dVar.mo195256c()) && ((abstractC90082d = this.f249926e) != null ? abstractC90082d.equals(dVar.mo195257d()) : dVar.mo195257d() == null) && ((fVar = this.f249927f) != null ? fVar.equals(dVar.mo195258e()) : dVar.mo195258e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.d
    /* renamed from: f */
    public long mo195259f() {
        return this.f249922a;
    }

    @Override // qn3.AbstractC62696f0.e.d
    @NonNull
    /* renamed from: g */
    public String mo195260g() {
        return this.f249923b;
    }

    @Override // qn3.AbstractC62696f0.e.d
    /* renamed from: h */
    public AbstractC62696f0.e.d.b mo195261h() {
        return new b(this);
    }

    public int hashCode() {
        long j14 = this.f249922a;
        int iHashCode = (((((((((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003) ^ this.f249923b.hashCode()) * 1000003) ^ this.f249924c.hashCode()) * 1000003) ^ this.f249925d.hashCode()) * 1000003;
        AbstractC62696f0.e.d.AbstractC90082d abstractC90082d = this.f249926e;
        int iHashCode2 = (iHashCode ^ (abstractC90082d == null ? 0 : abstractC90082d.hashCode())) * 1000003;
        AbstractC62696f0.e.d.f fVar = this.f249927f;
        return iHashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{timestamp=" + this.f249922a + ", type=" + this.f249923b + ", app=" + this.f249924c + ", device=" + this.f249925d + ", log=" + this.f249926e + ", rollouts=" + this.f249927f + "}";
    }

    public C62703l(long j14, String str, AbstractC62696f0.e.d.a aVar, AbstractC62696f0.e.d.c cVar, AbstractC62696f0.e.d.AbstractC90082d abstractC90082d, AbstractC62696f0.e.d.f fVar) {
        this.f249922a = j14;
        this.f249923b = str;
        this.f249924c = aVar;
        this.f249925d = cVar;
        this.f249926e = abstractC90082d;
        this.f249927f = fVar;
    }
}
