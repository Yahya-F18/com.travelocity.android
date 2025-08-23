package com.quantummetric.instrument.internal;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.quantummetric.instrument.internal.C20015e;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.quantummetric.instrument.internal.i */
/* loaded from: classes11.dex */
public final class C20027i {

    /* renamed from: a */
    static final Map<String, String> f67857a;

    /* renamed from: b */
    static List<String> f67858b = null;

    /* renamed from: c */
    private static String f67859c = "";

    /* renamed from: com.quantummetric.instrument.internal.i$a */
    public static abstract class a {

        /* renamed from: a */
        protected String f67860a;

        /* renamed from: b */
        protected String f67861b;

        /* renamed from: c */
        protected Map<String, String> f67862c;

        /* renamed from: d */
        protected String f67863d;

        /* renamed from: e */
        protected String f67864e;

        /* renamed from: f */
        protected String f67865f;

        /* renamed from: g */
        protected int f67866g;

        /* renamed from: h */
        protected int f67867h;

        /* renamed from: j */
        protected boolean f67869j;

        /* renamed from: k */
        protected boolean f67870k;

        /* renamed from: l */
        protected boolean f67871l;

        /* renamed from: i */
        protected int f67868i = -1;

        /* renamed from: m */
        private TreeMap<String, String> f67872m = new TreeMap<>();

        /* renamed from: n */
        private TreeSet<String> f67873n = new TreeSet<>();

