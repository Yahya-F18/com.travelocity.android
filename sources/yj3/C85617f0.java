package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* compiled from: StdJdkSerializers.java */
/* renamed from: yj3.f0 */
/* loaded from: classes10.dex */
public class C85617f0 {

    /* compiled from: StdJdkSerializers.java */
    /* renamed from: yj3.f0$a */
    public static class a extends AbstractC85623i0<AtomicBoolean> {
        public a() {
            super(AtomicBoolean.class, false);
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void mo74322f(AtomicBoolean atomicBoolean, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4085n0(atomicBoolean.get());
        }
    }

    /* compiled from: StdJdkSerializers.java */
    /* renamed from: yj3.f0$b */
    public static class b extends AbstractC85623i0<AtomicInteger> {
        public b() {
            super(AtomicInteger.class, false);
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void mo74322f(AtomicInteger atomicInteger, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4055K0(atomicInteger.get());
        }
    }

    /* compiled from: StdJdkSerializers.java */
    /* renamed from: yj3.f0$c */
    public static class c extends AbstractC85623i0<AtomicLong> {
        public c() {
            super(AtomicLong.class, false);
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void mo74322f(AtomicLong atomicLong, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4057L0(atomicLong.get());
        }
    }

    /* renamed from: a */
    public static Collection<Map.Entry<Class<?>, Object>> m268965a() {
        HashMap map = new HashMap();
        map.put(URL.class, new C85633n0(URL.class));
        map.put(URI.class, new C85633n0(URI.class));
        map.put(Currency.class, new C85633n0(Currency.class));
        map.put(UUID.class, new C85639q0());
        map.put(Pattern.class, new C85633n0(Pattern.class));
        map.put(Locale.class, new C85633n0(Locale.class));
        map.put(AtomicBoolean.class, a.class);
        map.put(AtomicInteger.class, b.class);
        map.put(AtomicLong.class, c.class);
        map.put(File.class, C85634o.class);
        map.put(Class.class, C85622i.class);
        C85644v c85644v = C85644v.f353251f;
        map.put(Void.class, c85644v);
        map.put(Void.TYPE, c85644v);
        return map.entrySet();
    }
}
