package nm3;

import java.io.Serializable;

/* compiled from: ImmutableEntry.java */
/* renamed from: nm3.k0 */
/* loaded from: classes10.dex */
public class C55504k0<K, V> extends AbstractC55485e<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final K f219719d;

    /* renamed from: e */
    public final V f219720e;

    public C55504k0(K k14, V v14) {
        this.f219719d = k14;
        this.f219720e = v14;
    }

    @Override // nm3.AbstractC55485e, java.util.Map.Entry
    public final K getKey() {
        return this.f219719d;
    }

    @Override // nm3.AbstractC55485e, java.util.Map.Entry
    public final V getValue() {
        return this.f219720e;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v14) {
        throw new UnsupportedOperationException();
    }
}
