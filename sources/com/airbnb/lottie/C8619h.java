package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.collection.C1742b1;
import androidx.collection.C1789y;
import ba.C6260c;
import ba.C6261d;
import ba.C6265h;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p205ea.C24353e;
import p315ia.C33940d;
import p315ia.C33943g;

/* compiled from: LottieComposition.java */
/* renamed from: com.airbnb.lottie.h */
/* loaded from: classes12.dex */
public class C8619h {

    /* renamed from: c */
    public Map<String, List<C24353e>> f43642c;

    /* renamed from: d */
    public Map<String, C8618g0> f43643d;

    /* renamed from: e */
    public Map<String, C6260c> f43644e;

    /* renamed from: f */
    public List<C6265h> f43645f;

    /* renamed from: g */
    public C1742b1<C6261d> f43646g;

    /* renamed from: h */
    public C1789y<C24353e> f43647h;

    /* renamed from: i */
    public List<C24353e> f43648i;

    /* renamed from: j */
    public Rect f43649j;

    /* renamed from: k */
    public float f43650k;

    /* renamed from: l */
    public float f43651l;

    /* renamed from: m */
    public float f43652m;

    /* renamed from: n */
    public boolean f43653n;

    /* renamed from: a */
    public final C8636p0 f43640a = new C8636p0();

    /* renamed from: b */
    public final HashSet<String> f43641b = new HashSet<>();

    /* renamed from: o */
    public int f43654o = 0;

    /* renamed from: a */
    public void m34847a(String str) {
        C33940d.m100966c(str);
        this.f43641b.add(str);
    }

    /* renamed from: b */
    public Rect m34848b() {
        return this.f43649j;
    }

    /* renamed from: c */
    public C1742b1<C6261d> m34849c() {
        return this.f43646g;
    }

    /* renamed from: d */
    public float m34850d() {
        return (long) ((m34851e() / this.f43652m) * 1000.0f);
    }

    /* renamed from: e */
    public float m34851e() {
        return this.f43651l - this.f43650k;
    }

    /* renamed from: f */
    public float m34852f() {
        return this.f43651l;
    }

    /* renamed from: g */
    public Map<String, C6260c> m34853g() {
        return this.f43644e;
    }

    /* renamed from: h */
    public float m34854h(float f14) {
        return C33943g.m101001i(this.f43650k, this.f43651l, f14);
    }

    /* renamed from: i */
    public float m34855i() {
        return this.f43652m;
    }

    /* renamed from: j */
    public Map<String, C8618g0> m34856j() {
        return this.f43643d;
    }

    /* renamed from: k */
    public List<C24353e> m34857k() {
        return this.f43648i;
    }

    /* renamed from: l */
    public C6265h m34858l(String str) {
        int size = this.f43645f.size();
        for (int i14 = 0; i14 < size; i14++) {
            C6265h c6265h = this.f43645f.get(i14);
            if (c6265h.m27540b(str)) {
                return c6265h;
            }
        }
        return null;
    }

    /* renamed from: m */
    public int m34859m() {
        return this.f43654o;
    }

    /* renamed from: n */
    public C8636p0 m34860n() {
        return this.f43640a;
    }

    /* renamed from: o */
    public List<C24353e> m34861o(String str) {
        return this.f43642c.get(str);
    }

    /* renamed from: p */
    public float m34862p() {
        return this.f43650k;
    }

    /* renamed from: q */
    public boolean m34863q() {
        return this.f43653n;
    }

    /* renamed from: r */
    public boolean m34864r() {
        return !this.f43643d.isEmpty();
    }

    /* renamed from: s */
    public void m34865s(int i14) {
        this.f43654o += i14;
    }

    /* renamed from: t */
    public void m34866t(Rect rect, float f14, float f15, float f16, List<C24353e> list, C1789y<C24353e> c1789y, Map<String, List<C24353e>> map, Map<String, C8618g0> map2, C1742b1<C6261d> c1742b1, Map<String, C6260c> map3, List<C6265h> list2) {
        this.f43649j = rect;
        this.f43650k = f14;
        this.f43651l = f15;
        this.f43652m = f16;
        this.f43648i = list;
        this.f43647h = c1789y;
        this.f43642c = map;
        this.f43643d = map2;
        this.f43646g = c1742b1;
        this.f43644e = map3;
        this.f43645f = list2;
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder("LottieComposition:\n");
        Iterator<C24353e> it = this.f43648i.iterator();
        while (it.hasNext()) {
            sb4.append(it.next().m72016y("\t"));
        }
        return sb4.toString();
    }

    /* renamed from: u */
    public C24353e m34867u(long j14) {
        return this.f43647h.m6284e(j14);
    }

    /* renamed from: v */
    public void m34868v(boolean z14) {
        this.f43653n = z14;
    }

    /* renamed from: w */
    public void m34869w(boolean z14) {
        this.f43640a.m34887b(z14);
    }
}
