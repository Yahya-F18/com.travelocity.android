package com.quantummetric.instrument.internal;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.layout.ModifierInfo;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.quantummetric.instrument.internal.C19949bq;
import com.quantummetric.instrument.internal.C20033l;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import p165d1.C21063i;

@SuppressLint({"UnsafeOptInUsageError"})
/* renamed from: com.quantummetric.instrument.internal.g */
/* loaded from: classes11.dex */
public final class C20023g {

    /* renamed from: a */
    public final boolean f67803a;

    /* renamed from: c */
    private final C19997di f67805c;

    /* renamed from: d */
    private final C19931b f67806d;

    /* renamed from: e */
    private final C19985cy f67807e;

    /* renamed from: g */
    private Timer f67809g;

    /* renamed from: f */
    private Set<d> f67808f = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: b */
    private final ConcurrentHashMap<Integer, AbstractC19924at> f67804b = new ConcurrentHashMap<>();

    /* renamed from: com.quantummetric.instrument.internal.g$a */
    public static class a implements InterfaceC19990db<Object> {

        /* renamed from: a */
        c f67832a;

        /* renamed from: b */
        private C19948bp f67833b;

        /* renamed from: c */
        private int f67834c;

        public a(C19948bp c19948bp, int i14) {
            this.f67833b = c19948bp;
            this.f67834c = i14;
        }

