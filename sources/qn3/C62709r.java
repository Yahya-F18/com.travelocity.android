package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* renamed from: qn3.r */
/* loaded from: classes10.dex */
public final class C62709r extends AbstractC62696f0.e.d.a.b.AbstractC90077e {

    /* renamed from: a */
    public final String f249987a;

    /* renamed from: b */
    public final int f249988b;

    /* renamed from: c */
    public final List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> f249989c;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    /* renamed from: qn3.r$b */
    public static final class b extends AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a {

        /* renamed from: a */
        public String f249990a;

        /* renamed from: b */
        public int f249991b;

        /* renamed from: c */
        public List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> f249992c;

        /* renamed from: d */
        public byte f249993d;

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a
        /* renamed from: a */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e mo195327a() {
            String str;
            List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> list;
            if (this.f249993d == 1 && (str = this.f249990a) != null && (list = this.f249992c) != null) {
                return new C62709r(str, this.f249991b, list);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249990a == null) {
                sb4.append(" name");
            }
            if ((1 & this.f249993d) == 0) {
                sb4.append(" importance");
            }
            if (this.f249992c == null) {
                sb4.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a mo195328b(List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f249992c = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a mo195329c(int i14) {
            this.f249991b = i14;
            this.f249993d = (byte) (this.f249993d | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a mo195330d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f249990a = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e
    @NonNull
    /* renamed from: b */
    public List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> mo195324b() {
        return this.f249989c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e
    /* renamed from: c */
    public int mo195325c() {
        return this.f249988b;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e
    @NonNull
    /* renamed from: d */
    public String mo195326d() {
        return this.f249987a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a.b.AbstractC90077e) {
            AbstractC62696f0.e.d.a.b.AbstractC90077e abstractC90077e = (AbstractC62696f0.e.d.a.b.AbstractC90077e) obj;
            if (this.f249987a.equals(abstractC90077e.mo195326d()) && this.f249988b == abstractC90077e.mo195325c() && this.f249989c.equals(abstractC90077e.mo195324b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f249989c.hashCode() ^ ((((this.f249987a.hashCode() ^ 1000003) * 1000003) ^ this.f249988b) * 1000003);
    }

    public String toString() {
        return "Thread{name=" + this.f249987a + ", importance=" + this.f249988b + ", frames=" + this.f249989c + "}";
    }

    public C62709r(String str, int i14, List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> list) {
        this.f249987a = str;
        this.f249988b = i14;
        this.f249989c = list;
    }
}
