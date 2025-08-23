package com.quantummetric.instrument.internal;

import android.view.View;
import android.webkit.WebView;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.quantummetric.instrument.internal.C19915ak;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.quantummetric.instrument.internal.da */
/* loaded from: classes11.dex */
public final class C19989da {

    /* renamed from: a */
    private static final Map<Integer, Integer> f67351a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static AbstractC19923as m56849a(Object obj, final String str, final int i14, final InterfaceC20018eb<C19967cg> interfaceC20018eb) {
        final C20042r c20042r = new C20042r();
        C19981cu c19981cu = new C19981cu(C19984cx.m56770d(), new InterfaceC19913ai() { // from class: com.quantummetric.instrument.internal.da.1
            @Override // com.quantummetric.instrument.internal.InterfaceC19913ai
            /* renamed from: a */
            public final void mo56202a() {
                AbstractC19923as abstractC19923as = (AbstractC19923as) c20042r.m57407a();
                if (abstractC19923as != null) {
                    final C19967cg c19967cg = new C19967cg(abstractC19923as);
                    C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.da.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            String strM56638b = c19967cg.m56638b();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C19989da.m56858a(str, i14, c19967cg.f67139b, strM56638b);
                            C19915ak.AnonymousClass12 anonymousClass12 = interfaceC20018eb;
                            if (anonymousClass12 != null) {
                                anonymousClass12.mo56291a(c19967cg);
                            }
                        }
                    });
                }
            }
        });
        AbstractC19923as abstractC19923asM56606a = C19966cf.m56606a(obj, c19981cu);
        c20042r.m57408a(abstractC19923asM56606a);
        c19981cu.m56724a();
        return abstractC19923asM56606a;
    }

    /* renamed from: b */
    public static String m56866b(View view) {
        if (view == null) {
            return "";
        }
        String strConcat = "q".concat(String.valueOf(view.hashCode()));
        if (view instanceof WebView) {
            String strM56880g = m56880g(view.hashCode());
            if (!C20020ed.m57232b(strM56880g)) {
                return strM56880g;
            }
        }
        return strConcat;
    }

    /* renamed from: c */
    public static String m56871c(int i14) {
        return "q".concat(String.valueOf(i14)) + "-root";
    }

    /* renamed from: d */
    public static String m56874d(int i14) {
        return "q".concat(String.valueOf(i14));
    }

    /* renamed from: e */
    public static String m56877e(int i14) {
        String strConcat = "q".concat(String.valueOf(i14));
        if (!f67351a.containsKey(Integer.valueOf(i14))) {
            return strConcat;
        }
        return strConcat + "-container";
    }

    /* renamed from: f */
    public static void m56879f(int i14) {
        f67351a.put(Integer.valueOf(i14), 0);
    }

    /* renamed from: g */
    private static String m56880g(int i14) {
        Integer num = f67351a.get(Integer.valueOf(i14));
        if (num == null) {
            num = 0;
        }
        return "q".concat(String.valueOf(i14)) + FlightsConstants.MINUS_OPERATOR + num;
    }

    /* renamed from: a */
    public static String m56850a(View view) {
        String strConcat = "q".concat(String.valueOf(view.hashCode()));
        if (C19941bi.m56493a(view)) {
            return strConcat + "-container";
        }
        if (view instanceof WebView) {
            String strM56880g = m56880g(view.hashCode());
            if (!C20020ed.m57232b(strM56880g)) {
                return strM56880g;
            }
        }
        return strConcat;
    }

    /* renamed from: b */
    public static void m56867b(int i14) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("t", AgentHeaderCreator.AGENT_DIVIDER);
        c20006dr.put("o", Integer.valueOf(i14));
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: c */
    public static String m56872c(View view) {
        if (view == null) {
            return "";
        }
        return m56850a(view) + " 0";
    }

    /* renamed from: d */
    public static void m56875d(View view) {
        if (view != null) {
            int iHashCode = view.hashCode();
            Map<Integer, Integer> map = f67351a;
            Integer num = map.get(Integer.valueOf(iHashCode));
            map.put(Integer.valueOf(iHashCode), Integer.valueOf(num != null ? num.intValue() + 1 : 0));
        }
    }

    /* renamed from: e */
    public static void m56878e(String str) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("sdk_inf", str);
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: a */
    public static String m56851a(AbstractC19923as abstractC19923as) {
        if (abstractC19923as == null) {
            return "";
        }
        boolean z14 = abstractC19923as instanceof C19968ch;
        int i14 = abstractC19923as.f66777f;
        return z14 ? m56880g(i14) : "q".concat(String.valueOf(i14));
    }

    /* renamed from: b */
    public static void m56868b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            C20011dw c20011dwM56819e = c19985cyM56806a.m56819e();
            C20006dr c20006dr = new C20006dr();
            c20006dr.put("t", Long.valueOf(jCurrentTimeMillis));
            c20006dr.put(Defaults.ABLY_VERSION_PARAM, str);
            c20011dwM56819e.m57139a("pf", (Object) c20006dr);
            C20006dr c20006dr2 = new C20006dr();
            c20006dr2.put("i", -5);
            c20006dr2.put("t", "oe");
            c20006dr2.put("tt", Long.valueOf(jCurrentTimeMillis));
            c20006dr2.put(Defaults.ABLY_VERSION_PARAM, str);
            C19985cy c19985cyM56806a2 = C19985cy.m56806a();
            if (c19985cyM56806a2.m56816b()) {
                c19985cyM56806a2.m56819e().m57136a(c20006dr2);
            }
        }
    }

    /* renamed from: c */
    public static void m56873c(String str) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("t", "rn");
        c20006dr.put(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "#".concat(String.valueOf(str)));
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: d */
    public static void m56876d(String str) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("visibility", "");
        m56859a(str, c20006dr);
    }

    /* renamed from: a */
    public static void m56852a() {
        f67351a.clear();
    }

    /* renamed from: b */
    public static void m56869b(String str, int i14, int i15) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put(C19994df.f67389ab, (-i15) + C19994df.f67397e);
        c20006dr.put(C19994df.f67388aa, (-i14) + C19994df.f67397e);
        m56859a(str, c20006dr);
    }

    /* renamed from: a */
    public static void m56853a(int i14) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i14));
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("t", "r");
        c20006dr.put("p", "<BODY");
        c20006dr.put("i", arrayList);
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: b */
    public static void m56870b(String str, String str2, String str3) {
        C20006dr c20006dr = new C20006dr();
        String strConcat = "#".concat(String.valueOf(str));
        if (!C20020ed.m57232b(str)) {
            c20006dr.put("I", strConcat);
        }
        c20006dr.put(Defaults.ABLY_VERSION_PARAM, str2);
        if (!C20020ed.m57232b(str3)) {
            c20006dr.put("ev", str3);
        }
        c20006dr.put("t", "b");
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: a */
    public static void m56854a(final AbstractC19923as abstractC19923as, final int i14, final String str) {
        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.da.2
            @Override // java.lang.Runnable
            public final void run() {
                C19989da.m56873c(C19989da.m56874d(abstractC19923as.f66777f));
                C19989da.m56858a(str, i14, (List<String>) null, new C19967cg(abstractC19923as).m56638b());
            }
        });
    }

    /* renamed from: a */
    public static void m56855a(String str) {
        if (C20020ed.m57232b(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add("<style>" + str + "</style>");
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);
        c20006dr.put("p", "<HEAD");
        c20006dr.put("i", 0);
        c20006dr.put(Defaults.ABLY_VERSION_PARAM, arrayList);
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: a */
    public static void m56856a(String str, int i14) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put(C19994df.f67389ab, i14 + C19994df.f67397e);
        m56859a(str, c20006dr);
    }

    /* renamed from: a */
    public static void m56857a(String str, int i14, int i15) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("I", "#".concat(String.valueOf(str)));
        c20006dr.put("t", "S");
        c20006dr.put("x", Integer.valueOf(i14));
        c20006dr.put("y", Integer.valueOf(i15));
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: a */
    public static void m56858a(String str, int i14, List<String> list, String str2) {
        ArrayList arrayList = new ArrayList();
        if (!str.equals("<BODY")) {
            str = "#".concat(str);
        }
        arrayList.add(str2);
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);
        c20006dr.put("p", str);
        c20006dr.put("i", Integer.valueOf(i14));
        c20006dr.put(Defaults.ABLY_VERSION_PARAM, arrayList);
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
        m56865a(list);
    }

    /* renamed from: a */
    public static void m56859a(String str, C20006dr c20006dr) {
        C20006dr c20006dr2 = new C20006dr();
        c20006dr2.put("I", "#".concat(String.valueOf(str)));
        c20006dr2.put(Defaults.ABLY_VERSION_PARAM, c20006dr);
        c20006dr2.put("t", "nsc");
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr2);
        }
    }

    /* renamed from: a */
    public static void m56860a(String str, String str2) {
        m56862a(str, "style", str2);
    }

    /* renamed from: a */
    public static void m56861a(String str, String str2, int i14) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i14));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(str2);
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("p", "#" + str + "-text");
        c20006dr.put("t", "r");
        c20006dr.put("i", arrayList);
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
        C20006dr c20006dr2 = new C20006dr();
        c20006dr2.put("p", "#" + str + "-text");
        c20006dr2.put("t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);
        c20006dr2.put("i", Integer.valueOf(i14));
        c20006dr2.put(Defaults.ABLY_VERSION_PARAM, arrayList2);
        C19985cy c19985cyM56806a2 = C19985cy.m56806a();
        if (c19985cyM56806a2.m56816b()) {
            c19985cyM56806a2.m56819e().m57136a(c20006dr2);
        }
    }

    /* renamed from: a */
    public static void m56862a(String str, String str2, String str3) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("n", str2);
        c20006dr.put("I", "#".concat(String.valueOf(str)));
        c20006dr.put(Defaults.ABLY_VERSION_PARAM, str3);
        c20006dr.put("t", "T");
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: a */
    public static void m56863a(String str, String str2, boolean z14) {
        String str3 = z14 ? "qenc" : Defaults.ABLY_VERSION_PARAM;
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("I", "#".concat(String.valueOf(str)));
        c20006dr.put(str3, str2);
        c20006dr.put("t", "C");
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: a */
    public static void m56864a(String str, Throwable th4) {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("sdk_err", str);
        if (th4 != null) {
            StringBuilder sb4 = new StringBuilder();
            StackTraceElement[] stackTrace = th4.getStackTrace();
            int iMin = Math.min(5, stackTrace.length);
            for (int i14 = 0; i14 < iMin; i14++) {
                sb4.append(stackTrace[i14]);
                sb4.append("\n");
            }
            c20006dr.put("mes", th4.getMessage());
            c20006dr.put("tr", sb4);
        }
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57136a(c20006dr);
        }
    }

    /* renamed from: a */
    public static void m56865a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            C20006dr c20006dr = new C20006dr();
            c20006dr.put("dad", str);
            C19985cy c19985cyM56806a = C19985cy.m56806a();
            if (c19985cyM56806a.m56816b()) {
                c19985cyM56806a.m56819e().m57136a(c20006dr);
            }
        }
    }
}
