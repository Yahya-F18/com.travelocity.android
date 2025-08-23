package tt3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.util.Objects;
import java.util.concurrent.Executor;
import mt3.C53190d;
import pt3.C60986j;
import rt3.AbstractC65979a;
import rx3.InterfaceC66731b;
import ws3.AbstractC80833b;
import ws3.AbstractC80838f;
import ws3.AbstractC80842j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: RxJavaPlugins.java */
/* renamed from: tt3.a */
/* loaded from: classes11.dex */
public final class C74134a {

    /* renamed from: a */
    public static volatile InterfaceC88517g<? super Throwable> f299581a;

    /* renamed from: b */
    public static volatile InterfaceC88525o<? super Runnable, ? extends Runnable> f299582b;

    /* renamed from: c */
    public static volatile InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> f299583c;

    /* renamed from: d */
    public static volatile InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> f299584d;

    /* renamed from: e */
    public static volatile InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> f299585e;

    /* renamed from: f */
    public static volatile InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> f299586f;

    /* renamed from: g */
    public static volatile InterfaceC88525o<? super AbstractC80857y, ? extends AbstractC80857y> f299587g;

    /* renamed from: h */
    public static volatile InterfaceC88525o<? super AbstractC80857y, ? extends AbstractC80857y> f299588h;

    /* renamed from: i */
    public static volatile InterfaceC88525o<? super AbstractC80857y, ? extends AbstractC80857y> f299589i;

    /* renamed from: j */
    public static volatile InterfaceC88525o<? super AbstractC80838f, ? extends AbstractC80838f> f299590j;

    /* renamed from: k */
    public static volatile InterfaceC88525o<? super AbstractC80849q, ? extends AbstractC80849q> f299591k;

    /* renamed from: l */
    public static volatile InterfaceC88525o<? super AbstractC65979a, ? extends AbstractC65979a> f299592l;

    /* renamed from: m */
    public static volatile InterfaceC88525o<? super AbstractC80842j, ? extends AbstractC80842j> f299593m;

    /* renamed from: n */
    public static volatile InterfaceC88525o<? super AbstractC80858z, ? extends AbstractC80858z> f299594n;

    /* renamed from: o */
    public static volatile InterfaceC88525o<? super AbstractC80833b, ? extends AbstractC80833b> f299595o;

    /* renamed from: p */
    public static volatile InterfaceC88513c<? super AbstractC80838f, ? super InterfaceC66731b, ? extends InterfaceC66731b> f299596p;

    /* renamed from: q */
    public static volatile InterfaceC88513c<? super AbstractC80842j, ? super InterfaceC80843k, ? extends InterfaceC80843k> f299597q;

    /* renamed from: r */
    public static volatile InterfaceC88513c<? super AbstractC80849q, ? super InterfaceC80856x, ? extends InterfaceC80856x> f299598r;

    /* renamed from: s */
    public static volatile InterfaceC88513c<? super AbstractC80858z, ? super InterfaceC80832a0, ? extends InterfaceC80832a0> f299599s;

    /* renamed from: t */
    public static volatile InterfaceC88513c<? super AbstractC80833b, ? super InterfaceC80835c, ? extends InterfaceC80835c> f299600t;

    /* renamed from: u */
    public static volatile boolean f299601u;

    /* renamed from: v */
    public static volatile boolean f299602v;

    /* renamed from: A */
    public static <T> InterfaceC80856x<? super T> m233732A(AbstractC80849q<T> abstractC80849q, InterfaceC80856x<? super T> interfaceC80856x) {
        InterfaceC88513c<? super AbstractC80849q, ? super InterfaceC80856x, ? extends InterfaceC80856x> interfaceC88513c = f299598r;
        return interfaceC88513c != null ? (InterfaceC80856x) m233736a(interfaceC88513c, abstractC80849q, interfaceC80856x) : interfaceC80856x;
    }

    /* renamed from: B */
    public static <T> InterfaceC80832a0<? super T> m233733B(AbstractC80858z<T> abstractC80858z, InterfaceC80832a0<? super T> interfaceC80832a0) {
        InterfaceC88513c<? super AbstractC80858z, ? super InterfaceC80832a0, ? extends InterfaceC80832a0> interfaceC88513c = f299599s;
        return interfaceC88513c != null ? (InterfaceC80832a0) m233736a(interfaceC88513c, abstractC80858z, interfaceC80832a0) : interfaceC80832a0;
    }

    /* renamed from: C */
    public static void m233734C(InterfaceC88517g<? super Throwable> interfaceC88517g) {
        if (f299601u) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f299581a = interfaceC88517g;
    }

