package nm3;

import java.io.Serializable;
import mm3.C52609q;

/* compiled from: ReverseNaturalOrdering.java */
/* renamed from: nm3.r1 */
/* loaded from: classes10.dex */
public final class C55526r1 extends AbstractC55496h1<Comparable<?>> implements Serializable {

    /* renamed from: d */
    public static final C55526r1 f219807d = new C55526r1();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f219807d;
    }

    @Override // nm3.AbstractC55496h1
    /* renamed from: g */
    public <S extends Comparable<?>> AbstractC55496h1<S> mo172833g() {
        return AbstractC55496h1.m172848d();
    }

    @Override // nm3.AbstractC55496h1, java.util.Comparator
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        C52609q.m165296q(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
