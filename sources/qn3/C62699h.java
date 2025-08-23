package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session.java */
/* renamed from: qn3.h */
/* loaded from: classes10.dex */
public final class C62699h extends AbstractC62696f0.e {

    /* renamed from: a */
    public final String f249863a;

    /* renamed from: b */
    public final String f249864b;

    /* renamed from: c */
    public final String f249865c;

    /* renamed from: d */
    public final long f249866d;

    /* renamed from: e */
    public final Long f249867e;

    /* renamed from: f */
    public final boolean f249868f;

    /* renamed from: g */
    public final AbstractC62696f0.e.a f249869g;

    /* renamed from: h */
    public final AbstractC62696f0.e.f f249870h;

    /* renamed from: i */
    public final AbstractC62696f0.e.AbstractC90084e f249871i;

    /* renamed from: j */
    public final AbstractC62696f0.e.c f249872j;

    /* renamed from: k */
    public final List<AbstractC62696f0.e.d> f249873k;

    /* renamed from: l */
    public final int f249874l;

    /* compiled from: AutoValue_CrashlyticsReport_Session.java */
    /* renamed from: qn3.h$b */
    public static final class b extends AbstractC62696f0.e.b {

        /* renamed from: a */
        public String f249875a;

        /* renamed from: b */
        public String f249876b;

        /* renamed from: c */
        public String f249877c;

        /* renamed from: d */
        public long f249878d;

        /* renamed from: e */
        public Long f249879e;

        /* renamed from: f */
        public boolean f249880f;

        /* renamed from: g */
        public AbstractC62696f0.e.a f249881g;

        /* renamed from: h */
        public AbstractC62696f0.e.f f249882h;

        /* renamed from: i */
        public AbstractC62696f0.e.AbstractC90084e f249883i;

        /* renamed from: j */
        public AbstractC62696f0.e.c f249884j;

        /* renamed from: k */
        public List<AbstractC62696f0.e.d> f249885k;

        /* renamed from: l */
        public int f249886l;