        @Override // com.quantummetric.instrument.internal.InterfaceC19990db
        /* renamed from: a */
        public final void mo56149a(Object obj) {
            boolean z14 = obj instanceof Integer;
            c cVar = this.f67832a;
            c cVar2 = c.PAGER_1_7;
            if (cVar == cVar2) {
                obj = Integer.valueOf(this.f67833b.f67030w * ((Integer) obj).intValue());
            }
            if (z14) {
                this.f67833b.m56527a(((Integer) obj).intValue());
            } else if (obj.getClass().getSimpleName().equals("LazyListMeasureResult")) {
                Object objM56161a = C19905aa.m56161a(obj);
                if (objM56161a instanceof Float) {
                    C19948bp c19948bp = this.f67833b;
                    int iRound = Math.round(((Float) objM56161a).floatValue());
                    boolean z15 = c19948bp.f67028u;
                    int i14 = z15 ? 0 : iRound;
                    if (!z15) {
                        iRound = 0;
                    }
                    c19948bp.f67023p += i14;
                    c19948bp.f67024q += iRound;
                    WindowCallbackC19917am.m56303a(i14, iRound);
                }
            }
            final C20023g c20023gM56837w = C19985cy.m56806a().m56837w();
            final C19948bp c19948bp2 = this.f67833b;
            final int i15 = this.f67834c;
            if (c19948bp2.f67027t) {
                c19948bp2.f67027t = false;
                C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.g.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C19948bp c19948bp3 = c19948bp2;
                        c19948bp3.f67025r = c19948bp3.f67023p;
                        c19948bp3.f67026s = c19948bp3.f67024q;
                        c19948bp3.f67027t = true;
                        C19989da.m56869b(C19989da.m56877e(i15), -C20020ed.m57222b(c19948bp2.f67023p), -C20020ed.m57222b(c19948bp2.f67024q));
                    }
                }, 70);
            }
            if ((this.f67832a == c.PAGER && ((Integer) obj).intValue() == 0) || this.f67832a == cVar2) {
                C20023g.m57282a(C19985cy.m56806a().m56837w(), this.f67833b);
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.g$b */
    public static class b implements InterfaceC19990db<Object> {

        /* renamed from: a */
        private final C19948bp f67835a;

        public b(C19948bp c19948bp) {
            this.f67835a = c19948bp;
        }

        @Override // com.quantummetric.instrument.internal.InterfaceC19990db
        /* renamed from: a */
        public final void mo56149a(Object obj) {
            if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
                return;
            }
            C20023g.m57282a(C19985cy.m56806a().m56837w(), this.f67835a);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.g$c */
    public enum c {
        PAGER,
        PAGER_1_7
    }

    /* renamed from: com.quantummetric.instrument.internal.g$d */
    public static class d {

        /* renamed from: a */
        LayoutNode f67839a;

        /* renamed from: b */
        e f67840b;

        /* renamed from: c */
        private HashMap<String, Object> f67841c;

        /* renamed from: d */
        private final int f67842d;

        public d(LayoutNode layoutNode, e eVar) {
            this.f67839a = layoutNode;
            this.f67840b = eVar;
            this.f67842d = layoutNode.hashCode();
        }

        /* renamed from: a */
        public final Object m57309a(String str) {
            HashMap<String, Object> map = this.f67841c;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }

        public final boolean equals(Object obj) {
            if (super.equals(obj)) {
                return true;
            }
            return (obj instanceof d) && ((d) obj).f67839a == this.f67839a;
        }

        public final int hashCode() {
            return this.f67842d * 31;
        }

        /* renamed from: a */
        public final void m57310a(String str, Object obj) {
            if (this.f67841c == null) {
                this.f67841c = new HashMap<>();
            }
            this.f67841c.put(str, obj);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.g$e */
    public enum e {
        NOT_READY,
        IMAGE_LOADING
    }

    public C20023g(View view, C20033l c20033l, C19931b c19931b, C19997di c19997di, C19985cy c19985cy) {
        this.f67806d = c19931b;
        this.f67805c = c19997di;
        this.f67807e = c19985cy;
        this.f67803a = m57273a(view).m57513a();
        c20033l.m57367a(new InterfaceC19990db<C20033l.a>() { // from class: com.quantummetric.instrument.internal.g.1
            @Override // com.quantummetric.instrument.internal.InterfaceC19990db
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo56149a(C20033l.a aVar) {
                C20033l.a aVar2 = aVar;
                try {
                    if (aVar2 == C20033l.a.SDK_STOP || aVar2 == C20033l.a.APP_SUSPEND) {
                        C20023g.this.m57301a();
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: d */
    public static /* synthetic */ Timer m57295d(C20023g c20023g) {
        c20023g.f67809g = null;
        return null;
    }

    /* renamed from: e */
    private void m57297e(LayoutNode layoutNode) {
        m57289b(layoutNode.hashCode());
        for (LayoutNode layoutNode2 : m57275a(layoutNode)) {
            if (layoutNode2 != null) {
                m57297e(layoutNode2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public String m57298f(LayoutNode layoutNode) {
        int iHashCode = layoutNode.hashCode();
        AbstractC19924at abstractC19924at = this.f67804b.get(Integer.valueOf(iHashCode));
        C19949bq c19949bq = abstractC19924at instanceof C19949bq ? (C19949bq) abstractC19924at : null;
        String strM56877e = C19989da.m56877e(iHashCode);
        if (c19949bq == null || (c19949bq instanceof C19948bp) || !c19949bq.m56538l()) {
            return strM56877e;
        }
        return strM56877e + FlightsConstants.MINUS_OPERATOR + c19949bq.m56537k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static int m57291c(LayoutNode layoutNode, LayoutNode layoutNode2) {
        if (layoutNode == null || layoutNode2 == null) {
            return -1;
        }
        List<LayoutNode> listM57275a = m57275a(layoutNode2);
        for (int i14 = 0; i14 < listM57275a.size(); i14++) {
            if (listM57275a.get(i14) == layoutNode) {
                return i14;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m57296d(LayoutNode layoutNode) {
        if (layoutNode != null) {
            AbstractC19924at abstractC19924at = this.f67804b.get(Integer.valueOf(layoutNode.hashCode()));
            if ((abstractC19924at instanceof C19949bq) && !((C19949bq) abstractC19924at).f67035E) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final C19949bq m57299a(int i14) {
        AbstractC19924at abstractC19924at = this.f67804b.get(Integer.valueOf(i14));
        if (abstractC19924at instanceof C19949bq) {
            return (C19949bq) abstractC19924at;
        }
        return null;
    }

    /* renamed from: a */
    private C19949bq m57272a(LayoutNode layoutNode, float f14, float f15) {
        if (layoutNode == null || !layoutNode.m14235M0()) {
            return null;
        }
        boolean zContains = layoutNode.getMeasurePolicy().toString().contains("ErrorMeasurePolicy");
        if (!zContains) {
            C21063i c21063iM57274a = layoutNode.m14235M0() ? m57274a(layoutNode.mo13975H(), true) : null;
            if (c21063iM57274a == null || c21063iM57274a.m61930o() > f14 || c21063iM57274a.m61931p() < f14 || c21063iM57274a.m61933r() > f15 || c21063iM57274a.m61924i() < f15) {
                return null;
            }
        }
        List<LayoutNode> listM57275a = m57275a(layoutNode);
        C19949bq c19949bqM57272a = null;
        for (int size = listM57275a.size() - 1; size >= 0; size--) {
            c19949bqM57272a = m57272a(listM57275a.get(size), f14, f15);
            if (c19949bqM57272a != null) {
                break;
            }
        }
        if (c19949bqM57272a == null && !zContains) {
            AbstractC19924at abstractC19924at = this.f67804b.get(Integer.valueOf(layoutNode.hashCode()));
            C19949bq c19949bq = abstractC19924at instanceof C19949bq ? (C19949bq) abstractC19924at : null;
            if (c19949bq != null && c19949bq.f67032B) {
                return c19949bq;
            }
        }
        return c19949bqM57272a;
    }

    /* renamed from: c */
    public static boolean m57294c(LayoutNode layoutNode) {
        String string = layoutNode.m14256X().toString();
        if (layoutNode.mo13974G() || layoutNode.getMeasurePolicy().getClass().getName().contains("ErrorMeasurePolicy")) {
            return string.equals("Ready") || string.equals("Idle");
        }
        return false;
    }

    /* renamed from: a */
    public final d m57300a(LayoutNode layoutNode, e eVar) {
        d dVar = new d(layoutNode, eVar);
        this.f67808f.add(dVar);
        if (this.f67809g == null) {
            Timer timer = new Timer(true);
            this.f67809g = timer;
            timer.scheduleAtFixedRate(new TimerTask() { // from class: com.quantummetric.instrument.internal.g.4
                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        Iterator it = C20023g.this.f67808f.iterator();
                        while (it.hasNext()) {
                            C20023g.m57284a(C20023g.this, (d) it.next());
                        }
                        if (!C20023g.this.f67806d.m56449a() || C20014dz.m57169b()) {
                            C20023g.this.f67809g.cancel();
                            C20023g.m57295d(C20023g.this);
                            C20023g.this.f67808f.clear();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }, DefaultTileServerConfiguration.timeout, DefaultTileServerConfiguration.timeout);
        }
        return dVar;
    }

    /* renamed from: b */
    public final C19949bq m57308b(LayoutNode layoutNode) {
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        if (layoutNodeM14301q0 != null) {
            AbstractC19924at abstractC19924at = this.f67804b.get(Integer.valueOf(layoutNodeM14301q0.hashCode()));
            if (abstractC19924at instanceof C19949bq) {
                return (C19949bq) abstractC19924at;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C20050z m57273a(View view) {
        C20050z c20050z = new C20050z();
        if (view != null) {
            try {
                c20050z.m57512a(view);
            } catch (Throwable unused) {
            }
        }
        return c20050z;
    }

    /* renamed from: a */
    public static C21063i m57274a(InterfaceC3348w interfaceC3348w, boolean z14) {
        try {
            return z14 ? C3350x.m14158c(interfaceC3348w) : C3350x.m14156a(interfaceC3348w);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    private void m57289b(int i14) {
        AbstractC19924at abstractC19924atRemove;
        if (!this.f67803a || (abstractC19924atRemove = this.f67804b.remove(Integer.valueOf(i14))) == null) {
            return;
        }
        ((C19949bq) abstractC19924atRemove).f67041x.get();
    }

    /* renamed from: a */
    public static List<LayoutNode> m57275a(LayoutNode layoutNode) {
        List<LayoutNode> list = Collections.EMPTY_LIST;
        try {
            if (C19911ag.m56197a()) {
                return layoutNode.m14317x0().m185072j();
            }
        } catch (Throwable unused) {
        }
        return list;
    }

    /* renamed from: a */
    public final void m57301a() {
        Iterator<Map.Entry<Integer, AbstractC19924at>> it = this.f67804b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, AbstractC19924at> next = it.next();
            if (next.getValue() instanceof C19949bq) {
                C19949bq c19949bq = (C19949bq) next.getValue();
                c19949bq.f67035E = true;
                if (c19949bq.f67041x.get() == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m57302a(View view, final float f14, final float f15, final boolean z14) {
        final LayoutNode layoutNodeM56372a;
        if (this.f67803a && (layoutNodeM56372a = C19930az.m56372a(view)) != null) {
            C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f67846d.m57277a(layoutNodeM56372a, f14, f15, z14);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m57277a(LayoutNode layoutNode, final float f14, final float f15, final boolean z14) {
        String str;
        final C19949bq c19949bqM57272a = m57272a(layoutNode, f14, f15);
        if (c19949bqM57272a != null) {
            str = c19949bqM57272a.f67042y;
            if (C20020ed.m57232b(str)) {
                str = c19949bqM57272a.f67031A;
            }
            if (C20020ed.m57232b(str)) {
                str = c19949bqM57272a.f67043z;
            }
        } else {
            str = "";
        }
        final String str2 = str;
        if (c19949bqM57272a == null || C20020ed.m57232b(str2)) {
            return;
        }
        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f67797d.m57280a(c19949bqM57272a, str2, f14, f15, z14);
            }
        });
    }

    /* renamed from: a */
    public final void m57303a(final LayoutNode layoutNode, final LayoutNode layoutNode2) {
        if (layoutNode == null || layoutNode2 == null || C20014dz.m57169b()) {
            return;
        }
        if (layoutNode2.getMeasurePolicy().getClass().getName().contains("ErrorMeasurePolicy")) {
            layoutNode2 = layoutNode.m14301q0();
        }
        boolean z14 = layoutNode.m14235M0() && !m57296d(layoutNode);
        boolean zM57296d = m57296d(layoutNode2);
        if (z14 && !zM57296d) {
            m57303a(layoutNode2, layoutNode2.m14301q0());
        }
        if (z14 && zM57296d) {
            C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.g.2
                @Override // java.lang.Runnable
                public final void run() {
                    int iM57291c;
                    if (C20023g.this.m57296d(layoutNode) || (iM57291c = C20023g.m57291c(layoutNode, layoutNode2)) < 0) {
                        return;
                    }
                    C19989da.m56849a(layoutNode, C20023g.this.m57298f(layoutNode2), iM57291c, (InterfaceC20018eb<C19967cg>) null);
                }
            }, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        }
    }

    /* renamed from: a */
    private void m57278a(LayoutNode layoutNode, C19948bp c19948bp) {
        AbstractC19924at abstractC19924at = this.f67804b.get(Integer.valueOf(layoutNode.hashCode()));
        C19949bq c19949bq = abstractC19924at instanceof C19949bq ? (C19949bq) abstractC19924at : null;
        if (layoutNode.m14235M0() && c19949bq != null && c19949bq.m56536c(layoutNode)) {
            C21063i c21063iM57274a = layoutNode.m14235M0() ? m57274a(layoutNode.mo13975H(), false) : null;
            if (c21063iM57274a != null) {
                c19949bq.m56533a(c21063iM57274a);
                if (c19949bq.m56538l()) {
                    List<ModifierInfo> listM14289k0 = layoutNode.m14289k0();
                    if (!listM14289k0.isEmpty()) {
                        c21063iM57274a = m57274a(listM14289k0.get(0).getCoordinates(), false);
                    }
                }
                C19989da.m56869b(C19989da.m56874d(layoutNode.hashCode()), -C20020ed.m57222b(c21063iM57274a.m61930o() - c19948bp.f67025r), -C20020ed.m57222b(c21063iM57274a.m61933r() - c19948bp.f67026s));
            }
        }
    }

    /* renamed from: a */
    public final void m57304a(C19928ax c19928ax) {
        if (c19928ax == null || !this.f67803a) {
            return;
        }
        this.f67804b.put(Integer.valueOf(c19928ax.f66777f), c19928ax.f66776e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m57279a(C19948bp c19948bp) {
        LayoutNode layoutNode = c19948bp.f67041x.get();
        if (layoutNode != null) {
            for (LayoutNode layoutNode2 : m57275a(layoutNode)) {
                if (layoutNode2 == null || !layoutNode2.getMeasurePolicy().getClass().getName().contains("ErrorMeasurePolicy")) {
                    m57278a(layoutNode2, c19948bp);
                } else {
                    Iterator<LayoutNode> it = m57275a(layoutNode2).iterator();
                    while (it.hasNext()) {
                        m57278a(it.next(), c19948bp);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m57280a(C19949bq c19949bq, String str, float f14, float f15, boolean z14) {
        String str2;
        LayoutNode layoutNode = c19949bq.f67041x.get();
        if (layoutNode != null) {
            String strM56874d = C19989da.m56874d(layoutNode.hashCode());
            if (z14) {
                C19989da.m56868b(str);
            } else {
                C19989da.m56870b(strM56874d, str, "");
            }
            this.f67805c.m56920a(layoutNode, str, c19949bq.f67042y, c19949bq.f67043z, c19949bq.f67031A, false);
            C21063i c21063iM57274a = layoutNode.m14235M0() ? m57274a(layoutNode.mo13975H(), true) : null;
            if (c21063iM57274a != null) {
                if (C20020ed.m57232b(c19949bq.f67031A)) {
                    str2 = c19949bq.f67042y;
                    if (C20020ed.m57232b(str2)) {
                        str2 = c19949bq.f67031A;
                    }
                    if (C20020ed.m57232b(str2)) {
                        str2 = c19949bq.f67043z;
                    }
                } else {
                    str2 = c19949bq.f67031A;
                }
                C19949bq c19949bqM57308b = m57308b(layoutNode);
                int iM61930o = (int) (((f14 - c21063iM57274a.m61930o()) / c21063iM57274a.m61937v()) * 100.0f);
                int iM61933r = (int) (((f15 - c21063iM57274a.m61933r()) / c21063iM57274a.m61929n()) * 100.0f);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jM56444a = this.f67806d.m56444a(jCurrentTimeMillis);
                C20006dr c20006dr = new C20006dr();
                c20006dr.put("t", "H");
                c20006dr.put("n", str2);
                c20006dr.put("PP", C20027i.m57316a(c19949bqM57308b));
                c20006dr.put("P", C20027i.m57316a(c19949bq));
                c20006dr.put("x", Integer.valueOf(iM61930o));
                c20006dr.put("y", Integer.valueOf(iM61933r));
                c20006dr.put("tc", Long.valueOf(jM56444a));
                c20006dr.put("ts", Long.valueOf(jCurrentTimeMillis));
                if (this.f67807e.m56816b()) {
                    this.f67807e.m56819e().m57138a("qc", c20006dr);
                }
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m57281a(C20023g c20023g, C19928ax c19928ax) {
        LayoutNode layoutNode = c19928ax.f66814A.get();
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        int iM57291c = m57291c(layoutNode, layoutNodeM14301q0);
        if (layoutNodeM14301q0 == null || iM57291c < 0) {
            return;
        }
        C19989da.m56854a(c19928ax, iM57291c, c20023g.m57298f(layoutNodeM14301q0));
    }

    /* renamed from: a */
    public static /* synthetic */ void m57282a(final C20023g c20023g, final C19948bp c19948bp) {
        C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f67855d.m57279a(c19948bp);
            }
        }, 70);
    }

    /* renamed from: a */
    public static /* synthetic */ void m57284a(C20023g c20023g, final d dVar) {
        final LayoutNode layoutNode = dVar.f67839a;
        if (!layoutNode.m14235M0()) {
            c20023g.f67808f.remove(dVar);
            return;
        }
        if (dVar.f67840b == e.NOT_READY) {
            if (m57294c(layoutNode)) {
                c20023g.f67808f.remove(dVar);
                final LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
                C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.g.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20023g.this.m57303a(layoutNode, layoutNodeM14301q0);
                    }
                });
                return;
            }
            return;
        }
        Object objM57309a = dVar.m57309a("COUNTER");
        int iIntValue = objM57309a instanceof Integer ? ((Integer) objM57309a).intValue() : 0;
        C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.g.6
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapM57497a;
                final C19949bq c19949bqM57299a;
                Object objM57309a2 = dVar.m57309a("PAINTER_MODIFIER");
                if (!(objM57309a2 instanceof Modifier) || (bitmapM57497a = C20049y.m57497a(layoutNode, (Modifier) objM57309a2, false)) == null || (c19949bqM57299a = C20023g.this.m57299a(layoutNode.hashCode())) == null) {
                    return;
                }
                final C20023g c20023g2 = C20023g.this;
                final LayoutNode layoutNode2 = layoutNode;
                new C19981cu(C19984cx.m56770d(), null).m56725a(bitmapM57497a, c19949bqM57299a, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.g.7
                    @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                    /* renamed from: a */
                    public final /* synthetic */ void mo56149a(String str) {
                        String str2 = str;
                        if (C20020ed.m57232b(str2)) {
                            return;
                        }
                        c19949bqM57299a.f66811n = str2;
                        String str3 = C19989da.m56877e(layoutNode2.hashCode()) + " 0";
                        C19989da.m56862a(str3, "src", str2);
                        C19989da.m56876d(str3);
                    }
                });
                C20023g.this.f67808f.remove(dVar);
            }
        });
        if (iIntValue >= 2) {
            c20023g.f67808f.remove(dVar);
        } else {
            dVar.m57310a("COUNTER", Integer.valueOf(iIntValue + 1));
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [V, com.quantummetric.instrument.internal.ax] */
    /* renamed from: a */
    public final void m57305a(HashSet<LayoutNode> hashSet) {
        HashSet hashSet2 = new HashSet();
        Iterator<LayoutNode> it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC19924at abstractC19924at = this.f67804b.get(Integer.valueOf(it.next().hashCode()));
            C19949bq c19949bq = abstractC19924at instanceof C19949bq ? (C19949bq) abstractC19924at : null;
            if (c19949bq != null) {
                C19949bq.a aVar = c19949bq.f67034D;
                C19949bq.a aVar2 = C19949bq.a.WAITING;
                if (aVar != aVar2) {
                    c19949bq.f67034D = aVar2;
                    hashSet2.add(c19949bq);
                }
            }
        }
        Iterator it4 = hashSet2.iterator();
        while (it4.hasNext()) {
            C19949bq c19949bq2 = (C19949bq) it4.next();
            c19949bq2.f67034D = C19949bq.a.AVAILABLE;
            LayoutNode layoutNode = c19949bq2.f67041x.get();
            if (layoutNode != null && layoutNode.m14235M0() && c19949bq2.mo56535b(layoutNode)) {
                final int i14 = c19949bq2 instanceof C19950br ? ((C19950br) c19949bq2).f67047p : 0;
                final C20042r c20042r = new C20042r();
                C19981cu c19981cu = new C19981cu(C19984cx.m56770d(), new InterfaceC19913ai() { // from class: com.quantummetric.instrument.internal.g.8
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.quantummetric.instrument.internal.InterfaceC19913ai
                    /* renamed from: a */
                    public final void mo56202a() {
                        final C19928ax c19928ax = (C19928ax) c20042r.f68010a;
                        if (c19928ax == null) {
                            return;
                        }
                        if (c19928ax instanceof C19929ay) {
                            C19950br c19950br = (C19950br) c19928ax.f66776e;
                            if (i14 != c19950br.f67047p) {
                                C20023g.m57281a(C20023g.this, c19928ax);
                                if (!c19950br.f67049r || c19950br.f67047p == 0) {
                                    return;
                                }
                                C19929ay c19929ay = (C19929ay) c19928ax;
                                C19950br c19950br2 = (C19950br) c19929ay.f66776e;
                                C19989da.m56863a(C19989da.m56874d(c19929ay.f66777f), C19945bm.m56502a(c19950br2, c19929ay.mo56371x()), c19950br2.mo56512b());
                                WindowCallbackC19917am.m56302a(1);
                                return;
                            }
                        }
                        final C20023g c20023g = C20023g.this;
                        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.g.9
                            @Override // java.lang.Runnable
                            public final void run() {
                                String strM56874d = C19989da.m56874d(c19928ax.f66777f);
                                C19989da.m56860a(strM56874d, new C19967cg(c19928ax).m56636a().toString());
                                if (c19928ax instanceof C19929ay) {
                                    C20001dm c20001dm = new C20001dm();
                                    ((C19929ay) c19928ax).mo56366f(c20001dm);
                                    C19989da.m56860a(strM56874d + "-text", c20001dm.toString());
                                }
                                if (c19928ax.f66818E != null) {
                                    HashMap<String, String> map = new HashMap<>();
                                    c19928ax.f66818E.m56484a(map);
                                    if (map.size() > 0) {
                                        for (Map.Entry<String, String> entry : map.entrySet()) {
                                            C19989da.m56860a(entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                            }
                        });
                    }
                });
                AbstractC19923as abstractC19923asM56622b = C19966cf.m56622b(layoutNode, c19981cu);
                if (abstractC19923asM56622b instanceof C19928ax) {
                    abstractC19923asM56622b.m56345t();
                    c20042r.f68010a = (C19928ax) abstractC19923asM56622b;
                    c19981cu.m56724a();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m57306a(List<LayoutNode> list) {
        LayoutNode next;
        while (true) {
            Iterator<LayoutNode> it = list.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next == null || !next.getMeasurePolicy().getClass().getName().contains("ErrorMeasurePolicy")) {
                    int iHashCode = next.hashCode();
                    if (!C20014dz.m57169b() && m57296d(next)) {
                        C19989da.m56873c(C19989da.m56874d(iHashCode));
                        m57297e(next);
                    }
                }
            }
            return;
            list = m57275a(next);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m57307a(com.quantummetric.instrument.internal.C19928ax r3, androidx.compose.p019ui.node.LayoutNode r4) {
        /*
            r2 = this;
            androidx.compose.ui.node.LayoutNode r4 = r4.m14301q0()     // Catch: java.lang.Throwable -> L40
            if (r4 == 0) goto L1d
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.quantummetric.instrument.internal.at> r2 = r2.f67804b     // Catch: java.lang.Throwable -> L40
            int r4 = r4.hashCode()     // Catch: java.lang.Throwable -> L40
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L40
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L40
            com.quantummetric.instrument.internal.at r2 = (com.quantummetric.instrument.internal.AbstractC19924at) r2     // Catch: java.lang.Throwable -> L40
            boolean r4 = r2 instanceof com.quantummetric.instrument.internal.C19948bp     // Catch: java.lang.Throwable -> L40
            if (r4 == 0) goto L1d
            com.quantummetric.instrument.internal.bp r2 = (com.quantummetric.instrument.internal.C19948bp) r2     // Catch: java.lang.Throwable -> L40
            goto L1e
        L1d:
            r2 = 0
        L1e:
            if (r2 == 0) goto L40
            boolean r4 = r2.m56529c()     // Catch: java.lang.Throwable -> L40
            if (r4 == 0) goto L3e
            int r4 = r3.f66780i     // Catch: java.lang.Throwable -> L40
            int r0 = r2.f67025r     // Catch: java.lang.Throwable -> L40
            double r0 = (double) r0     // Catch: java.lang.Throwable -> L40
            int r0 = com.quantummetric.instrument.internal.C20020ed.m57222b(r0)     // Catch: java.lang.Throwable -> L40
            int r4 = r4 - r0
            r3.f66780i = r4     // Catch: java.lang.Throwable -> L40
            int r4 = r3.f66779h     // Catch: java.lang.Throwable -> L40
            int r2 = r2.f67026s     // Catch: java.lang.Throwable -> L40
            double r0 = (double) r2     // Catch: java.lang.Throwable -> L40
            int r2 = com.quantummetric.instrument.internal.C20020ed.m57222b(r0)     // Catch: java.lang.Throwable -> L40
            int r4 = r4 - r2
            r3.f66779h = r4     // Catch: java.lang.Throwable -> L40
        L3e:
            r2 = 1
            return r2
        L40:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20023g.m57307a(com.quantummetric.instrument.internal.ax, androidx.compose.ui.node.LayoutNode):boolean");
    }
}
