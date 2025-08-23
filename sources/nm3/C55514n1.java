package nm3;

import java.util.Objects;
import mm3.C52609q;

/* compiled from: RegularImmutableList.java */
/* renamed from: nm3.n1 */
/* loaded from: classes10.dex */
public class C55514n1<E> extends AbstractC55507l0<E> {

    /* renamed from: h */
    public static final AbstractC55507l0<Object> f219763h = new C55514n1(new Object[0], 0);

    /* renamed from: f */
    public final transient Object[] f219764f;

    /* renamed from: g */
    public final transient int f219765g;

    public C55514n1(Object[] objArr, int i14) {
        this.f219764f = objArr;
        this.f219765g = i14;
    }

    @Override // java.util.List
    public E get(int i14) {
        C52609q.m165294o(i14, this.f219765g);
        E e14 = (E) this.f219764f[i14];
        Objects.requireNonNull(e14);
        return e14;
    }

    @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0
    /* renamed from: i */
    public int mo172857i(Object[] objArr, int i14) {
        System.arraycopy(this.f219764f, 0, objArr, i14, this.f219765g);
        return i14 + this.f219765g;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: j */
    public Object[] mo172858j() {
        return this.f219764f;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: l */
    public int mo172859l() {
        return this.f219765g;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: m */
    public int mo172860m() {
        return 0;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: n */
    public boolean mo172861n() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f219765g;
    }

    @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0
    public Object writeReplace() {
        return super.writeReplace();
    }
}