    /* renamed from: D */
    public static void m233735D(Throwable th4) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th4);
    }

    /* renamed from: a */
    public static <T, U, R> R m233736a(InterfaceC88513c<T, U, R> interfaceC88513c, T t14, U u14) {
        try {
            return interfaceC88513c.apply(t14, u14);
        } catch (Throwable th4) {
            throw C60986j.m190459g(th4);
        }
    }

    /* renamed from: b */
    public static <T, R> R m233737b(InterfaceC88525o<T, R> interfaceC88525o, T t14) {
        try {
            return interfaceC88525o.apply(t14);
        } catch (Throwable th4) {
            throw C60986j.m190459g(th4);
        }
    }

    /* renamed from: c */
    public static AbstractC80857y m233738c(InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> interfaceC88525o, InterfaceC88528r<AbstractC80857y> interfaceC88528r) {
        Object objM233737b = m233737b(interfaceC88525o, interfaceC88528r);
        Objects.requireNonNull(objM233737b, "Scheduler Supplier result can't be null");
        return (AbstractC80857y) objM233737b;
    }

    /* renamed from: d */
    public static AbstractC80857y m233739d(InterfaceC88528r<AbstractC80857y> interfaceC88528r) {
        try {
            AbstractC80857y abstractC80857y = interfaceC88528r.get();
            Objects.requireNonNull(abstractC80857y, "Scheduler Supplier result can't be null");
            return abstractC80857y;
        } catch (Throwable th4) {
            throw C60986j.m190459g(th4);
        }
    }

    /* renamed from: e */
    public static AbstractC80857y m233740e(Executor executor, boolean z14, boolean z15) {
        return new C53190d(executor, z14, z15);
    }

    /* renamed from: f */
    public static AbstractC80857y m233741f(InterfaceC88528r<AbstractC80857y> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "Scheduler Supplier can't be null");
        InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> interfaceC88525o = f299583c;
        return interfaceC88525o == null ? m233739d(interfaceC88528r) : m233738c(interfaceC88525o, interfaceC88528r);
    }

    /* renamed from: g */
    public static AbstractC80857y m233742g(InterfaceC88528r<AbstractC80857y> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "Scheduler Supplier can't be null");
        InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> interfaceC88525o = f299585e;
        return interfaceC88525o == null ? m233739d(interfaceC88528r) : m233738c(interfaceC88525o, interfaceC88528r);
    }

    /* renamed from: h */
    public static AbstractC80857y m233743h(InterfaceC88528r<AbstractC80857y> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "Scheduler Supplier can't be null");
        InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> interfaceC88525o = f299586f;
        return interfaceC88525o == null ? m233739d(interfaceC88528r) : m233738c(interfaceC88525o, interfaceC88528r);
    }

    /* renamed from: i */
    public static AbstractC80857y m233744i(InterfaceC88528r<AbstractC80857y> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "Scheduler Supplier can't be null");
        InterfaceC88525o<? super InterfaceC88528r<AbstractC80857y>, ? extends AbstractC80857y> interfaceC88525o = f299584d;
        return interfaceC88525o == null ? m233739d(interfaceC88528r) : m233738c(interfaceC88525o, interfaceC88528r);
    }

    /* renamed from: j */
    public static boolean m233745j(Throwable th4) {
        return (th4 instanceof OnErrorNotImplementedException) || (th4 instanceof MissingBackpressureException) || (th4 instanceof QueueOverflowException) || (th4 instanceof IllegalStateException) || (th4 instanceof NullPointerException) || (th4 instanceof IllegalArgumentException) || (th4 instanceof CompositeException);
    }

    /* renamed from: k */
    public static boolean m233746k() {
        return f299602v;
    }

    /* renamed from: l */
    public static <T> AbstractC65979a<T> m233747l(AbstractC65979a<T> abstractC65979a) {
        InterfaceC88525o<? super AbstractC65979a, ? extends AbstractC65979a> interfaceC88525o = f299592l;
        return interfaceC88525o != null ? (AbstractC65979a) m233737b(interfaceC88525o, abstractC65979a) : abstractC65979a;
    }

    /* renamed from: m */
    public static AbstractC80833b m233748m(AbstractC80833b abstractC80833b) {
        InterfaceC88525o<? super AbstractC80833b, ? extends AbstractC80833b> interfaceC88525o = f299595o;
        return interfaceC88525o != null ? (AbstractC80833b) m233737b(interfaceC88525o, abstractC80833b) : abstractC80833b;
    }

    /* renamed from: n */
    public static <T> AbstractC80838f<T> m233749n(AbstractC80838f<T> abstractC80838f) {
        InterfaceC88525o<? super AbstractC80838f, ? extends AbstractC80838f> interfaceC88525o = f299590j;
        return interfaceC88525o != null ? (AbstractC80838f) m233737b(interfaceC88525o, abstractC80838f) : abstractC80838f;
    }

    /* renamed from: o */
    public static <T> AbstractC80842j<T> m233750o(AbstractC80842j<T> abstractC80842j) {
        InterfaceC88525o<? super AbstractC80842j, ? extends AbstractC80842j> interfaceC88525o = f299593m;
        return interfaceC88525o != null ? (AbstractC80842j) m233737b(interfaceC88525o, abstractC80842j) : abstractC80842j;
    }

    /* renamed from: p */
    public static <T> AbstractC80849q<T> m233751p(AbstractC80849q<T> abstractC80849q) {
        InterfaceC88525o<? super AbstractC80849q, ? extends AbstractC80849q> interfaceC88525o = f299591k;
        return interfaceC88525o != null ? (AbstractC80849q) m233737b(interfaceC88525o, abstractC80849q) : abstractC80849q;
    }

    /* renamed from: q */
    public static <T> AbstractC80858z<T> m233752q(AbstractC80858z<T> abstractC80858z) {
        InterfaceC88525o<? super AbstractC80858z, ? extends AbstractC80858z> interfaceC88525o = f299594n;
        return interfaceC88525o != null ? (AbstractC80858z) m233737b(interfaceC88525o, abstractC80858z) : abstractC80858z;
    }

    /* renamed from: r */
    public static boolean m233753r() {
        return false;
    }

    /* renamed from: s */
    public static AbstractC80857y m233754s(AbstractC80857y abstractC80857y) {
        InterfaceC88525o<? super AbstractC80857y, ? extends AbstractC80857y> interfaceC88525o = f299587g;
        return interfaceC88525o == null ? abstractC80857y : (AbstractC80857y) m233737b(interfaceC88525o, abstractC80857y);
    }

    /* renamed from: t */
    public static void m233755t(Throwable th4) {
        InterfaceC88517g<? super Throwable> interfaceC88517g = f299581a;
        if (th4 == null) {
            th4 = C60986j.m190454b("onError called with a null Throwable.");
        } else if (!m233745j(th4)) {
            th4 = new UndeliverableException(th4);
        }
        if (interfaceC88517g != null) {
            try {
                interfaceC88517g.accept(th4);
                return;
            } catch (Throwable th5) {
                th5.printStackTrace();
                m233735D(th5);
            }
        }
        th4.printStackTrace();
        m233735D(th4);
    }

    /* renamed from: u */
    public static AbstractC80857y m233756u(AbstractC80857y abstractC80857y) {
        InterfaceC88525o<? super AbstractC80857y, ? extends AbstractC80857y> interfaceC88525o = f299589i;
        return interfaceC88525o == null ? abstractC80857y : (AbstractC80857y) m233737b(interfaceC88525o, abstractC80857y);
    }

    /* renamed from: v */
    public static Runnable m233757v(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        InterfaceC88525o<? super Runnable, ? extends Runnable> interfaceC88525o = f299582b;
        return interfaceC88525o == null ? runnable : (Runnable) m233737b(interfaceC88525o, runnable);
    }

    /* renamed from: w */
    public static AbstractC80857y m233758w(AbstractC80857y abstractC80857y) {
        InterfaceC88525o<? super AbstractC80857y, ? extends AbstractC80857y> interfaceC88525o = f299588h;
        return interfaceC88525o == null ? abstractC80857y : (AbstractC80857y) m233737b(interfaceC88525o, abstractC80857y);
    }

    /* renamed from: x */
    public static <T> InterfaceC66731b<? super T> m233759x(AbstractC80838f<T> abstractC80838f, InterfaceC66731b<? super T> interfaceC66731b) {
        InterfaceC88513c<? super AbstractC80838f, ? super InterfaceC66731b, ? extends InterfaceC66731b> interfaceC88513c = f299596p;
        return interfaceC88513c != null ? (InterfaceC66731b) m233736a(interfaceC88513c, abstractC80838f, interfaceC66731b) : interfaceC66731b;
    }

    /* renamed from: y */
    public static InterfaceC80835c m233760y(AbstractC80833b abstractC80833b, InterfaceC80835c interfaceC80835c) {
        InterfaceC88513c<? super AbstractC80833b, ? super InterfaceC80835c, ? extends InterfaceC80835c> interfaceC88513c = f299600t;
        return interfaceC88513c != null ? (InterfaceC80835c) m233736a(interfaceC88513c, abstractC80833b, interfaceC80835c) : interfaceC80835c;
    }

    /* renamed from: z */
    public static <T> InterfaceC80843k<? super T> m233761z(AbstractC80842j<T> abstractC80842j, InterfaceC80843k<? super T> interfaceC80843k) {
        InterfaceC88513c<? super AbstractC80842j, ? super InterfaceC80843k, ? extends InterfaceC80843k> interfaceC88513c = f299597q;
        return interfaceC88513c != null ? (InterfaceC80843k) m233736a(interfaceC88513c, abstractC80842j, interfaceC80843k) : interfaceC80843k;
    }
}
