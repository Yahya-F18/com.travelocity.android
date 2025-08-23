package nm3;

import mm3.C52609q;

/* compiled from: SingletonImmutableSet.java */
/* renamed from: nm3.w1 */
/* loaded from: classes10.dex */
public final class C55541w1<E> extends AbstractC55519p0<E> {

    /* renamed from: f */
    public final transient E f219845f;

    public C55541w1(E e14) {
        this.f219845f = (E) C52609q.m165296q(e14);
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
    /* renamed from: b */
    public AbstractC55507l0<E> mo172856b() {
        return AbstractC55507l0.m172889B(this.f219845f);
    }

    @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f219845f.equals(obj);
    }

    @Override // nm3.AbstractC55519p0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f219845f.hashCode();
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: i */
    public int mo172857i(Object[] objArr, int i14) {
        objArr[i14] = this.f219845f;
        return i14 + 1;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: n */
    public boolean mo172861n() {
        return false;
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: o */
    public AbstractC55477b2<E> iterator() {
        return C55531t0.m173064w(this.f219845f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f219845f.toString() + ']';
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
    public Object writeReplace() {
        return super.writeReplace();
    }
}
