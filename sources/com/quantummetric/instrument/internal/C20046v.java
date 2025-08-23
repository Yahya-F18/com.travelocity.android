package com.quantummetric.instrument.internal;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/* renamed from: com.quantummetric.instrument.internal.v */
/* loaded from: classes11.dex */
public final class C20046v {

    /* renamed from: a */
    private boolean f68093a;

    /* renamed from: b */
    private boolean f68094b;

    /* renamed from: c */
    private Map<String, a> f68095c = new HashMap();

    /* renamed from: com.quantummetric.instrument.internal.v$a */
    public static class a {

        /* renamed from: a */
        Set<b> f68096a;

        /* renamed from: b */
        private String f68097b;

        /* renamed from: c */
        private String f68098c;

        public a(String str, String str2, Set<b> set) {
            this.f68097b = str;
            this.f68098c = str2;
            HashSet hashSet = new HashSet();
            this.f68096a = hashSet;
            hashSet.addAll(set);
        }

        @NonNull
        public final String toString() {
            return this.f68097b + " " + this.f68098c + " " + this.f68096a;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.v$b */
    public enum b {
        LAYOUT,
        Text,
        Click,
        Hierarchy,
        Scroll,
        Visibility,
        All
    }

    /* renamed from: a */
    public final a m57489a(View view) {
        if (view != null) {
            aVar = this.f68093a ? this.f68095c.get(C20020ed.m57195a(view)) : null;
            if (aVar == null && this.f68094b) {
                return this.f68095c.get(view.getClass().getSimpleName());
            }
        }
        return aVar;
    }

    /* renamed from: b */
    public final boolean m57492b() {
        return !this.f68095c.containsKey("AbsListView");
    }

    /* renamed from: a */
    public final void m57490a() {
        this.f68095c.clear();
        this.f68093a = false;
        this.f68094b = false;
    }

    /* renamed from: a */
    public final void m57491a(String str, String str2, JSONArray jSONArray) {
        b bVar;
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                String strOptString = jSONArray.optString(i14);
                strOptString.getClass();
                switch (strOptString) {
                    case "c":
                        bVar = b.Click;
                        hashSet.add(bVar);
                        break;
                    case "h":
                        bVar = b.Hierarchy;
                        hashSet.add(bVar);
                        break;
                    case "l":
                        bVar = b.LAYOUT;
                        hashSet.add(bVar);
                        break;
                    case "s":
                        bVar = b.Scroll;
                        hashSet.add(bVar);
                        break;
                    case "t":
                        bVar = b.Text;
                        hashSet.add(bVar);
                        break;
                    case "v":
                        bVar = b.Visibility;
                        hashSet.add(bVar);
                        break;
                    case "all":
                        bVar = b.All;
                        hashSet.add(bVar);
                        break;
                }
            }
        }
        if (hashSet.size() > 0) {
            a aVar = new a(str, str2, hashSet);
            if (!C20020ed.m57232b(str)) {
                this.f68093a = true;
                this.f68095c.put(str, aVar);
            } else {
                if (C20020ed.m57232b(str2)) {
                    return;
                }
                this.f68094b = true;
                this.f68095c.put(str2, aVar);
            }
        }
    }
}
