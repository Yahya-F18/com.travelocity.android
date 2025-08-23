package com.google.android.material.carousel;

import com.google.android.material.carousel.C18890a;
import hl3.C32369a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ll3.InterfaceC44342a;

/* compiled from: KeylineStateList.java */
/* renamed from: com.google.android.material.carousel.b */
/* loaded from: classes10.dex */
public class C18891b {

    /* renamed from: a */
    public final C18890a f61780a;

    /* renamed from: b */
    public final List<C18890a> f61781b;

    /* renamed from: c */
    public final List<C18890a> f61782c;

    /* renamed from: d */
    public final float[] f61783d;

    /* renamed from: e */
    public final float[] f61784e;

    /* renamed from: f */
    public final float f61785f;

    /* renamed from: g */
    public final float f61786g;

    public C18891b(C18890a c18890a, List<C18890a> list, List<C18890a> list2) {
        this.f61780a = c18890a;
        this.f61781b = Collections.unmodifiableList(list);
        this.f61782c = Collections.unmodifiableList(list2);
        float f14 = list.get(list.size() - 1).m50373c().f61776a - c18890a.m50373c().f61776a;
        this.f61785f = f14;
        float f15 = c18890a.m50378h().f61776a - list2.get(list2.size() - 1).m50378h().f61776a;
        this.f61786g = f15;
        this.f61783d = m50391j(f14, list, true);
        this.f61784e = m50391j(f15, list2, false);
    }

