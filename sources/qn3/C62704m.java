package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* renamed from: qn3.m */
/* loaded from: classes10.dex */
public final class C62704m extends AbstractC62696f0.e.d.a {

    /* renamed from: a */
    public final AbstractC62696f0.e.d.a.b f249935a;

    /* renamed from: b */
    public final List<AbstractC62696f0.c> f249936b;

    /* renamed from: c */
    public final List<AbstractC62696f0.c> f249937c;

    /* renamed from: d */
    public final Boolean f249938d;

    /* renamed from: e */
    public final AbstractC62696f0.e.d.a.c f249939e;

    /* renamed from: f */
    public final List<AbstractC62696f0.e.d.a.c> f249940f;

    /* renamed from: g */
    public final int f249941g;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    /* renamed from: qn3.m$b */
    public static final class b extends AbstractC62696f0.e.d.a.AbstractC90070a {

        /* renamed from: a */
        public AbstractC62696f0.e.d.a.b f249942a;

        /* renamed from: b */
        public List<AbstractC62696f0.c> f249943b;

        /* renamed from: c */
        public List<AbstractC62696f0.c> f249944c;

        /* renamed from: d */
        public Boolean f249945d;

        /* renamed from: e */
        public AbstractC62696f0.e.d.a.c f249946e;

        /* renamed from: f */
        public List<AbstractC62696f0.e.d.a.c> f249947f;

        /* renamed from: g */
        public int f249948g;

        /* renamed from: h */
        public byte f249949h;

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: a */
        public AbstractC62696f0.e.d.a mo195271a() {
            AbstractC62696f0.e.d.a.b bVar;
            if (this.f249949h == 1 && (bVar = this.f249942a) != null) {
                return new C62704m(bVar, this.f249943b, this.f249944c, this.f249945d, this.f249946e, this.f249947f, this.f249948g);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249942a == null) {
                sb4.append(" execution");
            }
            if ((this.f249949h & 1) == 0) {
                sb4.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.AbstractC90070a mo195272b(List<AbstractC62696f0.e.d.a.c> list) {
            this.f249947f = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.AbstractC90070a mo195273c(Boolean bool) {
            this.f249945d = bool;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.AbstractC90070a mo195274d(AbstractC62696f0.e.d.a.c cVar) {
            this.f249946e = cVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: e */
        public AbstractC62696f0.e.d.a.AbstractC90070a mo195275e(List<AbstractC62696f0.c> list) {
            this.f249943b = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: f */
        public AbstractC62696f0.e.d.a.AbstractC90070a mo195276f(AbstractC62696f0.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.f249942a = bVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: g */
        public AbstractC62696f0.e.d.a.AbstractC90070a mo195277g(List<AbstractC62696f0.c> list) {
            this.f249944c = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.AbstractC90070a
        /* renamed from: h */
        public AbstractC62696f0.e.d.a.AbstractC90070a mo195278h(int i14) {
            this.f249948g = i14;
            this.f249949h = (byte) (this.f249949h | 1);
            return this;
        }

        public b() {
        }

        public b(AbstractC62696f0.e.d.a aVar) {
            this.f249942a = aVar.mo195267f();
            this.f249943b = aVar.mo195266e();
            this.f249944c = aVar.mo195268g();
            this.f249945d = aVar.mo195264c();
            this.f249946e = aVar.mo195265d();
            this.f249947f = aVar.mo195263b();
            this.f249948g = aVar.mo195269h();
            this.f249949h = (byte) 1;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    /* renamed from: b */
    public List<AbstractC62696f0.e.d.a.c> mo195263b() {
        return this.f249940f;
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    /* renamed from: c */
    public Boolean mo195264c() {
        return this.f249938d;
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    /* renamed from: d */
    public AbstractC62696f0.e.d.a.c mo195265d() {
        return this.f249939e;
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    /* renamed from: e */
    public List<AbstractC62696f0.c> mo195266e() {
        return this.f249936b;
    }

    public boolean equals(Object obj) {
        List<AbstractC62696f0.c> list;
        List<AbstractC62696f0.c> list2;
        Boolean bool;
        AbstractC62696f0.e.d.a.c cVar;
        List<AbstractC62696f0.e.d.a.c> list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a) {
            AbstractC62696f0.e.d.a aVar = (AbstractC62696f0.e.d.a) obj;
            if (this.f249935a.equals(aVar.mo195267f()) && ((list = this.f249936b) != null ? list.equals(aVar.mo195266e()) : aVar.mo195266e() == null) && ((list2 = this.f249937c) != null ? list2.equals(aVar.mo195268g()) : aVar.mo195268g() == null) && ((bool = this.f249938d) != null ? bool.equals(aVar.mo195264c()) : aVar.mo195264c() == null) && ((cVar = this.f249939e) != null ? cVar.equals(aVar.mo195265d()) : aVar.mo195265d() == null) && ((list3 = this.f249940f) != null ? list3.equals(aVar.mo195263b()) : aVar.mo195263b() == null) && this.f249941g == aVar.mo195269h()) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    @NonNull
    /* renamed from: f */
    public AbstractC62696f0.e.d.a.b mo195267f() {
        return this.f249935a;
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    /* renamed from: g */
    public List<AbstractC62696f0.c> mo195268g() {
        return this.f249937c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    /* renamed from: h */
    public int mo195269h() {
        return this.f249941g;
    }

    public int hashCode() {
        int iHashCode = (this.f249935a.hashCode() ^ 1000003) * 1000003;
        List<AbstractC62696f0.c> list = this.f249936b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<AbstractC62696f0.c> list2 = this.f249937c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f249938d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        AbstractC62696f0.e.d.a.c cVar = this.f249939e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<AbstractC62696f0.e.d.a.c> list3 = this.f249940f;
        return this.f249941g ^ ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003);
    }

    @Override // qn3.AbstractC62696f0.e.d.a
    /* renamed from: i */
    public AbstractC62696f0.e.d.a.AbstractC90070a mo195270i() {
        return new b(this);
    }

    public String toString() {
        return "Application{execution=" + this.f249935a + ", customAttributes=" + this.f249936b + ", internalKeys=" + this.f249937c + ", background=" + this.f249938d + ", currentProcessDetails=" + this.f249939e + ", appProcessDetails=" + this.f249940f + ", uiOrientation=" + this.f249941g + "}";
    }

    public C62704m(AbstractC62696f0.e.d.a.b bVar, List<AbstractC62696f0.c> list, List<AbstractC62696f0.c> list2, Boolean bool, AbstractC62696f0.e.d.a.c cVar, List<AbstractC62696f0.e.d.a.c> list3, int i14) {
        this.f249935a = bVar;
        this.f249936b = list;
        this.f249937c = list2;
        this.f249938d = bool;
        this.f249939e = cVar;
        this.f249940f = list3;
        this.f249941g = i14;
    }
}
