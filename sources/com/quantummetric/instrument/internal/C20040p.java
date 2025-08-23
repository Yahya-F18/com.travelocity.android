package com.quantummetric.instrument.internal;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.quantummetric.instrument.QuantumMetric;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.p */
/* loaded from: classes11.dex */
public final class C20040p {

    /* renamed from: c */
    private boolean f67984c;

    /* renamed from: d */
    private boolean f67985d;

    /* renamed from: e */
    private boolean f67986e;

    /* renamed from: g */
    private final C19931b f67988g;

    /* renamed from: a */
    private List<a> f67982a = new ArrayList();

    /* renamed from: b */
    private List<String> f67983b = new ArrayList();

    /* renamed from: f */
    private final Set<String> f67987f = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: com.quantummetric.instrument.internal.p$a */
    public static class a {

        /* renamed from: a */
        String f67989a;

        /* renamed from: b */
        String f67990b;

        /* renamed from: c */
        String f67991c;

        /* renamed from: d */
        String f67992d;

        /* renamed from: e */
        int f67993e = -1;

        public a(JSONObject jSONObject, C20040p c20040p) {
            if (jSONObject != null) {
                this.f67989a = jSONObject.optString("p_id");
                this.f67990b = jSONObject.optString("c_id");
                this.f67991c = jSONObject.optString("activity");
                String strOptString = jSONObject.optString("new_window_fragment");
                this.f67992d = strOptString;
                if (C20020ed.m57232b(strOptString)) {
                    return;
                }
                C20040p.m57389a(c20040p);
            }
        }
    }

    public C20040p(C19931b c19931b) {
        this.f67988g = c19931b;
    }

    /* renamed from: d */
    private a m57390d(String str) {
        if (!this.f67984c || !this.f67986e) {
            return null;
        }
        for (a aVar : this.f67982a) {
            if (!C20020ed.m57232b(aVar.f67992d) && aVar.f67992d.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final a m57391a(int i14) {
        if (!this.f67984c || !this.f67986e) {
            return null;
        }
        for (a aVar : this.f67982a) {
            if (aVar.f67993e == i14) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m57398b(String str) {
        return this.f67984c && !C20020ed.m57232b(str) && this.f67987f.contains(str);
    }

    /* renamed from: c */
    public final void m57399c(String str) {
        try {
            a aVarM57390d = m57390d(str);
            if (aVarM57390d == null || aVarM57390d.f67993e == -1) {
                return;
            }
            aVarM57390d.f67993e = -1;
            QuantumMetric.sendPage();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final String m57392a(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager;
        try {
            if (this.f67984c && this.f67985d && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                for (Fragment fragment : supportFragmentManager.m18090D0()) {
                    View view = fragment.getView();
                    if (view != null && (view.getParent() instanceof View)) {
                        View view2 = (View) view.getParent();
                        String simpleName = fragment.getClass().getSimpleName();
                        if (m57397a(simpleName, view2, view)) {
                            return simpleName;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    public final String m57393a(String str, String str2) {
        String str3 = str + AgentHeaderCreator.AGENT_DIVIDER + str2;
        this.f67987f.add(str3);
        return str3;
    }

    /* renamed from: a */
    public final void m57394a(View view, String str) {
        a aVarM57390d = m57390d(str);
        if (aVarM57390d == null || view == null) {
            return;
        }
        aVarM57390d.f67993e = C20020ed.m57250f(view);
    }

    /* renamed from: a */
    public final void m57395a(String str) {
        QuantumMetric.sendNewPageNamed(m57393a(this.f67988g.m56455d(), str));
    }

    /* renamed from: a */
    public final void m57396a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sync");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    if (!this.f67982a.isEmpty()) {
                        this.f67982a = new ArrayList();
                    }
                    for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                        this.f67982a.add(new a(jSONArrayOptJSONArray.optJSONObject(i14), this));
                    }
                }
                this.f67983b = C19973cm.m56649a(jSONObject, "ignore");
                this.f67985d = jSONObject.optBoolean("modify_activity_log_name", true);
            } catch (Exception unused) {
                return;
            }
        }
        this.f67984c = !this.f67982a.isEmpty();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m57389a(C20040p c20040p) {
        c20040p.f67986e = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0052 A[EDGE_INSN: B:32:0x0052->B:19:0x0052 BREAK  A[LOOP:0: B:5:0x000c->B:36:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[LOOP:0: B:5:0x000c->B:36:?, LOOP_END, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m57397a(java.lang.String r6, android.view.View r7, android.view.View r8) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            boolean r0 = r5.f67984c
            r1 = 0
            if (r0 == 0) goto L74
            java.util.List<com.quantummetric.instrument.internal.p$a> r0 = r5.f67982a
            java.util.Iterator r0 = r0.iterator()
            r2 = r1
        Lc:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L52
            java.lang.Object r3 = r0.next()
            com.quantummetric.instrument.internal.p$a r3 = (com.quantummetric.instrument.internal.C20040p.a) r3
            java.lang.String r4 = r3.f67989a
            boolean r4 = com.quantummetric.instrument.internal.C20020ed.m57232b(r4)
            if (r4 != 0) goto L2b
            java.lang.String r2 = r3.f67989a
            java.lang.String r4 = com.quantummetric.instrument.internal.C20020ed.m57195a(r7)
        L26:
            boolean r2 = r2.equals(r4)
            goto L3a
        L2b:
            java.lang.String r4 = r3.f67990b
            boolean r4 = com.quantummetric.instrument.internal.C20020ed.m57232b(r4)
            if (r4 != 0) goto L3a
            java.lang.String r2 = r3.f67990b
            java.lang.String r4 = com.quantummetric.instrument.internal.C20020ed.m57195a(r8)
            goto L26
        L3a:
            if (r2 == 0) goto L50
            java.lang.String r4 = r3.f67991c
            boolean r4 = com.quantummetric.instrument.internal.C20020ed.m57232b(r4)
            if (r4 != 0) goto L50
            com.quantummetric.instrument.internal.b r2 = r5.f67988g
            java.lang.String r2 = r2.m56455d()
            java.lang.String r3 = r3.f67991c
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57214a(r2, r3)
        L50:
            if (r2 == 0) goto Lc
        L52:
            if (r2 == 0) goto L73
            java.util.List<java.lang.String> r7 = r5.f67983b
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L73
            java.util.List<java.lang.String> r7 = r5.f67983b
            boolean r6 = com.quantummetric.instrument.internal.C20020ed.m57216a(r6, r7)
            if (r6 != 0) goto L72
            java.lang.String r6 = com.quantummetric.instrument.internal.C20020ed.m57195a(r8)
            java.util.List<java.lang.String> r5 = r5.f67983b
            boolean r5 = com.quantummetric.instrument.internal.C20020ed.m57216a(r6, r5)
            if (r5 != 0) goto L72
            r5 = 1
            return r5
        L72:
            return r1
        L73:
            return r2
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20040p.m57397a(java.lang.String, android.view.View, android.view.View):boolean");
    }
}
