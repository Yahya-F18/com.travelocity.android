package p803z8;

import androidx.annotation.NonNull;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p462o2.C56828b;

/* compiled from: AbstractFuture.java */
/* renamed from: z8.a */
/* loaded from: classes12.dex */
public abstract class AbstractC86920a<V> implements InterfaceFutureC19207o<V> {

    /* renamed from: g */
    public static final boolean f358892g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: h */
    public static final Logger f358893h = Logger.getLogger(AbstractC86920a.class.getName());

    /* renamed from: i */
    public static final b f358894i;

    /* renamed from: j */
    public static final Object f358895j;

    /* renamed from: d */
    public volatile Object f358896d;

    /* renamed from: e */
    public volatile e f358897e;

    /* renamed from: f */
    public volatile i f358898f;

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$b */
    public static abstract class b {
        public b() {
        }

        /* renamed from: a */
        public abstract boolean mo272758a(AbstractC86920a<?> abstractC86920a, e eVar, e eVar2);

        /* renamed from: b */
        public abstract boolean mo272759b(AbstractC86920a<?> abstractC86920a, Object obj, Object obj2);

        /* renamed from: c */
        public abstract boolean mo272760c(AbstractC86920a<?> abstractC86920a, i iVar, i iVar2);

        /* renamed from: d */
        public abstract void mo272761d(i iVar, i iVar2);

        /* renamed from: e */
        public abstract void mo272762e(i iVar, Thread thread);
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$c */
    public static final class c {

        /* renamed from: c */
        public static final c f358899c;

        /* renamed from: d */
        public static final c f358900d;

        /* renamed from: a */
        public final boolean f358901a;

        /* renamed from: b */
        public final Throwable f358902b;

        static {
            if (AbstractC86920a.f358892g) {
                f358900d = null;
                f358899c = null;
            } else {
                f358900d = new c(false, null);
                f358899c = new c(true, null);
            }
        }

