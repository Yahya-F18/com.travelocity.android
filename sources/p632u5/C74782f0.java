package p632u5;

import android.util.SparseArray;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.InterfaceC4190h;

/* compiled from: SpannedData.java */
/* renamed from: u5.f0 */
/* loaded from: classes.dex */
public final class C74782f0<V> {

    /* renamed from: c */
    public final InterfaceC4190h<V> f302363c;

    /* renamed from: b */
    public final SparseArray<V> f302362b = new SparseArray<>();

    /* renamed from: a */
    public int f302361a = -1;

    public C74782f0(InterfaceC4190h<V> interfaceC4190h) {
        this.f302363c = interfaceC4190h;
    }

    /* renamed from: a */
    public void m235068a(int i14, V v14) {
        if (this.f302361a == -1) {
            C4176a.m19076g(this.f302362b.size() == 0);
            this.f302361a = 0;
        }
        if (this.f302362b.size() > 0) {
            SparseArray<V> sparseArray = this.f302362b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            C4176a.m19070a(i14 >= iKeyAt);
            if (iKeyAt == i14) {
                InterfaceC4190h<V> interfaceC4190h = this.f302363c;
                SparseArray<V> sparseArray2 = this.f302362b;
                interfaceC4190h.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f302362b.append(i14, v14);
    }

    /* renamed from: b */
    public void m235069b() {
        for (int i14 = 0; i14 < this.f302362b.size(); i14++) {
            this.f302363c.accept(this.f302362b.valueAt(i14));
        }
        this.f302361a = -1;
        this.f302362b.clear();
    }

    /* renamed from: c */
    public void m235070c(int i14) {
        for (int size = this.f302362b.size() - 1; size >= 0 && i14 < this.f302362b.keyAt(size); size--) {
            this.f302363c.accept(this.f302362b.valueAt(size));
            this.f302362b.removeAt(size);
        }
        this.f302361a = this.f302362b.size() > 0 ? Math.min(this.f302361a, this.f302362b.size() - 1) : -1;
    }

    /* renamed from: d */
    public void m235071d(int i14) {
        int i15 = 0;
        while (i15 < this.f302362b.size() - 1) {
            int i16 = i15 + 1;
            if (i14 < this.f302362b.keyAt(i16)) {
                return;
            }
            this.f302363c.accept(this.f302362b.valueAt(i15));
            this.f302362b.removeAt(i15);
            int i17 = this.f302361a;
            if (i17 > 0) {
                this.f302361a = i17 - 1;
            }
            i15 = i16;
        }
    }

    /* renamed from: e */
    public V m235072e(int i14) {
        if (this.f302361a == -1) {
            this.f302361a = 0;
        }
        while (true) {
            int i15 = this.f302361a;
            if (i15 <= 0 || i14 >= this.f302362b.keyAt(i15)) {
                break;
            }
            this.f302361a--;
        }
        while (this.f302361a < this.f302362b.size() - 1 && i14 >= this.f302362b.keyAt(this.f302361a + 1)) {
            this.f302361a++;
        }
        return this.f302362b.valueAt(this.f302361a);
    }

    /* renamed from: f */
    public V m235073f() {
        return this.f302362b.valueAt(r1.size() - 1);
    }

    /* renamed from: g */
    public boolean m235074g() {
        return this.f302362b.size() == 0;
    }
}
