package zi0;

import bf0.InterfaceC6448a;
import fs3.InterfaceC27987b;
import is3.InterfaceC35539f;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function0;
import ui0.InterfaceC75701a;
import wi0.C79490a;

/* compiled from: DDSpan.java */
/* renamed from: zi0.b */
/* loaded from: classes17.dex */
public class C87432b implements InterfaceC27987b, InterfaceC75701a {

    /* renamed from: b */
    public final C87435e f362011b;

    /* renamed from: c */
    public final long f362012c;

    /* renamed from: d */
    public final long f362013d;

    /* renamed from: e */
    public final AtomicLong f362014e = new AtomicLong();

    /* renamed from: f */
    public final InterfaceC87439i f362015f;

    /* renamed from: g */
    public volatile WeakReference<C87432b> f362016g;

    /* renamed from: h */
    public final InterfaceC6448a f362017h;

    public C87432b(long j14, C87435e c87435e, InterfaceC87439i interfaceC87439i, InterfaceC6448a interfaceC6448a) {
        this.f362011b = c87435e;
        this.f362015f = interfaceC87439i;
        this.f362017h = interfaceC6448a;
        if (j14 <= 0) {
            this.f362012c = C79490a.m250649a();
            this.f362013d = c87435e.m274683q().m274739F();
        } else {
            this.f362012c = j14;
            this.f362013d = 0L;
        }
        c87435e.m274683q().m274741J(this);
    }

    /* renamed from: j */
    public static /* synthetic */ String m274645j(C87432b c87432b) {
        c87432b.getClass();
        return "Span " + c87432b.m274659q() + " finished but duration already set; dropped spanId:" + c87432b.m274664v() + " traceid:" + c87432b.m274667y();
    }

    /* renamed from: A */
    public boolean m274646A() {
        return this.f362014e.get() != 0;
    }

    /* renamed from: B */
    public final boolean m274647B() {
        return BigInteger.ZERO.equals(this.f362011b.m274677k());
    }

    @Override // ui0.InterfaceC75701a
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public C87432b mo237189f(boolean z14) {
        this.f362011b.m274687u(z14);
        return this;
    }

    /* renamed from: D */
    public void m274649D(Throwable th4) {
        mo237189f(true);
        mo83369d("error.msg", th4.getMessage());
        mo83369d("error.type", th4.getClass().getName());
        StringWriter stringWriter = new StringWriter();
        th4.printStackTrace(new PrintWriter(stringWriter));
        mo83369d("error.stack", stringWriter.toString());
    }

    @Override // ui0.InterfaceC75701a
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final C87432b mo237190g(String str) {
        mo83370e().m274689w(str);
        return this;
    }

    @Override // fs3.InterfaceC27987b
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C87432b mo83367a(String str, Number number) {
        mo83370e().m274692z(str, number);
        return this;
    }

    @Override // fs3.InterfaceC27987b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final C87432b mo83369d(String str, String str2) {
        mo83370e().m274692z(str, str2);
        return this;
    }

    @Override // ui0.InterfaceC75701a
    /* renamed from: b */
    public final void mo237188b() {
        this.f362011b.m274683q().m274736C(this);
    }

    @Override // fs3.InterfaceC27987b
    /* renamed from: c */
    public <T> InterfaceC27987b mo83368c(InterfaceC35539f<T> interfaceC35539f, T t14) {
        mo83370e().m274692z(interfaceC35539f.getKey(), t14);
        return this;
    }

    @Override // fs3.InterfaceC27987b
    /* renamed from: h */
    public final void mo83371h() {
        if (this.f362013d > 0) {
            m274654l(this.f362011b.m274683q().m274739F() - this.f362013d);
        } else {
            mo83372i(C79490a.m250649a());
        }
    }

    @Override // fs3.InterfaceC27987b
    /* renamed from: i */
    public final void mo83372i(long j14) {
        m274654l(TimeUnit.MICROSECONDS.toNanos(j14 - this.f362012c));
    }

    @Override // fs3.InterfaceC27987b
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final C87435e mo83370e() {
        return this.f362011b;
    }

    /* renamed from: l */
    public final void m274654l(long j14) {
        if (this.f362014e.compareAndSet(0L, Math.max(1L, j14))) {
            this.f362011b.m274683q().m274734A(this);
        } else {
            this.f362017h.mo28019a(InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87432b.m274645j(this.f362010d);
                }
            }, null, false, new HashMap());
        }
    }

    /* renamed from: m */
    public long m274655m() {
        return this.f362014e.get();
    }

    /* renamed from: n */
    public InterfaceC75701a m274656n() {
        return mo83370e().m274683q().m274740G();
    }

    /* renamed from: o */
    public Map<String, String> m274657o() {
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : mo83370e().m274672f().entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, Object> entry2 : m274666x().entrySet()) {
            map.put(entry2.getKey(), String.valueOf(entry2.getValue()));
        }
        return map;
    }

    /* renamed from: p */
    public Map<String, Number> m274658p() {
        return this.f362011b.m274674h();
    }

    /* renamed from: q */
    public String m274659q() {
        return this.f362011b.m274675i();
    }

    /* renamed from: r */
    public BigInteger m274660r() {
        return this.f362011b.m274677k();
    }

    /* renamed from: s */
    public String m274661s() {
        return this.f362011b.m274678l();
    }

    /* renamed from: t */
    public Integer m274662t() {
        int iM274679m = this.f362011b.m274679m();
        if (iM274679m == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(iM274679m);
    }

    public String toString() {
        return this.f362011b.toString() + ", duration_ns=" + this.f362014e;
    }

    /* renamed from: u */
    public String m274663u() {
        return this.f362011b.m274680n();
    }

    /* renamed from: v */
    public BigInteger m274664v() {
        return this.f362011b.m274681o();
    }

    /* renamed from: w */
    public long m274665w() {
        long j14 = this.f362013d;
        return j14 > 0 ? j14 : TimeUnit.MICROSECONDS.toNanos(this.f362012c);
    }

    /* renamed from: x */
    public Map<String, Object> m274666x() {
        return mo83370e().m274682p();
    }

    /* renamed from: y */
    public BigInteger m274667y() {
        return this.f362011b.m274684r();
    }

    /* renamed from: z */
    public Boolean m274668z() {
        return Boolean.valueOf(this.f362011b.m274673g());
    }
}
