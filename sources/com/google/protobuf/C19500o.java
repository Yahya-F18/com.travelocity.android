package com.google.protobuf;

import com.google.protobuf.AbstractC19527x;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* compiled from: ExtensionRegistryLite.java */
/* renamed from: com.google.protobuf.o */
/* loaded from: classes11.dex */
public class C19500o {

    /* renamed from: b */
    public static boolean f64541b = true;

    /* renamed from: c */
    public static volatile C19500o f64542c;

    /* renamed from: d */
    public static final C19500o f64543d = new C19500o(true);

    /* renamed from: a */
    public final Map<a, AbstractC19527x.e<?, ?>> f64544a;

    /* compiled from: ExtensionRegistryLite.java */
    /* renamed from: com.google.protobuf.o$a */
    public static final class a {

        /* renamed from: a */
        public final Object f64545a;

        /* renamed from: b */
        public final int f64546b;

        public a(Object obj, int i14) {
            this.f64545a = obj;
            this.f64546b = i14;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f64545a == aVar.f64545a && this.f64546b == aVar.f64546b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f64545a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f64546b;
        }
    }

    public C19500o() {
        this.f64544a = new HashMap();
    }

    /* renamed from: b */
    public static C19500o m54684b() {
        C19500o c19500oM54671a;
        if (!f64541b) {
            return f64543d;
        }
        C19500o c19500o = f64542c;
        if (c19500o != null) {
            return c19500o;
        }
        synchronized (C19500o.class) {
            try {
                c19500oM54671a = f64542c;
                if (c19500oM54671a == null) {
                    c19500oM54671a = C19497n.m54671a();
                    f64542c = c19500oM54671a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c19500oM54671a;
    }

    /* renamed from: a */
    public <ContainingType extends InterfaceC19513s0> AbstractC19527x.e<ContainingType, ?> m54685a(ContainingType containingtype, int i14) {
        return (AbstractC19527x.e) this.f64544a.get(new a(containingtype, i14));
    }

    public C19500o(boolean z14) {
        this.f64544a = Collections.EMPTY_MAP;
    }
}
