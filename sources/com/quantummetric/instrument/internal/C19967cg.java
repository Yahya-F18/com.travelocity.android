package com.quantummetric.instrument.internal;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.cg */
/* loaded from: classes11.dex */
public final class C19967cg {

    /* renamed from: a */
    public List<C19958bz> f67138a;

    /* renamed from: b */
    public List<String> f67139b;

    /* renamed from: c */
    private final AbstractC19923as f67140c;

    public C19967cg(AbstractC19923as abstractC19923as) {
        this.f67140c = abstractC19923as;
        this.f67138a = new ArrayList();
        this.f67139b = new ArrayList();
    }

    /* renamed from: c */
    private void m56634c(C20001dm c20001dm) {
        AbstractC19923as abstractC19923as = this.f67140c;
        if (abstractC19923as != null) {
            if (abstractC19923as instanceof C19968ch) {
                C19968ch c19968ch = (C19968ch) abstractC19923as;
                C19989da.m56875d(c19968ch.f67128E.get());
                this.f67139b.add(C19989da.m56866b(c19968ch.f67128E.get()));
                AbstractC19924at abstractC19924at = c19968ch.f66776e;
                if (abstractC19924at != null) {
                    ((C19964cd) abstractC19924at).m56600c();
                }
            }
            this.f67140c.m56344s();
            c20001dm.m57019a(m56636a(), this.f67140c);
            m56632b(c20001dm);
            if (this.f67140c.m56343r()) {
                c20001dm.m57018a(this.f67140c);
            }
        }
    }

    /* renamed from: a */
    public final C20001dm m56636a() {
        C20001dm c20001dm = new C20001dm(60);
        this.f67140c.mo56337l();
        m56631a(c20001dm, this.f67140c);
        c20001dm.m57012a(C19994df.f67391ad, DevicePublicKeyStringDef.NONE, this.f67140c.m56341p() && !this.f67140c.f66778g.equals("DecorView"));
        AbstractC19923as abstractC19923as = this.f67140c;
        if (abstractC19923as instanceof C19926av) {
            return c20001dm.m57009a("background", "repeating-linear-gradient(45deg, #253343, #253343 10px, #ffffff 10px, #ffffff 20px)");
        }
        StringBuilder sb4 = new StringBuilder();
        if (abstractC19923as.f66786o != 0.0f) {
            sb4.append("rotate(");
            sb4.append(abstractC19923as.f66786o);
            sb4.append("deg) ");
        }
        if (abstractC19923as.f66787p != 1.0f) {
            sb4.append("scaleX(");
            sb4.append(abstractC19923as.f66787p);
            sb4.append(") ");
        }
        if (abstractC19923as.f66788q != 1.0f) {
            sb4.append("scaleY(");
            sb4.append(abstractC19923as.f66788q);
            sb4.append(") ");
        }
        c20001dm.m57012a(C19994df.f67392ae, (String) Integer.valueOf(this.f67140c.f66784m), this.f67140c.f66784m != 0).m57012a("transform", sb4.toString(), !r1.isEmpty());
        AbstractC19924at abstractC19924at = this.f67140c.f66776e;
        if (abstractC19924at instanceof C19958bz) {
            this.f67138a.add((C19958bz) abstractC19924at);
        }
        return c20001dm;
    }

    /* renamed from: b */
    public final String m56638b() {
        C20001dm c20001dm = new C20001dm(200);
        try {
            this.f67140c.m56330e(c20001dm);
            m56634c(c20001dm);
        } catch (Exception unused) {
        }
        return c20001dm.toString();
    }

    private C19967cg(AbstractC19923as abstractC19923as, List<C19958bz> list, List<String> list2) {
        this.f67140c = abstractC19923as;
        this.f67138a = list;
        this.f67139b = list2;
    }

    /* renamed from: b */
    private void m56632b(C20001dm c20001dm) {
        List<AbstractC19923as> listM56342q = this.f67140c.m56342q();
        if (listM56342q != null) {
            for (int i14 = 0; i14 < listM56342q.size(); i14++) {
                new C19967cg(listM56342q.get(i14), this.f67138a, this.f67139b).m56634c(c20001dm);
            }
        }
    }

    /* renamed from: c */
    private static void m56635c(C20001dm c20001dm, InterfaceC20017ea interfaceC20017ea) {
        c20001dm.m57012a(C19994df.f67366F, C20020ed.m57225b(interfaceC20017ea.mo56329e()), !(interfaceC20017ea.mo56329e() == 0 || ((interfaceC20017ea instanceof AbstractC19923as) && ((AbstractC19923as) interfaceC20017ea).f66793v.m56903a())));
        c20001dm.m57012a("opacity", (String) Float.valueOf(interfaceC20017ea.mo56331f()), interfaceC20017ea.mo56331f() < 1.0f);
        if (interfaceC20017ea.mo56332g() != 0.0f) {
            c20001dm.m57016a(interfaceC20017ea.mo56332g());
        }
        c20001dm.m57007a(interfaceC20017ea.mo56333h());
    }

    /* renamed from: a */
    public final void m56637a(C20001dm c20001dm) {
        try {
            this.f67140c.m56330e(c20001dm);
            m56634c(c20001dm);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m56631a(C20001dm c20001dm, InterfaceC20017ea interfaceC20017ea) {
        C19937be c19937be;
        m56633b(c20001dm, interfaceC20017ea);
        m56635c(c20001dm, interfaceC20017ea);
        if ((interfaceC20017ea instanceof C19926av) || !(interfaceC20017ea instanceof C19928ax) || (c19937be = ((C19928ax) interfaceC20017ea).f66818E) == null) {
            return;
        }
        m56635c(c20001dm, c19937be);
    }

    /* renamed from: b */
    private static void m56633b(C20001dm c20001dm, InterfaceC20017ea interfaceC20017ea) {
        if ((interfaceC20017ea instanceof C19928ax) && ((C19928ax) interfaceC20017ea).f66816C) {
            c20001dm.m57009a("position", "initial");
        } else {
            c20001dm.m57009a(C19994df.f67384X, (String) Integer.valueOf(interfaceC20017ea.mo56317a())).m57009a(C19994df.f67383W, (String) Integer.valueOf(interfaceC20017ea.mo56323b()));
        }
        c20001dm.m57011a(C19994df.f67388aa, Integer.valueOf(interfaceC20017ea.mo56327d()), C19994df.f67397e, interfaceC20017ea.mo56327d() != 0).m57011a(C19994df.f67389ab, Integer.valueOf(interfaceC20017ea.mo56325c()), C19994df.f67397e, interfaceC20017ea.mo56325c() != 0);
    }
}
