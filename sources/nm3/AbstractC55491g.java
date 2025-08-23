package nm3;

import java.lang.Comparable;

/* compiled from: AbstractRangeSet.java */
/* renamed from: nm3.g */
/* loaded from: classes10.dex */
public abstract class AbstractC55491g<C extends Comparable> implements InterfaceC55511m1<C> {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC55511m1) {
            return mo172943a().equals(((InterfaceC55511m1) obj).mo172943a());
        }
        return false;
    }

    public final int hashCode() {
        return mo172943a().hashCode();
    }

    public final String toString() {
        return mo172943a().toString();
    }
}
