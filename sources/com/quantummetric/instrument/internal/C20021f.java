package com.quantummetric.instrument.internal;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.quantummetric.instrument.internal.f */
/* loaded from: classes11.dex */
public final class C20021f {

    /* renamed from: a */
    private List<a> f67777a = new ArrayList();

    /* renamed from: b */
    private List<a> f67778b = new CopyOnWriteArrayList();

    /* renamed from: c */
    private List<String> f67779c = new ArrayList();

    /* renamed from: d */
    private List<String> f67780d = new ArrayList();

    /* renamed from: e */
    private boolean f67781e;

    /* renamed from: f */
    private boolean f67782f;

    /* renamed from: g */
    private boolean f67783g;

    /* renamed from: com.quantummetric.instrument.internal.f$a */
    public static class a {

        /* renamed from: a */
        String f67784a;

        /* renamed from: b */
        String f67785b;

        /* renamed from: c */
        String f67786c;

        /* renamed from: d */
        String f67787d;

        /* renamed from: e */
        c f67788e;

        /* renamed from: f */
        c f67789f;

        /* renamed from: g */
        b f67790g;

        /* renamed from: h */
        private int f67791h;

        public a() {
        }

        /* renamed from: a */
        public final void m57271a() {
            b bVar = this.f67790g;
            if (bVar != null) {
                bVar.mo56290a();
            }
        }

        public a(String str, String str2, String str3, String str4, c cVar, c cVar2, int i14) {
            this.f67784a = str;
            this.f67785b = str2;
            this.f67786c = str3;
            this.f67787d = str4;
            this.f67788e = cVar;
            this.f67789f = cVar2;
            this.f67791h = i14;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.f$b */
    public interface b {
        /* renamed from: a */
        void mo56290a();
    }

    /* renamed from: com.quantummetric.instrument.internal.f$c */
    public enum c {
        SCROLL,
        VISIBILITY,
        OFFSET,
        STYLE
    }

    /* renamed from: a */
    public final a m57263a(View view, c cVar) throws Resources.NotFoundException {
        if (!this.f67781e || view == null) {
            return null;
        }
        for (a aVar : this.f67777a) {
            String strM57195a = C20020ed.m57195a(view);
            String simpleName = view.getClass().getSimpleName();
            if (simpleName.equals(aVar.f67785b) || simpleName.equals(aVar.f67787d) || strM57195a.equals(aVar.f67784a) || strM57195a.equals(aVar.f67786c)) {
                if (cVar == null || cVar == aVar.f67788e || cVar == aVar.f67789f) {
                    return aVar;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public final a m57268b(View view) {
        return m57263a(view, null);
    }

    /* renamed from: c */
    public final void m57270c() {
        if (this.f67778b.isEmpty()) {
            return;
        }
        Iterator<a> it = this.f67778b.iterator();
        while (it.hasNext()) {
            b bVar = it.next().f67790g;
            if (bVar != null) {
                bVar.mo56290a();
            }
        }
    }

    /* renamed from: a */
    private static c m57262a(String str) {
        if (C20020ed.m57232b(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m57269b() {
        return this.f67783g;
    }

    /* renamed from: a */
    public final void m57264a() {
        this.f67777a.clear();
        this.f67779c.clear();
        this.f67780d.clear();
        this.f67781e = false;
        this.f67782f = false;
    }

    /* renamed from: a */
    public final void m57265a(a aVar) {
        this.f67778b.add(aVar);
    }

    /* renamed from: a */
    public final void m57266a(String str, String str2, String str3, String str4, String str5, String str6, int i14) {
        c cVarM57262a = m57262a(str3);
        c cVarM57262a2 = m57262a(str6);
        if (C20020ed.m57232b(str) && C20020ed.m57232b(str2) && C20020ed.m57232b(str4) && C20020ed.m57232b(str5)) {
            return;
        }
        if (cVarM57262a == null && cVarM57262a2 == null) {
            return;
        }
        if (cVarM57262a == c.STYLE) {
            this.f67783g = true;
        }
        this.f67781e = true;
        this.f67777a.add(new a(str, str2, str4, str5, cVarM57262a, cVarM57262a2, i14));
        if (!C20020ed.m57232b(str4)) {
            this.f67779c.add(str4);
            this.f67782f = true;
        } else {
            if (C20020ed.m57232b(str5)) {
                return;
            }
            this.f67780d.add(str5);
        }
    }

    /* renamed from: a */
    public final boolean m57267a(View view) {
        if (!this.f67781e || view == null) {
            return false;
        }
        return (this.f67782f ? this.f67779c.contains(C20020ed.m57195a(view)) : false) || this.f67780d.contains(view.getClass().getSimpleName());
    }
}