        /* renamed from: a */
        public final void m57324a(C20001dm c20001dm) {
            c20001dm.m57013a(">", !c20001dm.m57022a()).m57008a((C20001dm) "div");
            boolean zM57232b = C20020ed.m57232b(this.f67860a);
            if (!zM57232b) {
                this.f67872m.put("id", this.f67860a);
            }
            if (this.f67871l || zM57232b) {
                this.f67872m.put(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, this.f67861b);
            }
            Map<String, String> map = this.f67862c;
            if (map != null) {
                this.f67872m.putAll(map);
            }
            if (!C20020ed.m57232b(this.f67863d)) {
                this.f67872m.put("activity", this.f67863d);
            }
            if (!C20020ed.m57232b(this.f67865f)) {
                this.f67872m.put("fragment", this.f67865f);
            }
            if (!C20020ed.m57232b(this.f67864e)) {
                this.f67872m.put("custom-page", this.f67864e);
            }
            int i14 = this.f67868i;
            if (i14 >= 0) {
                this.f67872m.put("ind", Integer.toString(i14));
            }
            if (!this.f67869j) {
                int i15 = this.f67866g;
                boolean z14 = i15 >= 0;
                if (z14 && !this.f67871l) {
                    z14 = i15 > 0;
                }
                if (z14) {
                    this.f67873n.add(":nth-child(" + (i15 + 1) + ")");
                }
                if (this.f67871l) {
                    if (this.f67867h - 1 == this.f67866g) {
                        this.f67873n.add(":last-child");
                    }
                    if (this.f67867h == 1) {
                        this.f67873n.add(":only-child");
                    }
                }
            }
            for (Map.Entry<String, String> entry : this.f67872m.entrySet()) {
                String value = entry.getValue();
                if (this.f67871l) {
                    if (C20027i.f67858b.contains("data-".concat(String.valueOf(entry.getKey())))) {
                        for (Map.Entry<String, String> entry2 : C20027i.f67857a.entrySet()) {
                            value = value.replace(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
                C20027i.m57318a(c20001dm, entry.getKey(), value);
            }
            Iterator<String> it = this.f67873n.iterator();
            while (it.hasNext()) {
                c20001dm.m57008a((C20001dm) it.next());
            }
            if (this.f67870k) {
                c20001dm.m57008a((C20001dm) ">div");
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.i$b */
    public static class b extends a {
        public b(View view, boolean z14) {
            boolean z15;
            C20015e c20015e;
            this.f67871l = z14;
            this.f67860a = C20020ed.m57195a(view);
            this.f67861b = view.getClass().getSimpleName();
            int iHashCode = view.hashCode();
            C19963cc c19963cc = C19915ak.m56211a().get(Integer.valueOf(iHashCode));
            if (c19963cc != null && (c20015e = c19963cc.f67125H) != null) {
                HashMap map = new HashMap();
                for (C20015e.a aVar : C20015e.a.values()) {
                    String strName = aVar.name();
                    String strOptString = c20015e.optString(strName);
                    if (!C20020ed.m57232b(strOptString)) {
                        map.put("rn-".concat(String.valueOf(strName)), strOptString);
                    }
                }
                this.f67862c = map;
            }
            this.f67863d = C19966cf.m56624b(iHashCode);
            this.f67864e = C19966cf.m56626c(iHashCode);
            this.f67865f = C19966cf.m56628d(iHashCode);
            this.f67866g = C20020ed.m57256h(view);
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                this.f67867h = ((ViewGroup) parent).getChildCount();
                C19963cc c19963cc2 = C19915ak.m56211a().get(Integer.valueOf(parent.hashCode()));
                if (c19963cc2 != null && c19963cc2.mo56551c_()) {
                    this.f67866g++;
                    this.f67867h++;
                }
                z15 = c19963cc2 instanceof C19961ca;
            } else {
                z15 = false;
            }
            int i14 = c19963cc != null ? c19963cc.f67124G : -1;
            this.f67868i = i14;
            this.f67869j = i14 >= 0 || z15;
            this.f67870k = C19941bi.m56493a(view);
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("&", "&amp;");
        linkedHashMap.put("\"", "&quot;");
        linkedHashMap.put(">", "&lt;");
        linkedHashMap.put(":", "&#58;");
        linkedHashMap.put("§", "&sect;");
        linkedHashMap.put("[", "&#91;");
        linkedHashMap.put("]", "&#93;");
        f67857a = Collections.unmodifiableMap(linkedHashMap);
        f67858b = Arrays.asList("data-id", "data-c", "data-activity", "data-custom-page", "data-fragment", "data-ind", "data-rn-l", "data-rn-w", "data-rn-p", "data-rn-c", "data-role");
    }

    /* renamed from: a */
    public static String m57314a() {
        return "div{pointer-events:none;}iframe,div,.bi{position:absolute;width:calc(var(--w)*1px);height:calc(var(--h)*1px);background-color:var(--bc);--bc:rgb(0,0,0,0);border-radius:calc(var(--br,0)*1px);--br:0;display:var(--d,block);z-index:var(--z);--z:0;top:0px;left:0px;}div{box-sizing:border-box;}.p{overflow:hidden}.t{height:100%;width:100%;overflow:hidden;display:flex;position:relative;align-items:center;font-size:calc(var(--fs)*1px);}.wtc{color:rgb(255,255,255);}.btc{color:rgb(0,0,0);}.wbc{--bc:white;}.bbc{--bc:black;}.i{object-fit:contain;position:absolute;}div::-webkit-scrollbar{display:none;}.s{width:100%;height:100%;}.sl{white-space:nowrap}@-webkit-keyframes spin{0%{-webkit-transform:rotate(0deg);} 100%{-webkit-transform:rotate(360deg);}}.pb{-webkit-animation:spin 2s cubic-bezier(0.4, 0, 0.2, 1) infinite;border-radius:50%;}.tat{margin-bottom:auto;}.tavc{margin-bottom:auto;margin-top:auto}.tab{margin-top:auto;}.tal{margin-right:auto;text-align:left}.tahc{margin-right:auto;margin-left:auto;text-align:center}.tar{margin-left:auto;text-align:right;}.cl{pointer-events:all;}@keyframes shimmer { to { background-position-x: 0% } }" + f67859c;
    }

    /* renamed from: b */
    public static String m57321b() {
        return "background: linear-gradient(to right, #eee, #fafafa, #eee);background-size: 300%;background-position-x: 100%;animation: shimmer 1s infinite linear;";
    }

    /* renamed from: c */
    public static String m57323c() {
        return "box-shadow:0 2px 2px 0 rgba(0, 0, 0, 0.2), 0 2px 6px 0 rgba(0, 0, 0, 0.19);";
    }

    /* renamed from: a */
    public static String m57315a(View view) {
        C20001dm c20001dm = new C20001dm();
        m57317a(view, c20001dm, 3, 0, false);
        return c20001dm.toString();
    }

    /* renamed from: b */
    public static String m57322b(View view) {
        C20001dm c20001dm = new C20001dm();
        m57317a(view, c20001dm, 100, 0, true);
        return c20001dm.toString();
    }

    /* renamed from: a */
    public static String m57316a(C19949bq c19949bq) {
        String str;
        C20001dm c20001dmM57008a;
        String str2;
        C20001dm c20001dm = new C20001dm();
        if (c19949bq != null) {
            if (!C20020ed.m57232b(c19949bq.f67042y)) {
                str = c19949bq.f67042y;
                c20001dmM57008a = c20001dm.m57008a((C20001dm) "[data-");
                str2 = "id";
            } else if (!C20020ed.m57232b(c19949bq.f67043z)) {
                str = c19949bq.f67043z;
                c20001dmM57008a = c20001dm.m57008a((C20001dm) "[data-");
                str2 = "role";
            }
            c20001dmM57008a.m57008a((C20001dm) str2).m57008a((C20001dm) "=\"").m57008a((C20001dm) str).m57008a((C20001dm) "\"]");
        }
        return c20001dm.toString();
    }

    /* renamed from: a */
    private static void m57317a(View view, C20001dm c20001dm, int i14, int i15, boolean z14) {
        int i16 = i15 + 1;
        if (i15 >= i14 || view == null) {
            return;
        }
        if (i16 <= i14 && (view.getParent() instanceof View)) {
            m57317a((View) view.getParent(), c20001dm, i14, i16, z14);
        }
        new b(view, z14).m57324a(c20001dm);
    }

    /* renamed from: a */
    public static void m57318a(C20001dm c20001dm, String str, String str2) {
        c20001dm.m57008a((C20001dm) "[data-").m57008a((C20001dm) str).m57008a((C20001dm) "=\"").m57008a((C20001dm) str2).m57008a((C20001dm) "\"]");
    }

    /* renamed from: a */
    public static void m57319a(String str) {
        f67859c = str;
    }

    /* renamed from: a */
    public static void m57320a(List<String> list) {
        f67858b = list;
    }
}
