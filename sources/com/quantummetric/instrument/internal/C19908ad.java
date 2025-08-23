package com.quantummetric.instrument.internal;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.ad */
/* loaded from: classes11.dex */
public final class C19908ad {

    /* renamed from: b */
    private ArrayList<a> f66560b = new ArrayList<>();

    /* renamed from: a */
    final HashSet<C19919ao> f66559a = new HashSet<>();

    /* renamed from: com.quantummetric.instrument.internal.ad$a */
    public static class a {

        /* renamed from: a */
        public final boolean f66561a;

        /* renamed from: b */
        public final int f66562b;

        /* renamed from: c */
        public final boolean f66563c;

        /* renamed from: d */
        private final String f66564d;

        /* renamed from: e */
        private final String f66565e;

        /* renamed from: f */
        private final C19908ad f66566f;

        public a(JSONObject jSONObject, C19908ad c19908ad) {
            this.f66564d = jSONObject.optString("id");
            this.f66565e = jSONObject.optString("class");
            this.f66561a = jSONObject.optBoolean("block_children");
            this.f66562b = jSONObject.optInt("retry_millis");
            this.f66563c = jSONObject.optBoolean("capture_text", false);
            this.f66566f = c19908ad;
        }

        /* renamed from: a */
        public final boolean m56190a(View view) {
            boolean z14 = !C20020ed.m57232b(this.f66564d) && this.f66564d.equals(C20020ed.m57195a(view));
            return !z14 ? !C20020ed.m57232b(this.f66565e) && this.f66565e.equals(view.getClass().getSimpleName()) : z14;
        }

        /* renamed from: b */
        public final C19919ao m56191b(View view) {
            C19919ao next;
            Iterator<C19919ao> it = this.f66566f.f66559a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.m56311b() == view) {
                    break;
                }
            }
            if (next != null) {
                next.mo56310a(view);
                return next;
            }
            C19921aq c19921aq = new C19921aq(view, this);
            this.f66566f.f66559a.add(c19921aq);
            return c19921aq;
        }
    }

    /* renamed from: a */
    public final a m56188a(View view) {
        if (this.f66560b.isEmpty()) {
            return null;
        }
        Iterator<a> it = this.f66560b.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.m56190a(view)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m56189a(JSONArray jSONArray) {
        if (jSONArray != null) {
            this.f66560b.clear();
            this.f66559a.clear();
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i14);
                if (jSONObjectOptJSONObject != null) {
                    this.f66560b.add(new a(jSONObjectOptJSONObject, this));
                }
            }
        }
    }
}
