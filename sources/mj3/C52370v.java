package mj3;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.C34817f;
import ij3.C34834w;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;

/* compiled from: PropertyBasedCreator.java */
/* renamed from: mj3.v */
/* loaded from: classes10.dex */
public final class C52370v {

    /* renamed from: a */
    public final int f209724a;

    /* renamed from: b */
    public final AbstractC44150w f209725b;

    /* renamed from: c */
    public final HashMap<String, AbstractC44148u> f209726c;

    /* renamed from: d */
    public final AbstractC44148u[] f209727d;

    /* compiled from: PropertyBasedCreator.java */
    /* renamed from: mj3.v$a */
    public static class a extends HashMap<String, AbstractC44148u> {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Locale f209728d;

        public a(Locale locale) {
            this.f209728d = locale;
        }

        /* renamed from: a */
        public static a m164721a(Locale locale) {
            return new a(locale);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC44148u get(Object obj) {
            return (AbstractC44148u) super.get(((String) obj).toLowerCase(this.f209728d));
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC44148u put(String str, AbstractC44148u abstractC44148u) {
            return (AbstractC44148u) super.put(str.toLowerCase(this.f209728d), abstractC44148u);
        }
    }

    public C52370v(AbstractC34818g abstractC34818g, AbstractC44150w abstractC44150w, AbstractC44148u[] abstractC44148uArr, boolean z14, boolean z15) {
        this.f209725b = abstractC44150w;
        if (z14) {
            this.f209726c = a.m164721a(abstractC34818g.mo103761l().m122012w());
        } else {
            this.f209726c = new HashMap<>();
        }
        int length = abstractC44148uArr.length;
        this.f209724a = length;
        this.f209727d = new AbstractC44148u[length];
        if (z15) {
            C34817f c34817fMo103761l = abstractC34818g.mo103761l();
            for (AbstractC44148u abstractC44148u : abstractC44148uArr) {
                if (!abstractC44148u.mo138859B()) {
                    List<C34834w> listM188578c = abstractC44148u.m188578c(c34817fMo103761l);
                    if (!listM188578c.isEmpty()) {
                        Iterator<C34834w> it = listM188578c.iterator();
                        while (it.hasNext()) {
                            this.f209726c.put(it.next().m104188c(), abstractC44148u);
                        }
                    }
                }
            }
        }
        for (int i14 = 0; i14 < length; i14++) {
            AbstractC44148u abstractC44148u2 = abstractC44148uArr[i14];
            this.f209727d[i14] = abstractC44148u2;
            if (!abstractC44148u2.mo138859B()) {
                this.f209726c.put(abstractC44148u2.getName(), abstractC44148u2);
            }
        }
    }

    /* renamed from: b */
    public static C52370v m164716b(AbstractC34818g abstractC34818g, AbstractC44150w abstractC44150w, AbstractC44148u[] abstractC44148uArr, C52348c c52348c) throws JsonMappingException {
        int length = abstractC44148uArr.length;
        AbstractC44148u[] abstractC44148uArr2 = new AbstractC44148u[length];
        for (int i14 = 0; i14 < length; i14++) {
            AbstractC44148u abstractC44148uMo138866N = abstractC44148uArr[i14];
            if (!abstractC44148uMo138866N.mo138948y() && !abstractC44148uMo138866N.mo138860C()) {
                abstractC44148uMo138866N = abstractC44148uMo138866N.mo138866N(abstractC34818g.m103950I(abstractC44148uMo138866N.getType(), abstractC44148uMo138866N));
            }
            abstractC44148uArr2[i14] = abstractC44148uMo138866N;
        }
        return new C52370v(abstractC34818g, abstractC44150w, abstractC44148uArr2, c52348c.m164618A(), true);
    }

    /* renamed from: c */
    public static C52370v m164717c(AbstractC34818g abstractC34818g, AbstractC44150w abstractC44150w, AbstractC44148u[] abstractC44148uArr, boolean z14) throws JsonMappingException {
        int length = abstractC44148uArr.length;
        AbstractC44148u[] abstractC44148uArr2 = new AbstractC44148u[length];
        for (int i14 = 0; i14 < length; i14++) {
            AbstractC44148u abstractC44148uMo138866N = abstractC44148uArr[i14];
            if (!abstractC44148uMo138866N.mo138948y()) {
                abstractC44148uMo138866N = abstractC44148uMo138866N.mo138866N(abstractC34818g.m103950I(abstractC44148uMo138866N.getType(), abstractC44148uMo138866N));
            }
            abstractC44148uArr2[i14] = abstractC44148uMo138866N;
        }
        return new C52370v(abstractC34818g, abstractC44150w, abstractC44148uArr2, z14, false);
    }

    /* renamed from: a */
    public Object m164718a(AbstractC34818g abstractC34818g, C52373y c52373y) throws IOException {
        Object objM138979v = this.f209725b.m138979v(abstractC34818g, this.f209727d, c52373y);
        if (objM138979v != null) {
            objM138979v = c52373y.m164732h(abstractC34818g, objM138979v);
            for (AbstractC52372x abstractC52372xM164730f = c52373y.m164730f(); abstractC52372xM164730f != null; abstractC52372xM164730f = abstractC52372xM164730f.f209729a) {
                abstractC52372xM164730f.mo164724a(objM138979v);
            }
        }
        return objM138979v;
    }

    /* renamed from: d */
    public AbstractC44148u m164719d(String str) {
        return this.f209726c.get(str);
    }

    /* renamed from: e */
    public C52373y m164720e(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C52367s c52367s) {
        return new C52373y(abstractC6657h, abstractC34818g, this.f209724a, c52367s);
    }
}
