package nm3;

import java.io.Serializable;
import mm3.C52609q;

/* compiled from: NaturalOrdering.java */
/* renamed from: nm3.e1 */
/* loaded from: classes10.dex */
public final class C55487e1 extends AbstractC55496h1<Comparable<?>> implements Serializable {

    /* renamed from: d */
    public static final C55487e1 f219705d = new C55487e1();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f219705d;
    }

    @Override // nm3.AbstractC55496h1
    /* renamed from: g */
    public <S extends Comparable<?>> AbstractC55496h1<S> mo172833g() {
        return C55526r1.f219807d;
    }

    @Override // nm3.AbstractC55496h1, java.util.Comparator
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        C52609q.m165296q(comparable);
        C52609q.m165296q(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
