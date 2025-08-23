package com.quantummetric.instrument.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.node.LayoutNode;
import com.quantummetric.instrument.internal.C19945bm;
import com.quantummetric.instrument.internal.C20005dq;
import com.quantummetric.instrument.internal.C20023g;
import com.quantummetric.instrument.internal.C20033l;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.quantummetric.instrument.internal.cf */
/* loaded from: classes11.dex */
public final class C19966cf {

    /* renamed from: a */
    private static final Set<Integer> f67130a = new HashSet();

    /* renamed from: b */
    private static final Set<Integer> f67131b = new HashSet();

    /* renamed from: c */
    private static final Set<Integer> f67132c = new HashSet();

    /* renamed from: d */
    private static final Set<Integer> f67133d = new HashSet();

    /* renamed from: e */
    private static final Map<Integer, String> f67134e = new ConcurrentHashMap();

    /* renamed from: f */
    private static final Map<Integer, String> f67135f = new ConcurrentHashMap();

    /* renamed from: g */
    private static final Map<Integer, String> f67136g = new ConcurrentHashMap();

    /* renamed from: h */
    private static final Map<WeakReference<Object>, C20005dq.b> f67137h = new HashMap();

    /* renamed from: a */
    public static AbstractC19923as m56606a(Object obj, C19981cu c19981cu) {
        AbstractC19923as abstractC19923asM56609a = null;
        if (obj instanceof View) {
            abstractC19923asM56609a = m56612a((View) obj, (C19965ce) null, c19981cu);
        } else if (C20029j.m57339c(obj)) {
            abstractC19923asM56609a = m56609a((AbstractC19923as) null, (LayoutNode) obj, c19981cu);
        }
        Map<WeakReference<Object>, C20005dq.b> map = f67137h;
        if (map.size() > 0) {
            try {
                for (Map.Entry<WeakReference<Object>, C20005dq.b> entry : map.entrySet()) {
                    Object obj2 = entry.getKey().get();
                    C20005dq.b value = entry.getValue();
                    if (obj2 != null && value != null) {
                        m56620a(obj2, value);
                    }
                }
            } catch (Throwable unused) {
            }
            f67137h.clear();
        }
        C19985cy.m56806a().m56832r().m57368a(C20033l.a.ON_VIEW_STATES_CREATED);
        C19985cy.m56806a().m56821g().m56497a();
        return abstractC19923asM56609a;
    }

    /* renamed from: b */
    public static AbstractC19923as m56622b(Object obj, C19981cu c19981cu) {
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        AbstractC19923as abstractC19923asM56608a = null;
        if (obj instanceof View) {
            abstractC19923asM56608a = m56611a((View) obj, (AbstractC19924at) null, c19981cu);
        } else if (C20029j.m57339c(obj) && c19985cyM56806a.m56838x()) {
            abstractC19923asM56608a = m56608a((LayoutNode) obj, null, c19981cu, true);
        }
        c19985cyM56806a.m56821g().m56497a();
        return abstractC19923asM56608a;
    }

    /* renamed from: c */
    public static String m56626c(int i14) {
        return f67135f.get(Integer.valueOf(i14));
    }

    /* renamed from: d */
    public static String m56628d(int i14) {
        return f67136g.get(Integer.valueOf(i14));
    }

    /* renamed from: e */
    public static void m56630e(View view) {
        if (view != null) {
            f67133d.add(Integer.valueOf(view.hashCode()));
        }
    }

    /* renamed from: a */
    private static C19928ax m56607a(LayoutNode layoutNode, AbstractC19923as abstractC19923as, C19981cu c19981cu) {
        C20023g c20023gM56837w = C19985cy.m56806a().m56837w();
        if (!C20023g.m57294c(layoutNode)) {
            c20023gM56837w.m57300a(layoutNode, C20023g.e.NOT_READY);
            return null;
        }
        C19928ax c19928axM56608a = m56608a(layoutNode, abstractC19923as.f66776e, c19981cu, false);
        m56609a(c19928axM56608a, layoutNode, c19981cu);
        m56618a(c19928axM56608a, c19981cu);
        abstractC19923as.m56319a(c19928axM56608a);
        return c19928axM56608a;
    }

