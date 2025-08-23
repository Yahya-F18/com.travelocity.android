package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* compiled from: ExtensionRegistryLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.p */
/* loaded from: classes10.dex */
public class C19262p {

    /* renamed from: b */
    public static boolean f63589b = true;

    /* renamed from: c */
    public static volatile C19262p f63590c;

    /* renamed from: d */
    public static final C19262p f63591d = new C19262p(true);

    /* renamed from: a */
    public final Map<a, AbstractC19284y.e<?, ?>> f63592a;

    /* compiled from: ExtensionRegistryLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.p$a */
    public static final class a {

        /* renamed from: a */
        public final Object f63593a;

        /* renamed from: b */
        public final int f63594b;

        public a(Object obj, int i14) {
            this.f63593a = obj;
            this.f63594b = i14;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f63593a == aVar.f63593a && this.f63594b == aVar.f63594b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f63593a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f63594b;
        }
    }

    public C19262p() {
        this.f63592a = new HashMap();
    }

    /* renamed from: b */
    public static C19262p m52943b() {
        C19262p c19262pM52933a;
        C19262p c19262p = f63590c;
        if (c19262p != null) {
            return c19262p;
        }
        synchronized (C19262p.class) {
            try {
                c19262pM52933a = f63590c;
                if (c19262pM52933a == null) {
                    c19262pM52933a = f63589b ? C19259o.m52933a() : f63591d;
                    f63590c = c19262pM52933a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c19262pM52933a;
    }

    /* renamed from: a */
    public <ContainingType extends InterfaceC19266q0> AbstractC19284y.e<ContainingType, ?> m52944a(ContainingType containingtype, int i14) {
        return (AbstractC19284y.e) this.f63592a.get(new a(containingtype, i14));
    }

    public C19262p(boolean z14) {
        this.f63592a = Collections.EMPTY_MAP;
    }
}
