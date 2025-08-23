package p769y9;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p174da.C21396h;
import p174da.C21402n;

/* compiled from: MaskKeyframeAnimation.java */
/* renamed from: y9.h */
/* loaded from: classes12.dex */
public class C85100h {

    /* renamed from: a */
    public final List<AbstractC85093a<C21402n, Path>> f350347a;

    /* renamed from: b */
    public final List<AbstractC85093a<Integer, Integer>> f350348b;

    /* renamed from: c */
    public final List<C21396h> f350349c;

    public C85100h(List<C21396h> list) {
        this.f350349c = list;
        this.f350347a = new ArrayList(list.size());
        this.f350348b = new ArrayList(list.size());
        for (int i14 = 0; i14 < list.size(); i14++) {
            this.f350347a.add(list.get(i14).m62810b().mo32148i());
            this.f350348b.add(list.get(i14).m62811c().mo32148i());
        }
    }

    /* renamed from: a */
    public List<AbstractC85093a<C21402n, Path>> m267582a() {
        return this.f350347a;
    }

    /* renamed from: b */
    public List<C21396h> m267583b() {
        return this.f350349c;
    }

    /* renamed from: c */
    public List<AbstractC85093a<Integer, Integer>> m267584c() {
        return this.f350348b;
    }
}
