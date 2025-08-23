package nm3;

import java.io.Serializable;
import mm3.C52605m;
import mm3.C52609q;
import mm3.InterfaceC52600h;

/* compiled from: ByFunctionOrdering.java */
/* renamed from: nm3.i */
/* loaded from: classes10.dex */
public final class C55497i<F, T> extends AbstractC55496h1<F> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final InterfaceC52600h<F, ? extends T> f219713d;

    /* renamed from: e */
    public final AbstractC55496h1<T> f219714e;

    public C55497i(InterfaceC52600h<F, ? extends T> interfaceC52600h, AbstractC55496h1<T> abstractC55496h1) {
        this.f219713d = (InterfaceC52600h) C52609q.m165296q(interfaceC52600h);
        this.f219714e = (AbstractC55496h1) C52609q.m165296q(abstractC55496h1);
    }

    @Override // nm3.AbstractC55496h1, java.util.Comparator
    public int compare(F f14, F f15) {
        return this.f219714e.compare(this.f219713d.apply(f14), this.f219713d.apply(f15));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C55497i) {
            C55497i c55497i = (C55497i) obj;
            if (this.f219713d.equals(c55497i.f219713d) && this.f219714e.equals(c55497i.f219714e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return C52605m.m165272b(this.f219713d, this.f219714e);
    }

    public String toString() {
        return this.f219714e + ".onResultOf(" + this.f219713d + ")";
    }
}
