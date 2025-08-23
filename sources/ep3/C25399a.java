package ep3;

import androidx.annotation.NonNull;
import java.util.Set;

/* compiled from: AutoValue_ConfigUpdate.java */
/* renamed from: ep3.a */
/* loaded from: classes10.dex */
public final class C25399a extends AbstractC25400b {

    /* renamed from: a */
    public final Set<String> f91573a;

    public C25399a(Set<String> set) {
        if (set == null) {
            throw new NullPointerException("Null updatedKeys");
        }
        this.f91573a = set;
    }

    @Override // ep3.AbstractC25400b
    @NonNull
    /* renamed from: b */
    public Set<String> mo75325b() {
        return this.f91573a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC25400b) {
            return this.f91573a.equals(((AbstractC25400b) obj).mo75325b());
        }
        return false;
    }

    public int hashCode() {
        return this.f91573a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f91573a + "}";
    }
}
