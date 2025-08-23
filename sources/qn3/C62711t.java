package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
/* renamed from: qn3.t */
/* loaded from: classes10.dex */
public final class C62711t extends AbstractC62696f0.e.d.a.c {

    /* renamed from: a */
    public final String f250005a;

    /* renamed from: b */
    public final int f250006b;

    /* renamed from: c */
    public final int f250007c;

    /* renamed from: d */
    public final boolean f250008d;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
    /* renamed from: qn3.t$b */
    public static final class b extends AbstractC62696f0.e.d.a.c.AbstractC90081a {

        /* renamed from: a */
        public String f250009a;

        /* renamed from: b */
        public int f250010b;

        /* renamed from: c */
        public int f250011c;

        /* renamed from: d */
        public boolean f250012d;

        /* renamed from: e */
        public byte f250013e;

        @Override // qn3.AbstractC62696f0.e.d.a.c.AbstractC90081a
        /* renamed from: a */
        public AbstractC62696f0.e.d.a.c mo195348a() {
            String str;
            if (this.f250013e == 7 && (str = this.f250009a) != null) {
                return new C62711t(str, this.f250010b, this.f250011c, this.f250012d);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f250009a == null) {
                sb4.append(" processName");
            }
            if ((this.f250013e & 1) == 0) {
                sb4.append(" pid");
            }
            if ((this.f250013e & 2) == 0) {
                sb4.append(" importance");
            }
            if ((this.f250013e & 4) == 0) {
                sb4.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.c.AbstractC90081a
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.c.AbstractC90081a mo195349b(boolean z14) {
            this.f250012d = z14;
            this.f250013e = (byte) (this.f250013e | 4);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.c.AbstractC90081a
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.c.AbstractC90081a mo195350c(int i14) {
            this.f250011c = i14;
            this.f250013e = (byte) (this.f250013e | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.c.AbstractC90081a
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.c.AbstractC90081a mo195351d(int i14) {
            this.f250010b = i14;
            this.f250013e = (byte) (this.f250013e | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.c.AbstractC90081a
        /* renamed from: e */
        public AbstractC62696f0.e.d.a.c.AbstractC90081a mo195352e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f250009a = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a.c
    /* renamed from: b */
    public int mo195344b() {
        return this.f250007c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.c
    /* renamed from: c */
    public int mo195345c() {
        return this.f250006b;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.c
    @NonNull
    /* renamed from: d */
    public String mo195346d() {
        return this.f250005a;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.c
    /* renamed from: e */
    public boolean mo195347e() {
        return this.f250008d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a.c) {
            AbstractC62696f0.e.d.a.c cVar = (AbstractC62696f0.e.d.a.c) obj;
            if (this.f250005a.equals(cVar.mo195346d()) && this.f250006b == cVar.mo195345c() && this.f250007c == cVar.mo195344b() && this.f250008d == cVar.mo195347e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f250008d ? 1231 : 1237) ^ ((((((this.f250005a.hashCode() ^ 1000003) * 1000003) ^ this.f250006b) * 1000003) ^ this.f250007c) * 1000003);
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f250005a + ", pid=" + this.f250006b + ", importance=" + this.f250007c + ", defaultProcess=" + this.f250008d + "}";
    }

    public C62711t(String str, int i14, int i15, boolean z14) {
        this.f250005a = str;
        this.f250006b = i14;
        this.f250007c = i15;
        this.f250008d = z14;
    }
}
