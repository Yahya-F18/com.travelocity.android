package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* renamed from: qn3.p */
/* loaded from: classes10.dex */
public final class C62707p extends AbstractC62696f0.e.d.a.b.c {

    /* renamed from: a */
    public final String f249969a;

    /* renamed from: b */
    public final String f249970b;

    /* renamed from: c */
    public final List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> f249971c;

    /* renamed from: d */
    public final AbstractC62696f0.e.d.a.b.c f249972d;

    /* renamed from: e */
    public final int f249973e;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    /* renamed from: qn3.p$b */
    public static final class b extends AbstractC62696f0.e.d.a.b.c.AbstractC90074a {

        /* renamed from: a */
        public String f249974a;

        /* renamed from: b */
        public String f249975b;

        /* renamed from: c */
        public List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> f249976c;

        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.c f249977d;

        /* renamed from: e */
        public int f249978e;

        /* renamed from: f */
        public byte f249979f;

        @Override // qn3.AbstractC62696f0.e.d.a.b.c.AbstractC90074a
        /* renamed from: a */
        public AbstractC62696f0.e.d.a.b.c mo195309a() {
            String str;
            List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> list;
            if (this.f249979f == 1 && (str = this.f249974a) != null && (list = this.f249976c) != null) {
                return new C62707p(str, this.f249975b, list, this.f249977d, this.f249978e);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249974a == null) {
                sb4.append(" type");
            }
            if (this.f249976c == null) {
                sb4.append(" frames");
            }
            if ((this.f249979f & 1) == 0) {
                sb4.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.c.AbstractC90074a
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.b.c.AbstractC90074a mo195310b(AbstractC62696f0.e.d.a.b.c cVar) {
            this.f249977d = cVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.c.AbstractC90074a
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.b.c.AbstractC90074a mo195311c(List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f249976c = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.c.AbstractC90074a
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.c.AbstractC90074a mo195312d(int i14) {
            this.f249978e = i14;
            this.f249979f = (byte) (this.f249979f | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.c.AbstractC90074a
        /* renamed from: e */
        public AbstractC62696f0.e.d.a.b.c.AbstractC90074a mo195313e(String str) {
            this.f249975b = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.c.AbstractC90074a
        /* renamed from: f */
        public AbstractC62696f0.e.d.a.b.c.AbstractC90074a mo195314f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f249974a = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.c
    /* renamed from: b */
    public AbstractC62696f0.e.d.a.b.c mo195304b() {
        return this.f249972d;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.c
    @NonNull
    /* renamed from: c */
    public List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> mo195305c() {
        return this.f249971c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.c
    /* renamed from: d */
    public int mo195306d() {
        return this.f249973e;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.c
    /* renamed from: e */
    public String mo195307e() {
        return this.f249970b;
    }

    public boolean equals(Object obj) {
        String str;
        AbstractC62696f0.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a.b.c) {
            AbstractC62696f0.e.d.a.b.c cVar2 = (AbstractC62696f0.e.d.a.b.c) obj;
            if (this.f249969a.equals(cVar2.mo195308f()) && ((str = this.f249970b) != null ? str.equals(cVar2.mo195307e()) : cVar2.mo195307e() == null) && this.f249971c.equals(cVar2.mo195305c()) && ((cVar = this.f249972d) != null ? cVar.equals(cVar2.mo195304b()) : cVar2.mo195304b() == null) && this.f249973e == cVar2.mo195306d()) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.c
    @NonNull
    /* renamed from: f */
    public String mo195308f() {
        return this.f249969a;
    }

    public int hashCode() {
        int iHashCode = (this.f249969a.hashCode() ^ 1000003) * 1000003;
        String str = this.f249970b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f249971c.hashCode()) * 1000003;
        AbstractC62696f0.e.d.a.b.c cVar = this.f249972d;
        return this.f249973e ^ ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003);
    }

    public String toString() {
        return "Exception{type=" + this.f249969a + ", reason=" + this.f249970b + ", frames=" + this.f249971c + ", causedBy=" + this.f249972d + ", overflowCount=" + this.f249973e + "}";
    }

    public C62707p(String str, String str2, List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> list, AbstractC62696f0.e.d.a.b.c cVar, int i14) {
        this.f249969a = str;
        this.f249970b = str2;
        this.f249971c = list;
        this.f249972d = cVar;
        this.f249973e = i14;
    }
}