        public c(boolean z14, Throwable th4) {
            this.f358901a = z14;
            this.f358902b = th4;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$d */
    public static final class d {

        /* renamed from: b */
        public static final d f358903b = new d(new a("Failure occurred while trying to finish a future."));

        /* renamed from: a */
        public final Throwable f358904a;

        /* compiled from: AbstractFuture.java */
        /* renamed from: z8.a$d$a */
        public class a extends Throwable {
            public a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public d(Throwable th4) {
            this.f358904a = (Throwable) AbstractC86920a.m272742d(th4);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$e */
    public static final class e {

        /* renamed from: d */
        public static final e f358905d = new e(null, null);

        /* renamed from: a */
        public final Runnable f358906a;

        /* renamed from: b */
        public final Executor f358907b;

        /* renamed from: c */
        public e f358908c;

        public e(Runnable runnable, Executor executor) {
            this.f358906a = runnable;
            this.f358907b = executor;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$f */
    public static final class f extends b {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater<i, Thread> f358909a;

        /* renamed from: b */
        public final AtomicReferenceFieldUpdater<i, i> f358910b;

        /* renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC86920a, i> f358911c;

        /* renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC86920a, e> f358912d;

        /* renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC86920a, Object> f358913e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC86920a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC86920a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC86920a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f358909a = atomicReferenceFieldUpdater;
            this.f358910b = atomicReferenceFieldUpdater2;
            this.f358911c = atomicReferenceFieldUpdater3;
            this.f358912d = atomicReferenceFieldUpdater4;
            this.f358913e = atomicReferenceFieldUpdater5;
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: a */
        public boolean mo272758a(AbstractC86920a<?> abstractC86920a, e eVar, e eVar2) {
            return C56828b.m177246a(this.f358912d, abstractC86920a, eVar, eVar2);
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: b */
        public boolean mo272759b(AbstractC86920a<?> abstractC86920a, Object obj, Object obj2) {
            return C56828b.m177246a(this.f358913e, abstractC86920a, obj, obj2);
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: c */
        public boolean mo272760c(AbstractC86920a<?> abstractC86920a, i iVar, i iVar2) {
            return C56828b.m177246a(this.f358911c, abstractC86920a, iVar, iVar2);
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: d */
        public void mo272761d(i iVar, i iVar2) {
            this.f358910b.lazySet(iVar, iVar2);
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: e */
        public void mo272762e(i iVar, Thread thread) {
            this.f358909a.lazySet(iVar, thread);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$g */
    public static final class g<V> implements Runnable {

        /* renamed from: d */
        public final AbstractC86920a<V> f358914d;

        /* renamed from: e */
        public final InterfaceFutureC19207o<? extends V> f358915e;

        public g(AbstractC86920a<V> abstractC86920a, InterfaceFutureC19207o<? extends V> interfaceFutureC19207o) {
            this.f358914d = abstractC86920a;
            this.f358915e = interfaceFutureC19207o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f358914d.f358896d != this) {
                return;
            }
            if (AbstractC86920a.f358894i.mo272759b(this.f358914d, this, AbstractC86920a.m272746i(this.f358915e))) {
                AbstractC86920a.m272743f(this.f358914d);
            }
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: a */
        public boolean mo272758a(AbstractC86920a<?> abstractC86920a, e eVar, e eVar2) {
            synchronized (abstractC86920a) {
                try {
                    if (abstractC86920a.f358897e != eVar) {
                        return false;
                    }
                    abstractC86920a.f358897e = eVar2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: b */
        public boolean mo272759b(AbstractC86920a<?> abstractC86920a, Object obj, Object obj2) {
            synchronized (abstractC86920a) {
                try {
                    if (abstractC86920a.f358896d != obj) {
                        return false;
                    }
                    abstractC86920a.f358896d = obj2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: c */
        public boolean mo272760c(AbstractC86920a<?> abstractC86920a, i iVar, i iVar2) {
            synchronized (abstractC86920a) {
                try {
                    if (abstractC86920a.f358898f != iVar) {
                        return false;
                    }
                    abstractC86920a.f358898f = iVar2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: d */
        public void mo272761d(i iVar, i iVar2) {
            iVar.f358918b = iVar2;
        }

        @Override // p803z8.AbstractC86920a.b
        /* renamed from: e */
        public void mo272762e(i iVar, Thread thread) {
            iVar.f358917a = thread;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: z8.a$i */
    public static final class i {

        /* renamed from: c */
        public static final i f358916c = new i(false);

        /* renamed from: a */
        public volatile Thread f358917a;

        /* renamed from: b */
        public volatile i f358918b;

        public i(boolean z14) {
        }

        /* renamed from: a */
        public void m272763a(i iVar) {
            AbstractC86920a.f358894i.mo272761d(this, iVar);
        }

        /* renamed from: b */
        public void m272764b() {
            Thread thread = this.f358917a;
            if (thread != null) {
                this.f358917a = null;
                LockSupport.unpark(thread);
            }
        }

        public i() {
            AbstractC86920a.f358894i.mo272762e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC86920a.class, i.class, PhoneLaunchActivity.TAG), AtomicReferenceFieldUpdater.newUpdater(AbstractC86920a.class, e.class, "e"), AtomicReferenceFieldUpdater.newUpdater(AbstractC86920a.class, Object.class, "d"));
            th = null;
        } catch (Throwable th4) {
            th = th4;
            hVar = new h();
        }
        f358894i = hVar;
        if (th != null) {
            f358893h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f358895j = new Object();
    }

    /* renamed from: a */
    private void m272740a(StringBuilder sb4) {
        try {
            Object objM272747j = m272747j(this);
            sb4.append("SUCCESS, result=[");
            sb4.append(m272749r(objM272747j));
            sb4.append("]");
        } catch (CancellationException unused) {
            sb4.append("CANCELLED");
        } catch (RuntimeException e14) {
            sb4.append("UNKNOWN, cause=[");
            sb4.append(e14.getClass());
            sb4.append(" thrown from get()]");
        } catch (ExecutionException e15) {
            sb4.append("FAILURE, cause=[");
            sb4.append(e15.getCause());
            sb4.append("]");
        }
    }

    /* renamed from: c */
    private static CancellationException m272741c(String str, Throwable th4) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th4);
        return cancellationException;
    }

    @NonNull
    /* renamed from: d */
    public static <T> T m272742d(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: f */
    public static void m272743f(AbstractC86920a<?> abstractC86920a) {
        e eVar = null;
        while (true) {
            abstractC86920a.m272748m();
            abstractC86920a.m272750b();
            e eVarM272751e = abstractC86920a.m272751e(eVar);
            while (eVarM272751e != null) {
                eVar = eVarM272751e.f358908c;
                Runnable runnable = eVarM272751e.f358906a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC86920a = gVar.f358914d;
                    if (abstractC86920a.f358896d == gVar) {
                        if (f358894i.mo272759b(abstractC86920a, gVar, m272746i(gVar.f358915e))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    m272744g(runnable, eVarM272751e.f358907b);
                }
                eVarM272751e = eVar;
            }
            return;
        }
    }

    /* renamed from: g */
    private static void m272744g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e14) {
            f358893h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    private V m272745h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m272741c("Task was cancelled.", ((c) obj).f358902b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f358904a);
        }
        if (obj == f358895j) {
            return null;
        }
        return obj;
    }

    /* renamed from: i */
    public static Object m272746i(InterfaceFutureC19207o<?> interfaceFutureC19207o) {
        if (interfaceFutureC19207o instanceof AbstractC86920a) {
            Object obj = ((AbstractC86920a) interfaceFutureC19207o).f358896d;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.f358901a ? cVar.f358902b != null ? new c(false, cVar.f358902b) : c.f358900d : obj;
        }
        boolean zIsCancelled = interfaceFutureC19207o.isCancelled();
        if ((!f358892g) && zIsCancelled) {
            return c.f358900d;
        }
        try {
            Object objM272747j = m272747j(interfaceFutureC19207o);
            return objM272747j == null ? f358895j : objM272747j;
        } catch (CancellationException e14) {
            if (zIsCancelled) {
                return new c(false, e14);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC19207o, e14));
        } catch (ExecutionException e15) {
            return new d(e15.getCause());
        } catch (Throwable th4) {
            return new d(th4);
        }
    }

    /* renamed from: j */
    private static <V> V m272747j(Future<V> future) throws ExecutionException {
        V v14;
        boolean z14 = false;
        while (true) {
            try {
                v14 = future.get();
                break;
            } catch (InterruptedException unused) {
                z14 = true;
            } catch (Throwable th4) {
                if (z14) {
                    Thread.currentThread().interrupt();
                }
                throw th4;
            }
        }
        if (z14) {
            Thread.currentThread().interrupt();
        }
        return v14;
    }

    /* renamed from: m */
    private void m272748m() {
        i iVar;
        do {
            iVar = this.f358898f;
        } while (!f358894i.mo272760c(this, iVar, i.f358916c));
        while (iVar != null) {
            iVar.m272764b();
            iVar = iVar.f358918b;
        }
    }

    /* renamed from: r */
    private String m272749r(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC19207o
    public final void addListener(Runnable runnable, Executor executor) {
        m272742d(runnable);
        m272742d(executor);
        e eVar = this.f358897e;
        if (eVar != e.f358905d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f358908c = eVar;
                if (f358894i.mo272758a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f358897e;
                }
            } while (eVar != e.f358905d);
        }
        m272744g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z14) {
        Object obj = this.f358896d;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        c cVar = f358892g ? new c(z14, new CancellationException("Future.cancel() was called.")) : z14 ? c.f358899c : c.f358900d;
        boolean z15 = false;
        while (true) {
            if (f358894i.mo272759b(this, obj, cVar)) {
                if (z14) {
                    this.m272752k();
                }
                m272743f(this);
                if (!(obj instanceof g)) {
                    break;
                }
                InterfaceFutureC19207o<? extends V> interfaceFutureC19207o = ((g) obj).f358915e;
                if (!(interfaceFutureC19207o instanceof AbstractC86920a)) {
                    interfaceFutureC19207o.cancel(z14);
                    break;
                }
                this = (AbstractC86920a) interfaceFutureC19207o;
                obj = this.f358896d;
                if (!(obj == null) && !(obj instanceof g)) {
                    break;
                }
                z15 = true;
            } else {
                obj = this.f358896d;
                if (!(obj instanceof g)) {
                    return z15;
                }
            }
        }
        return true;
    }

    /* renamed from: e */
    public final e m272751e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f358897e;
        } while (!f358894i.mo272758a(this, eVar2, e.f358905d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f358908c;
            eVar.f358908c = eVar3;
        }
    }

    @Override // java.util.concurrent.Future
    public final V get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j14);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f358896d;
        if ((obj != null) && (!(obj instanceof g))) {
            return m272745h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f358898f;
            if (iVar != i.f358916c) {
                i iVar2 = new i();
                do {
                    iVar2.m272763a(iVar);
                    if (f358894i.mo272760c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m272754n(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f358896d;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m272745h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m272754n(iVar2);
                    } else {
                        iVar = this.f358898f;
                    }
                } while (iVar != i.f358916c);
            }
            return m272745h(this.f358896d);
        }
        while (nanos > 0) {
            Object obj3 = this.f358896d;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m272745h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j14 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j15 = -nanos;
            long jConvert = timeUnit.convert(j15, TimeUnit.NANOSECONDS);
            long nanos2 = j15 - timeUnit.toNanos(jConvert);
            boolean z14 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z14) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z14) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f358896d instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r2 instanceof g)) & (this.f358896d != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public String m272753l() {
        Object obj = this.f358896d;
        if (obj instanceof g) {
            return "setFuture=[" + m272749r(((g) obj).f358915e) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* renamed from: n */
    public final void m272754n(i iVar) {
        iVar.f358917a = null;
        while (true) {
            i iVar2 = this.f358898f;
            if (iVar2 == i.f358916c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f358918b;
                if (iVar2.f358917a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f358918b = iVar4;
                    if (iVar3.f358917a == null) {
                        break;
                    }
                } else if (!f358894i.mo272760c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    /* renamed from: o */
    public boolean mo272755o(V v14) {
        if (v14 == null) {
            v14 = (V) f358895j;
        }
        if (!f358894i.mo272759b(this, null, v14)) {
            return false;
        }
        m272743f(this);
        return true;
    }

    /* renamed from: p */
    public boolean mo272756p(Throwable th4) {
        if (!f358894i.mo272759b(this, null, new d((Throwable) m272742d(th4)))) {
            return false;
        }
        m272743f(this);
        return true;
    }

    /* renamed from: q */
    public boolean mo272757q(InterfaceFutureC19207o<? extends V> interfaceFutureC19207o) {
        d dVar;
        m272742d(interfaceFutureC19207o);
        Object obj = this.f358896d;
        if (obj == null) {
            if (interfaceFutureC19207o.isDone()) {
                if (!f358894i.mo272759b(this, null, m272746i(interfaceFutureC19207o))) {
                    return false;
                }
                m272743f(this);
                return true;
            }
            g gVar = new g(this, interfaceFutureC19207o);
            if (f358894i.mo272759b(this, null, gVar)) {
                try {
                    interfaceFutureC19207o.addListener(gVar, EnumC86921b.INSTANCE);
                } catch (Throwable th4) {
                    try {
                        dVar = new d(th4);
                    } catch (Throwable unused) {
                        dVar = d.f358903b;
                    }
                    f358894i.mo272759b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f358896d;
        }
        if (obj instanceof c) {
            interfaceFutureC19207o.cancel(((c) obj).f358901a);
        }
        return false;
    }

    public String toString() {
        String strM272753l;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(super.toString());
        sb4.append("[status=");
        if (isCancelled()) {
            sb4.append("CANCELLED");
        } else if (isDone()) {
            m272740a(sb4);
        } else {
            try {
                strM272753l = m272753l();
            } catch (RuntimeException e14) {
                strM272753l = "Exception thrown from implementation: " + e14.getClass();
            }
            if (strM272753l != null && !strM272753l.isEmpty()) {
                sb4.append("PENDING, info=[");
                sb4.append(strM272753l);
                sb4.append("]");
            } else if (isDone()) {
                m272740a(sb4);
            } else {
                sb4.append("PENDING");
            }
        }
        sb4.append("]");
        return sb4.toString();
    }

    /* renamed from: b */
    public void m272750b() {
    }

    /* renamed from: k */
    public void m272752k() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f358896d;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m272745h(obj2);
            }
            i iVar = this.f358898f;
            if (iVar != i.f358916c) {
                i iVar2 = new i();
                do {
                    iVar2.m272763a(iVar);
                    if (f358894i.mo272760c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f358896d;
                            } else {
                                m272754n(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m272745h(obj);
                    }
                    iVar = this.f358898f;
                } while (iVar != i.f358916c);
            }
            return m272745h(this.f358896d);
        }
        throw new InterruptedException();
    }
}
