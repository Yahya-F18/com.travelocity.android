package com.quantummetric.instrument.internal;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.dq */
/* loaded from: classes11.dex */
public final class C20005dq {

    /* renamed from: a */
    public static boolean f67621a = false;

    /* renamed from: b */
    public static boolean f67622b = false;

    /* renamed from: c */
    private static boolean f67623c = false;

    /* renamed from: d */
    private static boolean f67624d = false;

    /* renamed from: e */
    private static boolean f67625e = false;

    /* renamed from: f */
    private final C19985cy f67626f;

    /* renamed from: g */
    private final C19931b f67627g;

    /* renamed from: r */
    private boolean f67638r;

    /* renamed from: s */
    private boolean f67639s;

    /* renamed from: t */
    private boolean f67640t = true;

    /* renamed from: u */
    private boolean f67641u = false;

    /* renamed from: v */
    private boolean f67642v = false;

    /* renamed from: w */
    private boolean f67643w = false;

    /* renamed from: h */
    private ConcurrentHashMap<String, b> f67628h = new ConcurrentHashMap<>();

    /* renamed from: i */
    private ConcurrentHashMap<String, a> f67629i = new ConcurrentHashMap<>();

    /* renamed from: j */
    private ConcurrentHashMap<Integer, String> f67630j = new ConcurrentHashMap<>();

    /* renamed from: m */
    private List<String> f67633m = new CopyOnWriteArrayList();

    /* renamed from: n */
    private List<String> f67634n = new CopyOnWriteArrayList();

    /* renamed from: q */
    private List<String> f67637q = new CopyOnWriteArrayList();

    /* renamed from: o */
    private List<String> f67635o = new ArrayList();

    /* renamed from: p */
    private List<String> f67636p = new ArrayList();

    /* renamed from: k */
    private List<b> f67631k = new CopyOnWriteArrayList();

    /* renamed from: l */
    private List<b> f67632l = new CopyOnWriteArrayList();

    /* renamed from: com.quantummetric.instrument.internal.dq$a */
    public static class a {

        /* renamed from: a */
        String f67644a;

        /* renamed from: b */
        String f67645b;

        /* renamed from: c */
        String f67646c;

        /* renamed from: d */
        boolean f67647d;

        public a(String str, String str2, String str3, boolean z14) {
            this.f67644a = str;
            this.f67645b = str2;
            this.f67646c = str3;
            this.f67647d = z14;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.dq$b */
    public static class b {

        /* renamed from: a */
        String f67648a;

        /* renamed from: b */
        String f67649b;

        /* renamed from: c */
        String f67650c;

        /* renamed from: d */
        String f67651d;

        /* renamed from: e */
        String f67652e;

        /* renamed from: f */
        int[] f67653f;

        /* renamed from: g */
        public boolean f67654g;

        /* renamed from: h */
        public boolean f67655h;

        /* renamed from: i */
        public boolean f67656i;

        /* renamed from: j */
        C20015e f67657j;

        /* renamed from: k */
        private String f67658k;

        public b() {
            this.f67658k = "";
        }

        /* renamed from: a */
        public final void m57075a(b bVar) {
            if (this.f67656i || bVar == null) {
                return;
            }
            this.f67656i = bVar.f67656i;
            boolean z14 = true;
            this.f67654g = this.f67654g || bVar.f67654g;
            if (!this.f67655h && !bVar.f67655h) {
                z14 = false;
            }
            this.f67655h = z14;
        }

        @NonNull
        public final String toString() {
            return this.f67658k;
        }

        public b(JSONObject jSONObject) {
            this.f67658k = "";
            this.f67648a = jSONObject.optString("r_id");
            this.f67649b = jSONObject.optString("c_id");
            this.f67650c = jSONObject.optString("c_class");
            this.f67651d = jSONObject.optString("activity");
            this.f67652e = jSONObject.optString("regex");
            this.f67653f = C20020ed.m57259i(jSONObject.optString("path"));
            this.f67654g = jSONObject.optBoolean("enc");
            boolean zOptBoolean = jSONObject.optBoolean("white");
            this.f67655h = zOptBoolean;
            this.f67656i = (this.f67654g || zOptBoolean) ? false : true;
            if (C19994df.f67404l) {
                this.f67657j = C20015e.m57172a(jSONObject);
            }
            if (C19994df.f67408p) {
                this.f67658k = jSONObject.toString().replace("\"", "'");
            }
        }
    }

    public C20005dq(C19985cy c19985cy, C19931b c19931b) {
        this.f67626f = c19985cy;
        this.f67627g = c19931b;
    }

    /* renamed from: a */
    public final b m57052a(View view, String str) {
        b bVar = this.f67628h.get(str);
        if (!(bVar != null ? !C20020ed.m57232b(bVar.f67649b) ? m57050a(view, bVar.f67649b, true) : !C20020ed.m57232b(bVar.f67650c) ? m57050a(view, bVar.f67650c, false) : !C20020ed.m57232b(bVar.f67651d) ? this.f67627g.m56458e(bVar.f67651d) : true : false)) {
            bVar = null;
        }
        if (bVar != null) {
            m57058a((Object) view, bVar.toString());
        }
        return bVar;
    }

    /* renamed from: b */
    public final b m57067b(C19963cc c19963cc) {
        b next;
        if (c19963cc == null || c19963cc.f67125H == null) {
            next = null;
        } else {
            Iterator<b> it = this.f67632l.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (m57051a(next, c19963cc)) {
                    break;
                }
            }
            next = null;
        }
        if (next != null) {
            m57058a((Object) c19963cc.f67122E.get(), next.toString());
        }
        return next;
    }