    /* renamed from: b */
    public static C19926av m56623b(View view) {
        return new C19926av(view);
    }

    /* renamed from: c */
    public static void m56627c(View view) {
        if (view != null) {
            f67131b.add(Integer.valueOf(view.hashCode()));
            f67132c.add(Integer.valueOf(view.hashCode()));
        }
    }

    /* renamed from: d */
    public static void m56629d(View view) {
        if (view != null) {
            f67131b.add(Integer.valueOf(view.hashCode()));
        }
    }

    /* renamed from: a */
    private static C19928ax m56608a(LayoutNode layoutNode, AbstractC19924at abstractC19924at, C19981cu c19981cu, boolean z14) {
        boolean z15;
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        C19943bk c19943bkM56821g = c19985cyM56806a.m56821g();
        C19949bq c19949bqM57299a = c19985cyM56806a.m56837w().m57299a(layoutNode.hashCode());
        if (c19949bqM57299a == null) {
            c19949bqM57299a = C19949bq.m56530a(layoutNode);
            c19943bkM56821g.m56499a(c19949bqM57299a);
            z15 = true;
        } else {
            c19949bqM57299a.mo56349a((Object) layoutNode);
            z15 = false;
        }
        if (abstractC19924at == null) {
            abstractC19924at = c19985cyM56806a.m56837w().m57308b(layoutNode);
        }
        if (abstractC19924at != null) {
            c19949bqM57299a.f66799b = abstractC19924at.f66799b;
            c19949bqM57299a.f66800c = abstractC19924at.f66800c;
            c19949bqM57299a.f66801d = abstractC19924at.f66801d;
            if (!c19949bqM57299a.f66802e) {
                c19949bqM57299a.f66802e = abstractC19924at.f66802e;
            }
        }
        C19928ax c19928axM56356a = C19928ax.m56356a(c19949bqM57299a, z14);
        c19928axM56356a.m56362a(c19981cu);
        if (z15) {
            c19985cyM56806a.m56837w().m57304a(c19928axM56356a);
        }
        m56619a(layoutNode, c19928axM56356a);
        if (c19949bqM57299a instanceof C19945bm.b) {
            C19945bm.m56505a((C19945bm.b) c19949bqM57299a, c19949bqM57299a.f66799b, c19949bqM57299a.f66801d, c19949bqM57299a.f66802e);
        }
        c19943bkM56821g.m56498a(c19928axM56356a);
        return c19928axM56356a;
    }

    /* renamed from: b */
    public static String m56624b(int i14) {
        return f67134e.get(Integer.valueOf(i14));
    }

    /* renamed from: a */
    private static C19928ax m56609a(AbstractC19923as abstractC19923as, LayoutNode layoutNode, C19981cu c19981cu) {
        C19928ax c19928ax;
        C19928ax c19928ax2;
        AbstractC19923as abstractC19923as2;
        C19928ax c19928axM56607a = null;
        if (layoutNode != null) {
            if (abstractC19923as instanceof C19928ax) {
                c19928ax2 = null;
                abstractC19923as2 = abstractC19923as;
            } else {
                if (abstractC19923as != null) {
                    return m56607a(layoutNode, abstractC19923as, c19981cu);
                }
                C19928ax c19928axM56608a = m56608a(layoutNode, null, c19981cu, false);
                m56618a(c19928axM56608a, c19981cu);
                c19928ax2 = c19928axM56608a;
                abstractC19923as2 = c19928axM56608a;
            }
            C19985cy.m56806a().m56837w();
            Iterator<LayoutNode> it = C20023g.m57275a(layoutNode).iterator();
            while (it.hasNext()) {
                c19928axM56607a = m56607a(it.next(), abstractC19923as2, c19981cu);
            }
            c19928ax = c19928axM56607a;
            c19928axM56607a = c19928ax2;
        } else {
            c19928ax = null;
        }
        return c19928axM56607a == null ? c19928ax : c19928axM56607a;
    }

