package nm3;

import java.io.Serializable;
import java.util.Comparator;
import mm3.C52609q;

/* compiled from: ComparatorOrdering.java */
/* renamed from: nm3.a0 */
/* loaded from: classes10.dex */
public final class C55471a0<T> extends AbstractC55496h1<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final Comparator<T> f219647d;

    public C55471a0(Comparator<T> comparator) {
        this.f219647d = (Comparator) C52609q.m165296q(comparator);
    }

    @Override // nm3.AbstractC55496h1, java.util.Comparator
    public int compare(T t14, T t15) {
        return this.f219647d.compare(t14, t15);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C55471a0) {
            return this.f219647d.equals(((C55471a0) obj).f219647d);
        }
        return false;
    }

    public int hashCode() {
        return this.f219647d.hashCode();
    }

    public String toString() {
        return this.f219647d.toString();
    }
}