        /* renamed from: m */
        public byte f249887m;

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: a */
        public AbstractC62696f0.e mo195220a() {
            String str;
            String str2;
            AbstractC62696f0.e.a aVar;
            if (this.f249887m == 7 && (str = this.f249875a) != null && (str2 = this.f249876b) != null && (aVar = this.f249881g) != null) {
                return new C62699h(str, str2, this.f249877c, this.f249878d, this.f249879e, this.f249880f, aVar, this.f249882h, this.f249883i, this.f249884j, this.f249885k, this.f249886l);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249875a == null) {
                sb4.append(" generator");
            }
            if (this.f249876b == null) {
                sb4.append(" identifier");
            }
            if ((this.f249887m & 1) == 0) {
                sb4.append(" startedAt");
            }
            if ((this.f249887m & 2) == 0) {
                sb4.append(" crashed");
            }
            if (this.f249881g == null) {
                sb4.append(" app");
            }
            if ((this.f249887m & 4) == 0) {
                sb4.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: b */
        public AbstractC62696f0.e.b mo195221b(AbstractC62696f0.e.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f249881g = aVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: c */
        public AbstractC62696f0.e.b mo195222c(String str) {
            this.f249877c = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: d */
        public AbstractC62696f0.e.b mo195223d(boolean z14) {
            this.f249880f = z14;
            this.f249887m = (byte) (this.f249887m | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: e */
        public AbstractC62696f0.e.b mo195224e(AbstractC62696f0.e.c cVar) {
            this.f249884j = cVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: f */
        public AbstractC62696f0.e.b mo195225f(Long l14) {
            this.f249879e = l14;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: g */
        public AbstractC62696f0.e.b mo195226g(List<AbstractC62696f0.e.d> list) {
            this.f249885k = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: h */
        public AbstractC62696f0.e.b mo195227h(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f249875a = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: i */
        public AbstractC62696f0.e.b mo195228i(int i14) {
            this.f249886l = i14;
            this.f249887m = (byte) (this.f249887m | 4);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: j */
        public AbstractC62696f0.e.b mo195229j(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f249876b = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: l */
        public AbstractC62696f0.e.b mo195231l(AbstractC62696f0.e.AbstractC90084e abstractC90084e) {
            this.f249883i = abstractC90084e;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: m */
        public AbstractC62696f0.e.b mo195232m(long j14) {
            this.f249878d = j14;
            this.f249887m = (byte) (this.f249887m | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.b
        /* renamed from: n */
        public AbstractC62696f0.e.b mo195233n(AbstractC62696f0.e.f fVar) {
            this.f249882h = fVar;
            return this;
        }

        public b() {
        }

        public b(AbstractC62696f0.e eVar) {
            this.f249875a = eVar.mo195192g();
            this.f249876b = eVar.mo195194i();
            this.f249877c = eVar.mo195188c();
            this.f249878d = eVar.mo195197l();
            this.f249879e = eVar.mo195190e();
            this.f249880f = eVar.mo195199n();
            this.f249881g = eVar.mo195187b();
            this.f249882h = eVar.mo195198m();
            this.f249883i = eVar.mo195196k();
            this.f249884j = eVar.mo195189d();
            this.f249885k = eVar.mo195191f();
            this.f249886l = eVar.mo195193h();
            this.f249887m = (byte) 7;
        }
    }

    @Override // qn3.AbstractC62696f0.e
    @NonNull
    /* renamed from: b */
    public AbstractC62696f0.e.a mo195187b() {
        return this.f249869g;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: c */
    public String mo195188c() {
        return this.f249865c;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: d */
    public AbstractC62696f0.e.c mo195189d() {
        return this.f249872j;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: e */
    public Long mo195190e() {
        return this.f249867e;
    }

    public boolean equals(Object obj) {
        String str;
        Long l14;
        AbstractC62696f0.e.f fVar;
        AbstractC62696f0.e.AbstractC90084e abstractC90084e;
        AbstractC62696f0.e.c cVar;
        List<AbstractC62696f0.e.d> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e) {
            AbstractC62696f0.e eVar = (AbstractC62696f0.e) obj;
            if (this.f249863a.equals(eVar.mo195192g()) && this.f249864b.equals(eVar.mo195194i()) && ((str = this.f249865c) != null ? str.equals(eVar.mo195188c()) : eVar.mo195188c() == null) && this.f249866d == eVar.mo195197l() && ((l14 = this.f249867e) != null ? l14.equals(eVar.mo195190e()) : eVar.mo195190e() == null) && this.f249868f == eVar.mo195199n() && this.f249869g.equals(eVar.mo195187b()) && ((fVar = this.f249870h) != null ? fVar.equals(eVar.mo195198m()) : eVar.mo195198m() == null) && ((abstractC90084e = this.f249871i) != null ? abstractC90084e.equals(eVar.mo195196k()) : eVar.mo195196k() == null) && ((cVar = this.f249872j) != null ? cVar.equals(eVar.mo195189d()) : eVar.mo195189d() == null) && ((list = this.f249873k) != null ? list.equals(eVar.mo195191f()) : eVar.mo195191f() == null) && this.f249874l == eVar.mo195193h()) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: f */
    public List<AbstractC62696f0.e.d> mo195191f() {
        return this.f249873k;
    }

    @Override // qn3.AbstractC62696f0.e
    @NonNull
    /* renamed from: g */
    public String mo195192g() {
        return this.f249863a;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: h */
    public int mo195193h() {
        return this.f249874l;
    }

    public int hashCode() {
        int iHashCode = (((this.f249863a.hashCode() ^ 1000003) * 1000003) ^ this.f249864b.hashCode()) * 1000003;
        String str = this.f249865c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j14 = this.f249866d;
        int i14 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003;
        Long l14 = this.f249867e;
        int iHashCode3 = (((((i14 ^ (l14 == null ? 0 : l14.hashCode())) * 1000003) ^ (this.f249868f ? 1231 : 1237)) * 1000003) ^ this.f249869g.hashCode()) * 1000003;
        AbstractC62696f0.e.f fVar = this.f249870h;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        AbstractC62696f0.e.AbstractC90084e abstractC90084e = this.f249871i;
        int iHashCode5 = (iHashCode4 ^ (abstractC90084e == null ? 0 : abstractC90084e.hashCode())) * 1000003;
        AbstractC62696f0.e.c cVar = this.f249872j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<AbstractC62696f0.e.d> list = this.f249873k;
        return this.f249874l ^ ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003);
    }

    @Override // qn3.AbstractC62696f0.e
    @NonNull
    /* renamed from: i */
    public String mo195194i() {
        return this.f249864b;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: k */
    public AbstractC62696f0.e.AbstractC90084e mo195196k() {
        return this.f249871i;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: l */
    public long mo195197l() {
        return this.f249866d;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: m */
    public AbstractC62696f0.e.f mo195198m() {
        return this.f249870h;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: n */
    public boolean mo195199n() {
        return this.f249868f;
    }

    @Override // qn3.AbstractC62696f0.e
    /* renamed from: o */
    public AbstractC62696f0.e.b mo195200o() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.f249863a + ", identifier=" + this.f249864b + ", appQualitySessionId=" + this.f249865c + ", startedAt=" + this.f249866d + ", endedAt=" + this.f249867e + ", crashed=" + this.f249868f + ", app=" + this.f249869g + ", user=" + this.f249870h + ", os=" + this.f249871i + ", device=" + this.f249872j + ", events=" + this.f249873k + ", generatorType=" + this.f249874l + "}";
    }

    public C62699h(String str, String str2, String str3, long j14, Long l14, boolean z14, AbstractC62696f0.e.a aVar, AbstractC62696f0.e.f fVar, AbstractC62696f0.e.AbstractC90084e abstractC90084e, AbstractC62696f0.e.c cVar, List<AbstractC62696f0.e.d> list, int i14) {
        this.f249863a = str;
        this.f249864b = str2;
        this.f249865c = str3;
        this.f249866d = j14;
        this.f249867e = l14;
        this.f249868f = z14;
        this.f249869g = aVar;
        this.f249870h = fVar;
        this.f249871i = abstractC90084e;
        this.f249872j = cVar;
        this.f249873k = list;
        this.f249874l = i14;
    }
}
