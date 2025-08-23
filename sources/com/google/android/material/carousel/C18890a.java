package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import hl3.C32369a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: KeylineState.java */
/* renamed from: com.google.android.material.carousel.a */
/* loaded from: classes10.dex */
public final class C18890a {

    /* renamed from: a */
    public final float f61765a;

    /* renamed from: b */
    public final List<c> f61766b;

    /* renamed from: c */
    public final int f61767c;

    /* renamed from: d */
    public final int f61768d;

    /* compiled from: KeylineState.java */
    /* renamed from: com.google.android.material.carousel.a$b */
    public static final class b {

        /* renamed from: a */
        public final float f61769a;

        /* renamed from: c */
        public c f61771c;

        /* renamed from: d */
        public c f61772d;

        /* renamed from: b */
        public final List<c> f61770b = new ArrayList();

        /* renamed from: e */
        public int f61773e = -1;

        /* renamed from: f */
        public int f61774f = -1;

        /* renamed from: g */
        public float f61775g = 0.0f;

        public b(float f14) {
            this.f61769a = f14;
        }

        /* renamed from: f */
        public static float m50379f(float f14, float f15, int i14, int i15) {
            return (f14 - (i14 * f15)) + (i15 * f15);
        }

        @NonNull
        /* renamed from: a */
        public b m50380a(float f14, float f15, float f16) {
            return m50381b(f14, f15, f16, false);
        }

        @NonNull
        /* renamed from: b */
        public b m50381b(float f14, float f15, float f16, boolean z14) {
            if (f16 <= 0.0f) {
                return this;
            }
            c cVar = new c(Float.MIN_VALUE, f14, f15, f16);
            if (z14) {
                if (this.f61771c == null) {
                    this.f61771c = cVar;
                    this.f61773e = this.f61770b.size();
                }
                if (this.f61774f != -1 && this.f61770b.size() - this.f61774f > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f16 != this.f61771c.f61779d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f61772d = cVar;
                this.f61774f = this.f61770b.size();
            } else {
                if (this.f61771c == null && cVar.f61779d < this.f61775g) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f61772d != null && cVar.f61779d > this.f61775g) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f61775g = cVar.f61779d;
            this.f61770b.add(cVar);
            return this;
        }

        @NonNull
        /* renamed from: c */
        public b m50382c(float f14, float f15, float f16, int i14) {
            return m50383d(f14, f15, f16, i14, false);
        }

        @NonNull
        /* renamed from: d */
        public b m50383d(float f14, float f15, float f16, int i14, boolean z14) {
            if (i14 > 0 && f16 > 0.0f) {
                for (int i15 = 0; i15 < i14; i15++) {
                    m50381b((i15 * f16) + f14, f15, f16, z14);
                }
            }
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C18890a m50384e() {
            if (this.f61771c == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i14 = 0; i14 < this.f61770b.size(); i14++) {
                c cVar = this.f61770b.get(i14);
                arrayList.add(new c(m50379f(this.f61771c.f61777b, this.f61769a, this.f61773e, i14), cVar.f61777b, cVar.f61778c, cVar.f61779d));
            }
            return new C18890a(this.f61769a, arrayList, this.f61773e, this.f61774f);
        }
    }

    /* compiled from: KeylineState.java */
    /* renamed from: com.google.android.material.carousel.a$c */
    public static final class c {

        /* renamed from: a */
        public final float f61776a;

        /* renamed from: b */
        public final float f61777b;

        /* renamed from: c */
        public final float f61778c;

        /* renamed from: d */
        public final float f61779d;

        public c(float f14, float f15, float f16, float f17) {
            this.f61776a = f14;
            this.f61777b = f15;
            this.f61778c = f16;
            this.f61779d = f17;
        }

        /* renamed from: a */
        public static c m50385a(c cVar, c cVar2, float f14) {
            return new c(C32369a.m95828a(cVar.f61776a, cVar2.f61776a, f14), C32369a.m95828a(cVar.f61777b, cVar2.f61777b, f14), C32369a.m95828a(cVar.f61778c, cVar2.f61778c, f14), C32369a.m95828a(cVar.f61779d, cVar2.f61779d, f14));
        }
    }

    /* renamed from: i */
    public static C18890a m50369i(C18890a c18890a, C18890a c18890a2, float f14) {
        if (c18890a.m50374d() != c18890a2.m50374d()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<c> listM50375e = c18890a.m50375e();
        List<c> listM50375e2 = c18890a2.m50375e();
        if (listM50375e.size() != listM50375e2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < c18890a.m50375e().size(); i14++) {
            arrayList.add(c.m50385a(listM50375e.get(i14), listM50375e2.get(i14), f14));
        }
        return new C18890a(c18890a.m50374d(), arrayList, C32369a.m95830c(c18890a.m50372b(), c18890a2.m50372b(), f14), C32369a.m95830c(c18890a.m50377g(), c18890a2.m50377g(), f14));
    }

    /* renamed from: j */
    public static C18890a m50370j(C18890a c18890a) {
        b bVar = new b(c18890a.m50374d());
        float f14 = c18890a.m50373c().f61777b - (c18890a.m50373c().f61779d / 2.0f);
        int size = c18890a.m50375e().size() - 1;
        while (size >= 0) {
            c cVar = c18890a.m50375e().get(size);
            bVar.m50381b((cVar.f61779d / 2.0f) + f14, cVar.f61778c, cVar.f61779d, size >= c18890a.m50372b() && size <= c18890a.m50377g());
            f14 += cVar.f61779d;
            size--;
        }
        return bVar.m50384e();
    }

    /* renamed from: a */
    public c m50371a() {
        return this.f61766b.get(this.f61767c);
    }

    /* renamed from: b */
    public int m50372b() {
        return this.f61767c;
    }

    /* renamed from: c */
    public c m50373c() {
        return this.f61766b.get(0);
    }

    /* renamed from: d */
    public float m50374d() {
        return this.f61765a;
    }

    /* renamed from: e */
    public List<c> m50375e() {
        return this.f61766b;
    }

    /* renamed from: f */
    public c m50376f() {
        return this.f61766b.get(this.f61768d);
    }

    /* renamed from: g */
    public int m50377g() {
        return this.f61768d;
    }

    /* renamed from: h */
    public c m50378h() {
        return this.f61766b.get(r1.size() - 1);
    }

    public C18890a(float f14, List<c> list, int i14, int i15) {
        this.f61765a = f14;
        this.f61766b = Collections.unmodifiableList(list);
        this.f61767c = i14;
        this.f61768d = i15;
    }
}
