package p465o5;

import android.util.SparseArray;
import androidx.media3.common.util.C4185e0;

/* compiled from: TimestampAdjusterProvider.java */
/* renamed from: o5.s */
/* loaded from: classes.dex */
public final class C57002s {

    /* renamed from: a */
    public final SparseArray<C4185e0> f225936a = new SparseArray<>();

    /* renamed from: a */
    public C4185e0 m177800a(int i14) {
        C4185e0 c4185e0 = this.f225936a.get(i14);
        if (c4185e0 != null) {
            return c4185e0;
        }
        C4185e0 c4185e02 = new C4185e0(9223372036854775806L);
        this.f225936a.put(i14, c4185e02);
        return c4185e02;
    }

    /* renamed from: b */
    public void m177801b() {
        this.f225936a.clear();
    }
}