    /* renamed from: a */
    public static int m50386a(C18890a c18890a) {
        for (int i14 = 0; i14 < c18890a.m50375e().size(); i14++) {
            if (c18890a.m50375e().get(i14).f61777b >= 0.0f) {
                return i14;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static int m50387b(C18890a c18890a, float f14) {
        for (int iM50377g = c18890a.m50377g(); iM50377g < c18890a.m50375e().size(); iM50377g++) {
            if (f14 == c18890a.m50375e().get(iM50377g).f61778c) {
                return iM50377g;
            }
        }
        return c18890a.m50375e().size() - 1;
    }

    /* renamed from: c */
    public static int m50388c(InterfaceC44342a interfaceC44342a, C18890a c18890a) {
        for (int size = c18890a.m50375e().size() - 1; size >= 0; size--) {
            if (c18890a.m50375e().get(size).f61777b <= interfaceC44342a.mo50358g()) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static int m50389d(C18890a c18890a, float f14) {
        for (int iM50372b = c18890a.m50372b() - 1; iM50372b >= 0; iM50372b--) {
            if (f14 == c18890a.m50375e().get(iM50372b).f61778c) {
                return iM50372b;
            }
        }
        return 0;
    }

    /* renamed from: e */
    public static C18891b m50390e(InterfaceC44342a interfaceC44342a, C18890a c18890a) {
        return new C18891b(c18890a, m50392k(c18890a), m50393l(interfaceC44342a, c18890a));
    }

    /* renamed from: j */
    public static float[] m50391j(float f14, List<C18890a> list, boolean z14) {
        int size = list.size();
        float[] fArr = new float[size];
        int i14 = 1;
        while (i14 < size) {
            int i15 = i14 - 1;
            C18890a c18890a = list.get(i15);
            C18890a c18890a2 = list.get(i14);
            fArr[i14] = i14 == size + (-1) ? 1.0f : fArr[i15] + ((z14 ? c18890a2.m50373c().f61776a - c18890a.m50373c().f61776a : c18890a.m50378h().f61776a - c18890a2.m50378h().f61776a) / f14);
            i14++;
        }
        return fArr;
    }

    /* renamed from: k */
    public static List<C18890a> m50392k(C18890a c18890a) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c18890a);
        int iM50386a = m50386a(c18890a);
        if (!m50394m(c18890a) && iM50386a != -1) {
            int iM50372b = (c18890a.m50372b() - 1) - iM50386a;
            float f14 = c18890a.m50373c().f61777b - (c18890a.m50373c().f61779d / 2.0f);
            for (int i14 = 0; i14 <= iM50372b; i14++) {
                C18890a c18890a2 = (C18890a) arrayList.get(arrayList.size() - 1);
                int size = c18890a.m50375e().size() - 1;
                int i15 = (iM50386a + i14) - 1;
                if (i15 >= 0) {
                    size = m50387b(c18890a2, c18890a.m50375e().get(i15).f61778c) - 1;
                }
                arrayList.add(m50397p(c18890a2, iM50386a, size, f14, (c18890a.m50372b() - i14) - 1, (c18890a.m50377g() - i14) - 1));
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public static List<C18890a> m50393l(InterfaceC44342a interfaceC44342a, C18890a c18890a) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c18890a);
        int iM50388c = m50388c(interfaceC44342a, c18890a);
        if (!m50395n(interfaceC44342a, c18890a) && iM50388c != -1) {
            int iM50377g = iM50388c - c18890a.m50377g();
            float f14 = c18890a.m50373c().f61777b - (c18890a.m50373c().f61779d / 2.0f);
            for (int i14 = 0; i14 < iM50377g; i14++) {
                C18890a c18890a2 = (C18890a) arrayList.get(arrayList.size() - 1);
                int i15 = (iM50388c - i14) + 1;
                arrayList.add(m50397p(c18890a2, iM50388c, i15 < c18890a.m50375e().size() ? m50389d(c18890a2, c18890a.m50375e().get(i15).f61778c) + 1 : 0, f14, c18890a.m50372b() + i14 + 1, c18890a.m50377g() + i14 + 1));
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public static boolean m50394m(C18890a c18890a) {
        return c18890a.m50371a().f61777b - (c18890a.m50371a().f61779d / 2.0f) <= 0.0f || c18890a.m50371a() == c18890a.m50373c();
    }

    /* renamed from: n */
    public static boolean m50395n(InterfaceC44342a interfaceC44342a, C18890a c18890a) {
        return c18890a.m50376f().f61777b + (c18890a.m50376f().f61779d / 2.0f) >= ((float) interfaceC44342a.mo50358g()) || c18890a.m50376f() == c18890a.m50378h();
    }

    /* renamed from: o */
    public static C18890a m50396o(List<C18890a> list, float f14, float[] fArr) {
        int size = list.size();
        float f15 = fArr[0];
        int i14 = 1;
        while (i14 < size) {
            float f16 = fArr[i14];
            if (f14 <= f16) {
                return C18890a.m50369i(list.get(i14 - 1), list.get(i14), C32369a.m95829b(0.0f, 1.0f, f15, f16, f14));
            }
            i14++;
            f15 = f16;
        }
        return list.get(0);
    }

    /* renamed from: p */
    public static C18890a m50397p(C18890a c18890a, int i14, int i15, float f14, int i16, int i17) {
        ArrayList arrayList = new ArrayList(c18890a.m50375e());
        arrayList.add(i15, (C18890a.c) arrayList.remove(i14));
        C18890a.b bVar = new C18890a.b(c18890a.m50374d());
        int i18 = 0;
        while (i18 < arrayList.size()) {
            C18890a.c cVar = (C18890a.c) arrayList.get(i18);
            float f15 = cVar.f61779d;
            bVar.m50381b((f15 / 2.0f) + f14, cVar.f61778c, f15, i18 >= i16 && i18 <= i17);
            f14 += cVar.f61779d;
            i18++;
        }
        return bVar.m50384e();
    }

    /* renamed from: f */
    public C18890a m50398f() {
        return this.f61780a;
    }

    /* renamed from: g */
    public C18890a m50399g() {
        return this.f61781b.get(r1.size() - 1);
    }

    /* renamed from: h */
    public C18890a m50400h() {
        return this.f61782c.get(r1.size() - 1);
    }

    /* renamed from: i */
    public C18890a m50401i(float f14, float f15, float f16) {
        float f17 = this.f61785f + f15;
        float f18 = f16 - this.f61786g;
        if (f14 < f17) {
            return m50396o(this.f61781b, C32369a.m95829b(1.0f, 0.0f, f15, f17, f14), this.f61783d);
        }
        if (f14 <= f18) {
            return this.f61780a;
        }
        return m50396o(this.f61782c, C32369a.m95829b(0.0f, 1.0f, f18, f16, f14), this.f61784e);
    }
}
