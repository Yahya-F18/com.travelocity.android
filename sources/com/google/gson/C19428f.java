package com.google.gson;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import op3.C58184a;
import op3.C58187d;
import pp3.C60788d;
import pp3.C60797m;
import pp3.C60799o;
import sp3.C69547d;
import tp3.C73923a;

/* compiled from: GsonBuilder.java */
/* renamed from: com.google.gson.f */
/* loaded from: classes10.dex */
public final class C19428f {

    /* renamed from: a */
    public C58187d f64270a = C58187d.f231454j;

    /* renamed from: b */
    public EnumC19440r f64271b = EnumC19440r.f64294d;

    /* renamed from: c */
    public InterfaceC19426d f64272c = EnumC19425c.f64228d;

    /* renamed from: d */
    public final Map<Type, InterfaceC19429g<?>> f64273d = new HashMap();

    /* renamed from: e */
    public final List<InterfaceC19445w> f64274e = new ArrayList();

    /* renamed from: f */
    public final List<InterfaceC19445w> f64275f = new ArrayList();

    /* renamed from: g */
    public boolean f64276g = false;

    /* renamed from: h */
    public String f64277h = C19427e.f64239z;

    /* renamed from: i */
    public int f64278i = 2;

    /* renamed from: j */
    public int f64279j = 2;

    /* renamed from: k */
    public boolean f64280k = false;

    /* renamed from: l */
    public boolean f64281l = false;

    /* renamed from: m */
    public boolean f64282m = true;

    /* renamed from: n */
    public boolean f64283n = false;

    /* renamed from: o */
    public boolean f64284o = false;

    /* renamed from: p */
    public boolean f64285p = false;

    /* renamed from: q */
    public boolean f64286q = true;

    /* renamed from: r */
    public InterfaceC19443u f64287r = C19427e.f64237B;

    /* renamed from: s */
    public InterfaceC19443u f64288s = C19427e.f64238C;

    /* renamed from: t */
    public final LinkedList<InterfaceC19441s> f64289t = new LinkedList<>();

    /* renamed from: a */
    public C19428f m53933a(InterfaceC19423a interfaceC19423a) {
        Objects.requireNonNull(interfaceC19423a);
        this.f64270a = this.f64270a.m182045m(interfaceC19423a, true, false);
        return this;
    }

    /* renamed from: b */
    public final void m53934b(String str, int i14, int i15, List<InterfaceC19445w> list) {
        InterfaceC19445w interfaceC19445wM189850b;
        InterfaceC19445w interfaceC19445wM189850b2;
        boolean z14 = C69547d.f278728a;
        InterfaceC19445w interfaceC19445wM189849a = null;
        if (str != null && !str.trim().isEmpty()) {
            interfaceC19445wM189850b = C60788d.b.f241890b.m189850b(str);
            if (z14) {
                interfaceC19445wM189849a = C69547d.f278730c.m189850b(str);
                interfaceC19445wM189850b2 = C69547d.f278729b.m189850b(str);
            } else {
                interfaceC19445wM189850b2 = null;
            }
        } else {
            if (i14 == 2 || i15 == 2) {
                return;
            }
            InterfaceC19445w interfaceC19445wM189849a2 = C60788d.b.f241890b.m189849a(i14, i15);
            if (z14) {
                interfaceC19445wM189849a = C69547d.f278730c.m189849a(i14, i15);
                InterfaceC19445w interfaceC19445wM189849a3 = C69547d.f278729b.m189849a(i14, i15);
                interfaceC19445wM189850b = interfaceC19445wM189849a2;
                interfaceC19445wM189850b2 = interfaceC19445wM189849a3;
            } else {
                interfaceC19445wM189850b = interfaceC19445wM189849a2;
                interfaceC19445wM189850b2 = null;
            }
        }
        list.add(interfaceC19445wM189850b);
        if (z14) {
            list.add(interfaceC19445wM189849a);
            list.add(interfaceC19445wM189850b2);
        }
    }

    /* renamed from: c */
    public C19427e m53935c() {
        List<InterfaceC19445w> arrayList = new ArrayList<>(this.f64274e.size() + this.f64275f.size() + 3);
        arrayList.addAll(this.f64274e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f64275f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m53934b(this.f64277h, this.f64278i, this.f64279j, arrayList);
        return new C19427e(this.f64270a, this.f64272c, new HashMap(this.f64273d), this.f64276g, this.f64280k, this.f64284o, this.f64282m, this.f64283n, this.f64285p, this.f64281l, this.f64286q, this.f64271b, this.f64277h, this.f64278i, this.f64279j, new ArrayList(this.f64274e), new ArrayList(this.f64275f), arrayList, this.f64287r, this.f64288s, new ArrayList(this.f64289t));
    }

    /* renamed from: d */
    public C19428f m53936d() {
        this.f64282m = false;
        return this;
    }

    /* renamed from: e */
    public C19428f m53937e(Type type, Object obj) {
        Objects.requireNonNull(type);
        boolean z14 = obj instanceof InterfaceC19439q;
        C58184a.m182005a(z14 || (obj instanceof InterfaceC19432j) || (obj instanceof InterfaceC19429g) || (obj instanceof AbstractC19444v));
        if (obj instanceof InterfaceC19429g) {
            this.f64273d.put(type, (InterfaceC19429g) obj);
        }
        if (z14 || (obj instanceof InterfaceC19432j)) {
            this.f64274e.add(C60797m.m189914c(C73923a.get(type), obj));
        }
        if (obj instanceof AbstractC19444v) {
            this.f64274e.add(C60799o.m189919c(C73923a.get(type), (AbstractC19444v) obj));
        }
        return this;
    }

    /* renamed from: f */
    public C19428f m53938f(InterfaceC19445w interfaceC19445w) {
        Objects.requireNonNull(interfaceC19445w);
        this.f64274e.add(interfaceC19445w);
        return this;
    }

    /* renamed from: g */
    public C19428f m53939g(EnumC19425c enumC19425c) {
        return m53940h(enumC19425c);
    }

    /* renamed from: h */
    public C19428f m53940h(InterfaceC19426d interfaceC19426d) {
        Objects.requireNonNull(interfaceC19426d);
        this.f64272c = interfaceC19426d;
        return this;
    }

    /* renamed from: i */
    public C19428f m53941i() {
        this.f64283n = true;
        return this;
    }
}
