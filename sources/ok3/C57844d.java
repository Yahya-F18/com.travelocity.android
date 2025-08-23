package ok3;

import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_BatchedLogRequest.java */
/* renamed from: ok3.d */
/* loaded from: classes10.dex */
public final class C57844d extends AbstractC57854n {

    /* renamed from: a */
    public final List<AbstractC57861u> f230076a;

    public C57844d(List<AbstractC57861u> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f230076a = list;
    }

    @Override // ok3.AbstractC57854n
    @NonNull
    /* renamed from: c */
    public List<AbstractC57861u> mo180991c() {
        return this.f230076a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57854n) {
            return this.f230076a.equals(((AbstractC57854n) obj).mo180991c());
        }
        return false;
    }

    public int hashCode() {
        return this.f230076a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f230076a + "}";
    }
}
