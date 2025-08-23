package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
/* renamed from: qn3.y */
/* loaded from: classes10.dex */
public final class C62716y extends AbstractC62696f0.e.d.f {

    /* renamed from: a */
    public final List<AbstractC62696f0.e.d.AbstractC90083e> f250042a;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
    /* renamed from: qn3.y$b */
    public static final class b extends AbstractC62696f0.e.d.f.a {

        /* renamed from: a */
        public List<AbstractC62696f0.e.d.AbstractC90083e> f250043a;

        @Override // qn3.AbstractC62696f0.e.d.f.a
        /* renamed from: a */
        public AbstractC62696f0.e.d.f mo195396a() {
            List<AbstractC62696f0.e.d.AbstractC90083e> list = this.f250043a;
            if (list != null) {
                return new C62716y(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // qn3.AbstractC62696f0.e.d.f.a
        /* renamed from: b */
        public AbstractC62696f0.e.d.f.a mo195397b(List<AbstractC62696f0.e.d.AbstractC90083e> list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f250043a = list;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.f
    @NonNull
    /* renamed from: b */
    public List<AbstractC62696f0.e.d.AbstractC90083e> mo195395b() {
        return this.f250042a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.f) {
            return this.f250042a.equals(((AbstractC62696f0.e.d.f) obj).mo195395b());
        }
        return false;
    }

    public int hashCode() {
        return this.f250042a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f250042a + "}";
    }

    public C62716y(List<AbstractC62696f0.e.d.AbstractC90083e> list) {
        this.f250042a = list;
    }
}
