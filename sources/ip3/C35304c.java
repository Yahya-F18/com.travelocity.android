package ip3;

import androidx.annotation.NonNull;
import java.util.Set;

/* compiled from: AutoValue_RolloutsState.java */
/* renamed from: ip3.c */
/* loaded from: classes10.dex */
public final class C35304c extends AbstractC35306e {

    /* renamed from: a */
    public final Set<AbstractC35305d> f134868a;

    public C35304c(Set<AbstractC35305d> set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.f134868a = set;
    }

    @Override // ip3.AbstractC35306e
    @NonNull
    /* renamed from: b */
    public Set<AbstractC35305d> mo105555b() {
        return this.f134868a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC35306e) {
            return this.f134868a.equals(((AbstractC35306e) obj).mo105555b());
        }
        return false;
    }

    public int hashCode() {
        return this.f134868a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f134868a + "}";
    }
}
