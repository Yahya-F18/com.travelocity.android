package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: GlideExperiments.java */
/* renamed from: com.bumptech.glide.e */
/* loaded from: classes17.dex */
public class C8783e {

    /* renamed from: a */
    public final Map<Class<?>, Object> f44009a;

    /* compiled from: GlideExperiments.java */
    /* renamed from: com.bumptech.glide.e$a */
    public static final class a {

        /* renamed from: a */
        public final Map<Class<?>, Object> f44010a = new HashMap();

        /* renamed from: b */
        public C8783e m35189b() {
            return new C8783e(this);
        }
    }

    public C8783e(a aVar) {
        this.f44009a = Collections.unmodifiableMap(new HashMap(aVar.f44010a));
    }

    /* renamed from: a */
    public boolean m35187a(Class<Object> cls) {
        return this.f44009a.containsKey(cls);
    }
}
