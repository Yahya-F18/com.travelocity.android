package nm3;

import java.io.Serializable;
import mm3.C52609q;

/* compiled from: ReverseOrdering.java */
/* renamed from: nm3.s1 */
/* loaded from: classes10.dex */
public final class C55529s1<T> extends AbstractC55496h1<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final AbstractC55496h1<? super T> f219808d;

    public C55529s1(AbstractC55496h1<? super T> abstractC55496h1) {
        this.f219808d = (AbstractC55496h1) C52609q.m165296q(abstractC55496h1);
    }

    @Override // nm3.AbstractC55496h1, java.util.Comparator
    public int compare(T t14, T t15) {
        return this.f219808d.compare(t15, t14);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C55529s1) {
            return this.f219808d.equals(((C55529s1) obj).f219808d);
        }
        return false;
    }

    @Override // nm3.AbstractC55496h1
    /* renamed from: g */
    public <S extends T> AbstractC55496h1<S> mo172833g() {
        return this.f219808d;
    }

    public int hashCode() {
        return -this.f219808d.hashCode();
    }

    public String toString() {
        return this.f219808d + ".reverse()";
    }
}
