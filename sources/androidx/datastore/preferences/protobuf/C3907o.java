package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC3929x;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* compiled from: ExtensionRegistryLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.o */
/* loaded from: classes.dex */
public class C3907o {

    /* renamed from: b */
    public static boolean f21629b = true;

    /* renamed from: d */
    public static volatile C3907o f21631d;

    /* renamed from: a */
    public final Map<a, AbstractC3929x.e<?, ?>> f21633a;

    /* renamed from: c */
    public static final Class<?> f21630c = m17588c();

    /* renamed from: e */
    public static final C3907o f21632e = new C3907o(true);

    /* compiled from: ExtensionRegistryLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.o$a */
    public static final class a {

        /* renamed from: a */
        public final Object f21634a;

        /* renamed from: b */
        public final int f21635b;

        public a(Object obj, int i14) {
            this.f21634a = obj;
            this.f21635b = i14;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f21634a == aVar.f21634a && this.f21635b == aVar.f21635b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f21634a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f21635b;
        }
    }

    public C3907o() {
        this.f21633a = new HashMap();
    }

    /* renamed from: b */
    public static C3907o m17587b() {
        C3907o c3907oM17577a;
        C3907o c3907o = f21631d;
        if (c3907o != null) {
            return c3907o;
        }
        synchronized (C3907o.class) {
            try {
                c3907oM17577a = f21631d;
                if (c3907oM17577a == null) {
                    c3907oM17577a = f21629b ? C3904n.m17577a() : f21632e;
                    f21631d = c3907oM17577a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c3907oM17577a;
    }

    /* renamed from: c */
    public static Class<?> m17588c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public <ContainingType extends InterfaceC3911p0> AbstractC3929x.e<ContainingType, ?> m17589a(ContainingType containingtype, int i14) {
        return (AbstractC3929x.e) this.f21633a.get(new a(containingtype, i14));
    }

    public C3907o(boolean z14) {
        this.f21633a = Collections.EMPTY_MAP;
    }
}
