package xe0;

import androidx.collection.C1737a;
import androidx.collection.C1739a1;

/* compiled from: CachedHashCodeArrayMap.java */
/* renamed from: xe0.b */
/* loaded from: classes17.dex */
public final class C82578b<K, V> extends C1737a<K, V> {

    /* renamed from: d */
    public int f340868d;

    @Override // androidx.collection.C1739a1, java.util.Map
    public void clear() {
        this.f340868d = 0;
        super.clear();
    }

    @Override // androidx.collection.C1739a1, java.util.Map
    public int hashCode() {
        if (this.f340868d == 0) {
            this.f340868d = super.hashCode();
        }
        return this.f340868d;
    }

    @Override // androidx.collection.C1739a1, java.util.Map
    public V put(K k14, V v14) {
        this.f340868d = 0;
        return (V) super.put(k14, v14);
    }

    @Override // androidx.collection.C1739a1
    public void putAll(C1739a1<? extends K, ? extends V> c1739a1) {
        this.f340868d = 0;
        super.putAll(c1739a1);
    }

    @Override // androidx.collection.C1739a1
    public V removeAt(int i14) {
        this.f340868d = 0;
        return (V) super.removeAt(i14);
    }

    @Override // androidx.collection.C1739a1
    public V setValueAt(int i14, V v14) {
        this.f340868d = 0;
        return (V) super.setValueAt(i14, v14);
    }
}