    /* renamed from: b */
    private static void m56625b(View view, C19965ce c19965ce, C19981cu c19981cu) {
        if (view == null || c19965ce == null || c19981cu == null) {
            return;
        }
        c19965ce.mo56489a(c19981cu);
        AbstractC19924at abstractC19924at = c19965ce.f66776e;
        if (abstractC19924at instanceof C19953bu) {
            ((C19953bu) abstractC19924at).m56548a(c19981cu, null);
        }
    }

    /* renamed from: a */
    public static C19963cc m56610a(View view, C19963cc c19963cc) {
        C19963cc c19963ccM56597d = C19963cc.m56597d(view);
        m56617a(view, c19963ccM56597d, c19963cc);
        C19915ak.m56212a(view.hashCode(), c19963ccM56597d);
        return c19963ccM56597d;
    }

    /* renamed from: a */
    private static C19965ce m56611a(View view, AbstractC19924at abstractC19924at, C19981cu c19981cu) {
        C19965ce c19965ceM56601a;
        C19943bk c19943bkM56821g = C19985cy.m56806a().m56821g();
        if (view != null) {
            C19963cc c19963cc = C19915ak.m56211a().get(Integer.valueOf(view.hashCode()));
            if (c19963cc != null) {
                c19963cc.mo56349a(view);
                c19965ceM56601a = C19965ce.m56601a(c19963cc);
            } else {
                C19963cc c19963ccM56597d = C19963cc.m56597d(view);
                m56617a(view, c19963ccM56597d, abstractC19924at);
                C19915ak.m56212a(view.hashCode(), c19963ccM56597d);
                c19965ceM56601a = C19965ce.m56601a(c19963ccM56597d);
                m56619a(view, c19965ceM56601a);
                c19943bkM56821g.m56499a(c19963ccM56597d);
            }
            m56625b(view, c19965ceM56601a, c19981cu);
        } else {
            c19965ceM56601a = null;
        }
        c19943bkM56821g.m56498a(c19965ceM56601a);
        return c19965ceM56601a;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[Catch: Exception -> 0x00b3, TryCatch #0 {Exception -> 0x00b3, blocks: (B:3:0x0004, B:5:0x000a, B:8:0x001d, B:10:0x0025, B:12:0x003b, B:13:0x003f, B:16:0x0046, B:18:0x004c, B:20:0x0058, B:25:0x006b, B:27:0x006f, B:29:0x0078), top: B:45:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.quantummetric.instrument.internal.C19965ce m56612a(android.view.View r4, com.quantummetric.instrument.internal.C19965ce r5, com.quantummetric.instrument.internal.C19981cu r6) {
        /*
            com.quantummetric.instrument.internal.cy r0 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            boolean r1 = m56621a(r4)     // Catch: java.lang.Exception -> Lb3
            if (r1 == 0) goto L1b
            com.quantummetric.instrument.internal.av r6 = new com.quantummetric.instrument.internal.av     // Catch: java.lang.Exception -> Lb3
            r6.<init>(r4)     // Catch: java.lang.Exception -> Lb3
            int r4 = r4.hashCode()     // Catch: java.lang.Exception -> Lb3
            com.quantummetric.instrument.internal.at r0 = r6.f66776e     // Catch: java.lang.Exception -> Lb3
            com.quantummetric.instrument.internal.cc r0 = (com.quantummetric.instrument.internal.C19963cc) r0     // Catch: java.lang.Exception -> Lb3
            com.quantummetric.instrument.internal.C19915ak.m56212a(r4, r0)     // Catch: java.lang.Exception -> Lb3
            return r6
        L1b:
            if (r5 != 0) goto L3f
            android.view.ViewParent r1 = r4.getParent()     // Catch: java.lang.Exception -> Lb3
            boolean r1 = r1 instanceof android.view.View     // Catch: java.lang.Exception -> Lb3
            if (r1 == 0) goto L3a
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.quantummetric.instrument.internal.cc> r1 = com.quantummetric.instrument.internal.C19915ak.f66585c     // Catch: java.lang.Exception -> Lb3
            android.view.ViewParent r2 = r4.getParent()     // Catch: java.lang.Exception -> Lb3
            int r2 = r2.hashCode()     // Catch: java.lang.Exception -> Lb3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> Lb3
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Exception -> Lb3
            com.quantummetric.instrument.internal.at r1 = (com.quantummetric.instrument.internal.AbstractC19924at) r1     // Catch: java.lang.Exception -> Lb3
            goto L3b
        L3a:
            r1 = 0
        L3b:
            com.quantummetric.instrument.internal.ce r5 = m56611a(r4, r1, r6)     // Catch: java.lang.Exception -> Lb3
        L3f:
            boolean r1 = r4 instanceof android.view.ViewGroup     // Catch: java.lang.Exception -> Lb3
            r2 = 0
            if (r1 == 0) goto L6a
            if (r5 == 0) goto L6a
            com.quantummetric.instrument.internal.at r1 = r5.f66776e     // Catch: java.lang.Exception -> Lb3
            boolean r3 = r1 instanceof com.quantummetric.instrument.internal.C19963cc     // Catch: java.lang.Exception -> Lb3
            if (r3 == 0) goto L6a
            com.quantummetric.instrument.internal.cc r1 = (com.quantummetric.instrument.internal.C19963cc) r1     // Catch: java.lang.Exception -> Lb3
            java.lang.ref.WeakReference<android.graphics.drawable.Drawable> r3 = r1.f67123F     // Catch: java.lang.Exception -> Lb3
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Exception -> Lb3
            boolean r3 = r3 instanceof com.quantummetric.instrument.internal.C19921aq     // Catch: java.lang.Exception -> Lb3
            if (r3 == 0) goto L65
            java.lang.ref.WeakReference<android.graphics.drawable.Drawable> r1 = r1.f67123F     // Catch: java.lang.Exception -> Lb3
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Exception -> Lb3
            com.quantummetric.instrument.internal.aq r1 = (com.quantummetric.instrument.internal.C19921aq) r1     // Catch: java.lang.Exception -> Lb3
            boolean r1 = r1.m56316f()     // Catch: java.lang.Exception -> Lb3
            goto L66
        L65:
            r1 = r2
        L66:
            if (r1 != 0) goto L6a
            r1 = 1
            goto L6b
        L6a:
            r1 = r2
        L6b:
            boolean r3 = r5 instanceof com.quantummetric.instrument.internal.C19930az     // Catch: java.lang.Exception -> Lb3
            if (r3 == 0) goto L8b
            r0.m56812a(r4)     // Catch: java.lang.Exception -> Lb3
            boolean r4 = r0.m56838x()     // Catch: java.lang.Exception -> Lb3
            if (r4 == 0) goto Lb3
            r4 = r5
            com.quantummetric.instrument.internal.az r4 = (com.quantummetric.instrument.internal.C19930az) r4     // Catch: java.lang.Exception -> Lb3
            java.lang.ref.WeakReference<android.view.View> r0 = r4.f67128E
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            androidx.compose.ui.node.LayoutNode r0 = com.quantummetric.instrument.internal.C19930az.m56372a(r0)
            m56609a(r4, r0, r6)
            goto Lb3
        L8b:
            if (r1 == 0) goto Lb3
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
        L8f:
            int r0 = r4.getChildCount()
            if (r2 >= r0) goto Lb3
            android.view.View r0 = r4.getChildAt(r2)
            if (r0 == 0) goto Lb0
            android.view.ViewParent r1 = r0.getParent()
            if (r1 != r4) goto Lb0
            com.quantummetric.instrument.internal.at r1 = r5.f66776e
            com.quantummetric.instrument.internal.ce r1 = m56611a(r0, r1, r6)
            if (r1 == 0) goto Lb0
            com.quantummetric.instrument.internal.ce r0 = m56612a(r0, r1, r6)
            r5.m56319a(r0)
        Lb0:
            int r2 = r2 + 1
            goto L8f
        Lb3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19966cf.m56612a(android.view.View, com.quantummetric.instrument.internal.ce, com.quantummetric.instrument.internal.cu):com.quantummetric.instrument.internal.ce");
    }

    /* renamed from: a */
    public static void m56613a() {
        f67130a.clear();
        f67131b.clear();
        f67132c.clear();
        f67133d.clear();
        f67134e.clear();
        f67135f.clear();
        f67136g.clear();
    }

    /* renamed from: a */
    public static void m56614a(int i14) {
        f67130a.add(Integer.valueOf(i14));
    }

    /* renamed from: a */
    public static void m56615a(int i14, String str) {
        f67136g.put(Integer.valueOf(i14), str);
    }

    /* renamed from: a */
    public static void m56616a(int i14, String str, String str2) {
        f67134e.put(Integer.valueOf(i14), str);
        if (C20020ed.m57232b(str2)) {
            return;
        }
        f67135f.put(Integer.valueOf(i14), str2);
    }

    /* renamed from: a */
    private static void m56617a(View view, C19963cc c19963cc, AbstractC19924at abstractC19924at) {
        C20005dq.b bVarM57054a;
        int iHashCode = view.hashCode();
        Set<Integer> set = f67131b;
        if ((!set.isEmpty() || !f67133d.isEmpty()) && !c19963cc.f66799b) {
            c19963cc.f66799b = set.contains(Integer.valueOf(iHashCode));
            c19963cc.f66801d = f67133d.contains(Integer.valueOf(iHashCode));
        }
        if (f67132c.contains(Integer.valueOf(iHashCode))) {
            c19963cc.f66800c = true;
        }
        c19963cc.m56347a(abstractC19924at);
        if (c19963cc.f66799b || !(view instanceof ViewGroup) || (bVarM57054a = C19985cy.m56806a().m56834t().m57054a(c19963cc)) == null) {
            return;
        }
        c19963cc.m56348a(bVarM57054a);
    }

    /* renamed from: a */
    private static void m56618a(C19928ax c19928ax, C19981cu c19981cu) {
        if (c19928ax instanceof C19933ba) {
            C19933ba c19933ba = (C19933ba) c19928ax;
            View viewM56540c = ((C19951bs) c19933ba.f66776e).m56540c();
            if (viewM56540c != null) {
                c19933ba.m56322a(true);
            }
            if (viewM56540c != null) {
                C19965ce c19965ceM56611a = m56611a(viewM56540c, c19928ax.f66776e, c19981cu);
                m56612a(viewM56540c, c19965ceM56611a, c19981cu);
                c19928ax.m56319a(c19965ceM56611a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static void m56619a(Object obj, AbstractC19923as abstractC19923as) {
        if ((abstractC19923as instanceof C19945bm.a) && C19985cy.m56806a().m56834t().m57070b()) {
            try {
                C19985cy.m56806a().m56834t().m57059a(obj, ((C19945bm.a) abstractC19923as).mo56371x(), f67137h);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m56620a(Object obj, C20005dq.b bVar) {
        if (obj == null) {
            return;
        }
        int iHashCode = obj.hashCode();
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        C19963cc c19963ccM57299a = obj instanceof View ? C19915ak.m56211a().get(Integer.valueOf(iHashCode)) : c19985cyM56806a.m56838x() ? c19985cyM56806a.m56837w().m57299a(iHashCode) : null;
        if (c19963ccM57299a == null) {
            return;
        }
        c19963ccM57299a.m56348a(bVar);
        if (!(obj instanceof ViewGroup)) {
            if (C20029j.f67881d && C20029j.m57339c(obj)) {
                C19985cy.m56806a().m56837w();
                Iterator<LayoutNode> it = C20023g.m57275a((LayoutNode) obj).iterator();
                while (it.hasNext()) {
                    m56620a(it.next(), bVar);
                }
                return;
            }
            return;
        }
        int i14 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) obj;
            if (i14 >= viewGroup.getChildCount()) {
                return;
            }
            m56620a(viewGroup.getChildAt(i14), bVar);
            i14++;
        }
    }

    /* renamed from: a */
    public static boolean m56621a(View view) {
        if (view == null) {
            return false;
        }
        Set<Integer> set = f67130a;
        boolean zContains = set.contains(Integer.valueOf(view.hashCode()));
        if (zContains || !C19985cy.m56806a().m56834t().m57064a(view)) {
            return zContains;
        }
        set.add(Integer.valueOf(view.hashCode()));
        return true;
    }
}