    /* renamed from: c */
    public final boolean m57073c() {
        return this.f67639s;
    }

    /* renamed from: a */
    public final b m57053a(AbstractC19924at abstractC19924at, String str, String str2) {
        return m57048a(abstractC19924at, str, str2, this.f67633m);
    }

    /* renamed from: b */
    public final b m57068b(String str) {
        b bVar = this.f67628h.get(str);
        if (bVar == null) {
            return null;
        }
        if (C20020ed.m57232b(bVar.f67651d) || this.f67627g.m56458e(bVar.f67651d)) {
            return bVar;
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m57074c(View view) {
        if (!C19994df.f67402j || !f67625e || view == null || view.getContentDescription() == null) {
            return false;
        }
        String string = view.getContentDescription().toString();
        if (this.f67637q.size() > 0) {
            return C20020ed.m57216a(string, this.f67637q);
        }
        return false;
    }

    /* renamed from: a */
    private b m57048a(AbstractC19924at abstractC19924at, String str, String str2, List<String> list) {
        b bVar;
        String strM57049a = m57049a(str, list);
        if (C20020ed.m57232b(strM57049a) || (bVar = this.f67628h.get(strM57049a)) == null) {
            return null;
        }
        if (!C20020ed.m57232b(bVar.f67648a) && !bVar.f67648a.equals(str2)) {
            return null;
        }
        if ((!C20020ed.m57232b(bVar.f67651d) && !this.f67627g.m56458e(bVar.f67651d)) || !m57051a(bVar, abstractC19924at)) {
            return null;
        }
        m57058a(abstractC19924at.m56351b_(), bVar.toString());
        return bVar;
    }

    /* renamed from: b */
    public final void m57069b(JSONObject jSONObject) {
        b bVar = new b(jSONObject);
        if (C20020ed.m57232b(bVar.f67648a)) {
            if (!C20020ed.m57232b(bVar.f67649b)) {
                this.f67628h.put(bVar.f67649b, bVar);
                f67623c = true;
            } else if (!C20020ed.m57232b(bVar.f67650c)) {
                this.f67628h.put(bVar.f67650c, bVar);
                f67621a = true;
            } else if (C20020ed.m57232b(bVar.f67652e)) {
                if (bVar.f67657j != null) {
                    this.f67632l.add(bVar);
                    f67622b = true;
                } else if (!C20020ed.m57232b(bVar.f67651d)) {
                    this.f67628h.put(bVar.f67651d, bVar);
                    f67624d = true;
                }
            }
        } else if (C20020ed.m57232b(bVar.f67652e)) {
            this.f67628h.put(bVar.f67648a, bVar);
        }
        if (C20020ed.m57232b(bVar.f67652e)) {
            return;
        }
        if (bVar.f67653f.length != 0) {
            this.f67638r = true;
            this.f67631k.add(bVar);
            return;
        }
        if (bVar.f67655h) {
            this.f67634n.add(bVar.f67652e);
            this.f67639s = true;
        } else {
            this.f67633m.add(bVar.f67652e);
        }
        this.f67628h.put(bVar.f67652e, bVar);
    }

    /* renamed from: a */
    public final b m57054a(C19963cc c19963cc) {
        b bVar;
        b bVar2 = new b();
        View view = c19963cc.f67122E.get();
        if (f67623c) {
            bVar2.m57075a(m57055a(c19963cc, C20020ed.m57195a(view)));
        }
        if (f67621a) {
            bVar2.m57075a(m57055a(c19963cc, view.getClass().getSimpleName()));
        }
        if (f67622b) {
            bVar2.m57075a(m57067b(c19963cc));
        }
        if (f67624d) {
            if (this.f67626f.m56816b() && f67624d) {
                bVar = this.f67628h.get(this.f67626f.m56819e().m57144b());
                if (bVar == null) {
                    String strM57147c = this.f67626f.m56819e().m57147c();
                    if (!C20020ed.m57232b(strM57147c)) {
                        bVar = this.f67628h.get(strM57147c);
                    }
                }
                if (bVar != null) {
                    m57058a((Object) view, bVar.toString());
                }
            } else {
                bVar = null;
            }
            bVar2.m57075a(bVar);
        }
        if (bVar2.f67656i || bVar2.f67654g || bVar2.f67655h) {
            return bVar2;
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m57070b() {
        return this.f67638r;
    }

    /* renamed from: a */
    public final b m57055a(C19963cc c19963cc, String str) {
        b bVarM57068b = m57068b(str);
        if (bVarM57068b != null && c19963cc != null) {
            if (!m57051a(bVarM57068b, c19963cc)) {
                bVarM57068b = null;
            }
            if (bVarM57068b != null) {
                m57058a((Object) c19963cc.f67122E.get(), bVarM57068b.toString());
            }
        }
        return bVarM57068b;
    }

    /* renamed from: b */
    public final boolean m57071b(View view) {
        if (this.f67640t) {
            m57058a((Object) view, "mask_passwords");
        }
        return this.f67640t;
    }

    /* renamed from: a */
    public final String m57056a(int i14) {
        return this.f67630j.remove(Integer.valueOf(i14));
    }

    /* renamed from: b */
    public final boolean m57072b(AbstractC19924at abstractC19924at, String str, String str2) {
        return m57048a(abstractC19924at, str, str2, this.f67634n) != null;
    }

    /* renamed from: a */
    private static String m57049a(String str, List<String> list) {
        if (C20020ed.m57232b(str)) {
            return "";
        }
        for (String str2 : list) {
            if (C20020ed.m57214a(str, str2)) {
                return str2;
            }
        }
        return "";
    }

    /* renamed from: a */
    public final void m57057a() {
        this.f67628h.clear();
        this.f67629i.clear();
        this.f67630j.clear();
        C20020ed.m57209a((List<?>[]) new List[]{this.f67633m, this.f67634n, this.f67631k, this.f67635o, this.f67636p, this.f67637q, this.f67632l});
        this.f67641u = false;
        this.f67642v = false;
        this.f67643w = false;
        f67621a = false;
        f67623c = false;
        f67622b = false;
    }

    /* renamed from: a */
    public final void m57058a(Object obj, String str) {
        String str2;
        if (!C19994df.f67408p || obj == null || C20020ed.m57232b(str)) {
            return;
        }
        int iHashCode = obj.hashCode();
        String str3 = this.f67630j.get(Integer.valueOf(iHashCode));
        if (C20020ed.m57232b(str3)) {
            str2 = "";
        } else {
            if (str3.contains(str)) {
                return;
            }
            str2 = str3 + "; ";
        }
        if (obj instanceof ViewGroup) {
            int i14 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) obj;
                if (i14 >= viewGroup.getChildCount()) {
                    break;
                }
                m57058a((Object) viewGroup.getChildAt(i14), str);
                i14++;
            }
        }
        if (obj instanceof TextView) {
            this.f67630j.put(Integer.valueOf(iHashCode), str2 + str);
        }
    }

    /* renamed from: a */
    public final void m57059a(Object obj, String str, Map<WeakReference<Object>, b> map) {
        Object objM57194a;
        if (C20020ed.m57232b(str)) {
            return;
        }
        for (b bVar : this.f67631k) {
            if (C20020ed.m57232b(bVar.f67651d) || this.f67627g.m56458e(bVar.f67651d)) {
                if (C20020ed.m57214a(str, bVar.f67652e) && (objM57194a = C20020ed.m57194a(obj, bVar.f67653f)) != null) {
                    map.put(new WeakReference<>(objM57194a), bVar);
                    m57058a(objM57194a, bVar.toString());
                }
            }
        }
    }

    /* renamed from: a */
    public final void m57060a(String str, String str2) {
        if (!C20020ed.m57232b(str)) {
            this.f67635o.add(str);
        }
        if (C20020ed.m57232b(str2)) {
            return;
        }
        this.f67636p.add(str2);
    }

    /* renamed from: a */
    public final void m57061a(List<String> list) {
        this.f67637q.addAll(list);
        f67625e = this.f67637q.size() > 0;
    }

    /* renamed from: a */
    public final void m57062a(JSONObject jSONObject) {
        String str;
        if (jSONObject != null) {
            a aVar = new a(jSONObject.optString("r_id"), jSONObject.optString("c_class"), jSONObject.optString("activity"), jSONObject.optBoolean("white"));
            if (!C20020ed.m57232b(aVar.f67644a)) {
                this.f67643w = true;
                str = aVar.f67644a;
            } else if (!C20020ed.m57232b(aVar.f67645b)) {
                this.f67642v = true;
                str = aVar.f67645b;
            } else if (C20020ed.m57232b(aVar.f67646c)) {
                str = null;
            } else {
                this.f67641u = true;
                str = aVar.f67646c;
            }
            if (C20020ed.m57232b(str)) {
                return;
            }
            this.f67629i.put(str, aVar);
        }
    }

    /* renamed from: a */
    public final void m57063a(boolean z14) {
        this.f67640t = z14;
    }

    /* renamed from: a */
    public final boolean m57064a(View view) {
        List<String> list;
        if (view != null) {
            zContains = this.f67635o.isEmpty() ? false : this.f67635o.contains(C20020ed.m57195a(view));
            if (!zContains && (list = this.f67636p) != null) {
                return list.contains(view.getClass().getSimpleName());
            }
        }
        return zContains;
    }

    /* renamed from: a */
    private static boolean m57050a(View view, String str, boolean z14) {
        if (view != null) {
            for (int i14 = 0; i14 < 6; i14++) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
                if (z14 && str.equals(C20020ed.m57195a(view))) {
                    return true;
                }
                if (!z14 && str.equals(view.getClass().getSimpleName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m57051a(b bVar, AbstractC19924at abstractC19924at) {
        C20015e c20015e = bVar.f67657j;
        if (c20015e == null || !(abstractC19924at instanceof C19963cc)) {
            return true;
        }
        return c20015e.m57175a(((C19963cc) abstractC19924at).f67125H);
    }

    /* renamed from: a */
    public final boolean m57065a(String str) {
        a aVar = (!this.f67643w || C20020ed.m57232b(str)) ? null : this.f67629i.get(str);
        return (aVar == null || aVar.f67647d) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058 A[PHI: r9
  0x0058: PHI (r9v7 boolean) = (r9v6 boolean), (r9v10 boolean) binds: [B:14:0x0039, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m57066a(java.lang.String r8, com.quantummetric.instrument.internal.C19963cc r9) {
        /*
            r7 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r9.f67122E
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L92
            boolean r9 = r9.f66800c
            boolean r3 = r7.f67643w
            r4 = 0
            if (r3 == 0) goto L22
            boolean r3 = com.quantummetric.instrument.internal.C20020ed.m57232b(r8)
            if (r3 != 0) goto L22
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.quantummetric.instrument.internal.dq$a> r3 = r7.f67629i
            java.lang.Object r8 = r3.get(r8)
            com.quantummetric.instrument.internal.dq$a r8 = (com.quantummetric.instrument.internal.C20005dq.a) r8
            goto L23
        L22:
            r8 = r4
        L23:
            boolean r3 = r7.f67642v
            if (r3 == 0) goto L39
            if (r8 != 0) goto L39
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.quantummetric.instrument.internal.dq$a> r8 = r7.f67629i
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            java.lang.Object r8 = r8.get(r3)
            com.quantummetric.instrument.internal.dq$a r8 = (com.quantummetric.instrument.internal.C20005dq.a) r8
        L39:
            if (r8 == 0) goto L58
            java.lang.String r3 = r8.f67646c
            boolean r3 = com.quantummetric.instrument.internal.C20020ed.m57232b(r3)
            if (r3 == 0) goto L45
        L43:
            r9 = r1
            goto L50
        L45:
            com.quantummetric.instrument.internal.b r3 = r7.f67627g
            java.lang.String r5 = r8.f67646c
            boolean r3 = r3.m56458e(r5)
            if (r3 == 0) goto L50
            goto L43
        L50:
            if (r9 == 0) goto L58
            boolean r8 = r8.f67647d
            if (r8 == 0) goto L59
            r9 = r2
            goto L59
        L58:
            r8 = r2
        L59:
            if (r9 != 0) goto L94
            if (r8 != 0) goto L94
            boolean r3 = r7.f67641u
            if (r3 == 0) goto L94
            com.quantummetric.instrument.internal.b r3 = r7.f67627g
            java.lang.String r3 = r3.m56455d()
            com.quantummetric.instrument.internal.b r5 = r7.f67627g
            java.lang.String r5 = r5.m56457e()
            boolean r6 = com.quantummetric.instrument.internal.C20020ed.m57232b(r5)
            if (r6 != 0) goto L7b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.quantummetric.instrument.internal.dq$a> r4 = r7.f67629i
            java.lang.Object r4 = r4.get(r5)
            com.quantummetric.instrument.internal.dq$a r4 = (com.quantummetric.instrument.internal.C20005dq.a) r4
        L7b:
            if (r4 != 0) goto L8c
            boolean r5 = com.quantummetric.instrument.internal.C20020ed.m57232b(r3)
            if (r5 != 0) goto L8c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.quantummetric.instrument.internal.dq$a> r7 = r7.f67629i
            java.lang.Object r7 = r7.get(r3)
            r4 = r7
            com.quantummetric.instrument.internal.dq$a r4 = (com.quantummetric.instrument.internal.C20005dq.a) r4
        L8c:
            if (r4 == 0) goto L94
            boolean r8 = r4.f67647d
            r9 = r1
            goto L94
        L92:
            r8 = r2
            r9 = r8
        L94:
            if (r8 != 0) goto La9
            if (r9 != 0) goto La9
            boolean r7 = com.quantummetric.instrument.internal.C19973cm.f67150f
            if (r7 != 0) goto La8
            boolean r7 = com.quantummetric.instrument.internal.C19973cm.f67149e
            if (r7 == 0) goto La8
            boolean r7 = com.quantummetric.instrument.internal.C19946bn.m56523a(r0)
            if (r7 != 0) goto La8
            r9 = r1
            goto La9
        La8:
            r9 = r2
        La9:
            if (r8 == 0) goto Lac
            goto Lad
        Lac:
            r2 = r9
        Lad:
            boolean r7 = com.quantummetric.instrument.internal.C19973cm.f67151g
            if (r7 == 0) goto Lb2
            return r1
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20005dq.m57066a(java.lang.String, com.quantummetric.instrument.internal.cc):boolean");
    }
}
