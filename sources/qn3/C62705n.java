package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* renamed from: qn3.n */
/* loaded from: classes10.dex */
public final class C62705n extends AbstractC62696f0.e.d.a.b {

    /* renamed from: a */
    public final List<AbstractC62696f0.e.d.a.b.AbstractC90077e> f249950a;

    /* renamed from: b */
    public final AbstractC62696f0.e.d.a.b.c f249951b;

    /* renamed from: c */
    public final AbstractC62696f0.a f249952c;

    /* renamed from: d */
    public final AbstractC62696f0.e.d.a.b.AbstractC90075d f249953d;

    /* renamed from: e */
    public final List<AbstractC62696f0.e.d.a.b.AbstractC90071a> f249954e;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    /* renamed from: qn3.n$b */
    public static final class b extends AbstractC62696f0.e.d.a.b.AbstractC90073b {

        /* renamed from: a */
        public List<AbstractC62696f0.e.d.a.b.AbstractC90077e> f249955a;

        /* renamed from: b */
        public AbstractC62696f0.e.d.a.b.c f249956b;

        /* renamed from: c */
        public AbstractC62696f0.a f249957c;

        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.AbstractC90075d f249958d;

        /* renamed from: e */
        public List<AbstractC62696f0.e.d.a.b.AbstractC90071a> f249959e;

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90073b
        /* renamed from: a */
        public AbstractC62696f0.e.d.a.b mo195297a() {
            List<AbstractC62696f0.e.d.a.b.AbstractC90071a> list;
            AbstractC62696f0.e.d.a.b.AbstractC90075d abstractC90075d = this.f249958d;
            if (abstractC90075d != null && (list = this.f249959e) != null) {
                return new C62705n(this.f249955a, this.f249956b, this.f249957c, abstractC90075d, list);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249958d == null) {
                sb4.append(" signal");
            }
            if (this.f249959e == null) {
                sb4.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90073b
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.b.AbstractC90073b mo195298b(AbstractC62696f0.a aVar) {
            this.f249957c = aVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90073b
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.b.AbstractC90073b mo195299c(List<AbstractC62696f0.e.d.a.b.AbstractC90071a> list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f249959e = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90073b
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.AbstractC90073b mo195300d(AbstractC62696f0.e.d.a.b.c cVar) {
            this.f249956b = cVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90073b
        /* renamed from: e */
        public AbstractC62696f0.e.d.a.b.AbstractC90073b mo195301e(AbstractC62696f0.e.d.a.b.AbstractC90075d abstractC90075d) {
            if (abstractC90075d == null) {
                throw new NullPointerException("Null signal");
            }
            this.f249958d = abstractC90075d;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90073b
        /* renamed from: f */
        public AbstractC62696f0.e.d.a.b.AbstractC90073b mo195302f(List<AbstractC62696f0.e.d.a.b.AbstractC90077e> list) {
            this.f249955a = list;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b
    /* renamed from: b */
    public AbstractC62696f0.a mo195280b() {
        return this.f249952c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b
    @NonNull
    /* renamed from: c */
    public List<AbstractC62696f0.e.d.a.b.AbstractC90071a> mo195281c() {
        return this.f249954e;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b
    /* renamed from: d */
    public AbstractC62696f0.e.d.a.b.c mo195282d() {
        return this.f249951b;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b
    @NonNull
    /* renamed from: e */
    public AbstractC62696f0.e.d.a.b.AbstractC90075d mo195283e() {
        return this.f249953d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a.b) {
            AbstractC62696f0.e.d.a.b bVar = (AbstractC62696f0.e.d.a.b) obj;
            List<AbstractC62696f0.e.d.a.b.AbstractC90077e> list = this.f249950a;
            if (list != null ? list.equals(bVar.mo195284f()) : bVar.mo195284f() == null) {
                AbstractC62696f0.e.d.a.b.c cVar = this.f249951b;
                if (cVar != null ? cVar.equals(bVar.mo195282d()) : bVar.mo195282d() == null) {
                    AbstractC62696f0.a aVar = this.f249952c;
                    if (aVar != null ? aVar.equals(bVar.mo195280b()) : bVar.mo195280b() == null) {
                        if (this.f249953d.equals(bVar.mo195283e()) && this.f249954e.equals(bVar.mo195281c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b
    /* renamed from: f */
    public List<AbstractC62696f0.e.d.a.b.AbstractC90077e> mo195284f() {
        return this.f249950a;
    }

    public int hashCode() {
        List<AbstractC62696f0.e.d.a.b.AbstractC90077e> list = this.f249950a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        AbstractC62696f0.e.d.a.b.c cVar = this.f249951b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        AbstractC62696f0.a aVar = this.f249952c;
        return this.f249954e.hashCode() ^ ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f249953d.hashCode()) * 1000003);
    }

    public String toString() {
        return "Execution{threads=" + this.f249950a + ", exception=" + this.f249951b + ", appExitInfo=" + this.f249952c + ", signal=" + this.f249953d + ", binaries=" + this.f249954e + "}";
    }

    public C62705n(List<AbstractC62696f0.e.d.a.b.AbstractC90077e> list, AbstractC62696f0.e.d.a.b.c cVar, AbstractC62696f0.a aVar, AbstractC62696f0.e.d.a.b.AbstractC90075d abstractC90075d, List<AbstractC62696f0.e.d.a.b.AbstractC90071a> list2) {
        this.f249950a = list;
        this.f249951b = cVar;
        this.f249952c = aVar;
        this.f249953d = abstractC90075d;
        this.f249954e = list2;
    }
}
