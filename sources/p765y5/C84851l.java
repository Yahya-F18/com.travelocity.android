package p765y5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import p765y5.C84851l;

/* compiled from: SlidingPercentile.java */
/* renamed from: y5.l */
/* loaded from: classes.dex */
public class C84851l {

    /* renamed from: h */
    public static final Comparator<b> f349438h = new Comparator() { // from class: y5.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C84851l.m267043b((C84851l.b) obj, (C84851l.b) obj2);
        }
    };

    /* renamed from: i */
    public static final Comparator<b> f349439i = new Comparator() { // from class: y5.k
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((C84851l.b) obj).f349449c, ((C84851l.b) obj2).f349449c);
        }
    };

    /* renamed from: a */
    public final int f349440a;

    /* renamed from: e */
    public int f349444e;

    /* renamed from: f */
    public int f349445f;

    /* renamed from: g */
    public int f349446g;

    /* renamed from: c */
    public final b[] f349442c = new b[5];

    /* renamed from: b */
    public final ArrayList<b> f349441b = new ArrayList<>();

    /* renamed from: d */
    public int f349443d = -1;

    /* compiled from: SlidingPercentile.java */
    /* renamed from: y5.l$b */
    public static class b {

        /* renamed from: a */
        public int f349447a;

        /* renamed from: b */
        public int f349448b;

        /* renamed from: c */
        public float f349449c;

        public b() {
        }
    }

    public C84851l(int i14) {
        this.f349440a = i14;
    }

    /* renamed from: b */
    public static /* synthetic */ int m267043b(b bVar, b bVar2) {
        return bVar.f349447a - bVar2.f349447a;
    }

    /* renamed from: c */
    public void m267044c(int i14, float f14) {
        b bVar;
        m267045d();
        int i15 = this.f349446g;
        if (i15 > 0) {
            b[] bVarArr = this.f349442c;
            int i16 = i15 - 1;
            this.f349446g = i16;
            bVar = bVarArr[i16];
        } else {
            bVar = new b();
        }
        int i17 = this.f349444e;
        this.f349444e = i17 + 1;
        bVar.f349447a = i17;
        bVar.f349448b = i14;
        bVar.f349449c = f14;
        this.f349441b.add(bVar);
        this.f349445f += i14;
        while (true) {
            int i18 = this.f349445f;
            int i19 = this.f349440a;
            if (i18 <= i19) {
                return;
            }
            int i24 = i18 - i19;
            b bVar2 = this.f349441b.get(0);
            int i25 = bVar2.f349448b;
            if (i25 <= i24) {
                this.f349445f -= i25;
                this.f349441b.remove(0);
                int i26 = this.f349446g;
                if (i26 < 5) {
                    b[] bVarArr2 = this.f349442c;
                    this.f349446g = i26 + 1;
                    bVarArr2[i26] = bVar2;
                }
            } else {
                bVar2.f349448b = i25 - i24;
                this.f349445f -= i24;
            }
        }
    }

    /* renamed from: d */
    public final void m267045d() {
        if (this.f349443d != 1) {
            Collections.sort(this.f349441b, f349438h);
            this.f349443d = 1;
        }
    }

    /* renamed from: e */
    public final void m267046e() {
        if (this.f349443d != 0) {
            Collections.sort(this.f349441b, f349439i);
            this.f349443d = 0;
        }
    }

    /* renamed from: f */
    public float m267047f(float f14) {
        m267046e();
        float f15 = f14 * this.f349445f;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f349441b.size(); i15++) {
            b bVar = this.f349441b.get(i15);
            i14 += bVar.f349448b;
            if (i14 >= f15) {
                return bVar.f349449c;
            }
        }
        if (this.f349441b.isEmpty()) {
            return Float.NaN;
        }
        return this.f349441b.get(r4.size() - 1).f349449c;
    }

    /* renamed from: g */
    public void m267048g() {
        this.f349441b.clear();
        this.f349443d = -1;
        this.f349444e = 0;
        this.f349445f = 0;
    }
}
