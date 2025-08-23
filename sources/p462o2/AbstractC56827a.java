package p462o2;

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

/* compiled from: AbstractResolvableFuture.java */
/* renamed from: o2.a */
/* loaded from: classes.dex */
public abstract class AbstractC56827a<V> implements InterfaceFutureC19207o<V> {

    /* renamed from: g */
    public static final boolean f225111g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: h */
    public static final Logger f225112h = Logger.getLogger(AbstractC56827a.class.getName());

    /* renamed from: i */
    public static final b f225113i;

    /* renamed from: j */
    public static final Object f225114j;

    /* renamed from: d */
    public volatile Object f225115d;

    /* renamed from: e */
    public volatile e f225116e;

    /* renamed from: f */
    public volatile i f225117f;

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$b */
    public static abstract class b {
        public b() {
        }

        /* renamed from: a */
        public abstract boolean mo177239a(AbstractC56827a<?> abstractC56827a, e eVar, e eVar2);

        /* renamed from: b */
        public abstract boolean mo177240b(AbstractC56827a<?> abstractC56827a, Object obj, Object obj2);

        /* renamed from: c */
        public abstract boolean mo177241c(AbstractC56827a<?> abstractC56827a, i iVar, i iVar2);

        /* renamed from: d */
        public abstract void mo177242d(i iVar, i iVar2);

        /* renamed from: e */
        public abstract void mo177243e(i iVar, Thread thread);
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$c */
    public static final class c {

        /* renamed from: c */
        public static final c f225118c;

        /* renamed from: d */
        public static final c f225119d;

        /* renamed from: a */
        public final boolean f225120a;

        /* renamed from: b */
        public final Throwable f225121b;

        static {
            if (AbstractC56827a.f225111g) {
                f225119d = null;
                f225118c = null;
            } else {
                f225119d = new c(false, null);
                f225118c = new c(true, null);
            }
        }

        public c(boolean z14, Throwable th4) {
            this.f225120a = z14;
            this.f225121b = th4;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$d */
    public static final class d {

        /* renamed from: b */
        public static final d f225122b = new d(new a("Failure occurred while trying to finish a future."));

        /* renamed from: a */
        public final Throwable f225123a;

        /* compiled from: AbstractResolvableFuture.java */
        /* renamed from: o2.a$d$a */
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
            this.f225123a = (Throwable) AbstractC56827a.m177223k(th4);
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$e */
    public static final class e {

        /* renamed from: d */
        public static final e f225124d = new e(null, null);

        /* renamed from: a */
        public final Runnable f225125a;

        /* renamed from: b */
        public final Executor f225126b;

        /* renamed from: c */
        public e f225127c;

        public e(Runnable runnable, Executor executor) {
            this.f225125a = runnable;
            this.f225126b = executor;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$f */
    public static final class f extends b {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater<i, Thread> f225128a;

        /* renamed from: b */
        public final AtomicReferenceFieldUpdater<i, i> f225129b;

        /* renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC56827a, i> f225130c;

        /* renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC56827a, e> f225131d;

        /* renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC56827a, Object> f225132e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC56827a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC56827a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC56827a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f225128a = atomicReferenceFieldUpdater;
            this.f225129b = atomicReferenceFieldUpdater2;
            this.f225130c = atomicReferenceFieldUpdater3;
            this.f225131d = atomicReferenceFieldUpdater4;
            this.f225132e = atomicReferenceFieldUpdater5;
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: a */
        public boolean mo177239a(AbstractC56827a<?> abstractC56827a, e eVar, e eVar2) {
            return C56828b.m177246a(this.f225131d, abstractC56827a, eVar, eVar2);
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: b */
        public boolean mo177240b(AbstractC56827a<?> abstractC56827a, Object obj, Object obj2) {
            return C56828b.m177246a(this.f225132e, abstractC56827a, obj, obj2);
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: c */
        public boolean mo177241c(AbstractC56827a<?> abstractC56827a, i iVar, i iVar2) {
            return C56828b.m177246a(this.f225130c, abstractC56827a, iVar, iVar2);
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: d */
        public void mo177242d(i iVar, i iVar2) {
            this.f225129b.lazySet(iVar, iVar2);
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: e */
        public void mo177243e(i iVar, Thread thread) {
            this.f225128a.lazySet(iVar, thread);
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$g */
    public static final class g<V> implements Runnable {

        /* renamed from: d */
        public final AbstractC56827a<V> f225133d;

        /* renamed from: e */
        public final InterfaceFutureC19207o<? extends V> f225134e;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f225133d.f225115d != this) {
                return;
            }
            if (AbstractC56827a.f225113i.mo177240b(this.f225133d, this, AbstractC56827a.m177226r(this.f225134e))) {
                AbstractC56827a.m177224m(this.f225133d);
            }
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: a */
        public boolean mo177239a(AbstractC56827a<?> abstractC56827a, e eVar, e eVar2) {
            synchronized (abstractC56827a) {
                try {
                    if (abstractC56827a.f225116e != eVar) {
                        return false;
                    }
                    abstractC56827a.f225116e = eVar2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: b */
        public boolean mo177240b(AbstractC56827a<?> abstractC56827a, Object obj, Object obj2) {
            synchronized (abstractC56827a) {
                try {
                    if (abstractC56827a.f225115d != obj) {
                        return false;
                    }
                    abstractC56827a.f225115d = obj2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: c */
        public boolean mo177241c(AbstractC56827a<?> abstractC56827a, i iVar, i iVar2) {
            synchronized (abstractC56827a) {
                try {
                    if (abstractC56827a.f225117f != iVar) {
                        return false;
                    }
                    abstractC56827a.f225117f = iVar2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: d */
        public void mo177242d(i iVar, i iVar2) {
            iVar.f225137b = iVar2;
        }

        @Override // p462o2.AbstractC56827a.b
        /* renamed from: e */
        public void mo177243e(i iVar, Thread thread) {
            iVar.f225136a = thread;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: o2.a$i */
    public static final class i {

        /* renamed from: c */
        public static final i f225135c = new i(false);

        /* renamed from: a */
        public volatile Thread f225136a;

        /* renamed from: b */
        public volatile i f225137b;

        public i(boolean z14) {
        }

        /* renamed from: a */
        public void m177244a(i iVar) {
            AbstractC56827a.f225113i.mo177242d(this, iVar);
        }

        /* renamed from: b */
        public void m177245b() {
            Thread thread = this.f225136a;
            if (thread != null) {
                this.f225136a = null;
                LockSupport.unpark(thread);
            }
        }

        public i() {
            AbstractC56827a.f225113i.mo177243e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC56827a.class, i.class, PhoneLaunchActivity.TAG), AtomicReferenceFieldUpdater.newUpdater(AbstractC56827a.class, e.class, "e"), AtomicReferenceFieldUpdater.newUpdater(AbstractC56827a.class, Object.class, "d"));
            th = null;
        } catch (Throwable th4) {
            th = th4;
            hVar = new h();
        }
        f225113i = hVar;
        if (th != null) {
            f225112h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f225114j = new Object();
    }

    /* renamed from: i */
    public static CancellationException m177222i(String str, Throwable th4) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th4);
        return cancellationException;
    }

    @NonNull
    /* renamed from: k */
    public static <T> T m177223k(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: m */
    public static void m177224m(AbstractC56827a<?> abstractC56827a) {
        e eVar = null;
        while (true) {
            abstractC56827a.m177234v();
            abstractC56827a.mo104725b();
            e eVarM177230l = abstractC56827a.m177230l(eVar);
            while (eVarM177230l != null) {
                eVar = eVarM177230l.f225127c;
                Runnable runnable = eVarM177230l.f225125a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC56827a = gVar.f225133d;
                    if (abstractC56827a.f225115d == gVar) {
                        if (f225113i.mo177240b(abstractC56827a, gVar, m177226r(gVar.f225134e))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    m177225p(runnable, eVarM177230l.f225126b);
                }
                eVarM177230l = eVar;
            }
            return;
        }
    }

    /* renamed from: p */
    public static void m177225p(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e14) {
            f225112h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e14);
        }
    }

    /* renamed from: r */
    public static Object m177226r(InterfaceFutureC19207o<?> interfaceFutureC19207o) {
        if (interfaceFutureC19207o instanceof AbstractC56827a) {
            Object obj = ((AbstractC56827a) interfaceFutureC19207o).f225115d;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.f225120a ? cVar.f225121b != null ? new c(false, cVar.f225121b) : c.f225119d : obj;
        }
        boolean zIsCancelled = interfaceFutureC19207o.isCancelled();
        if ((!f225111g) && zIsCancelled) {
            return c.f225119d;
        }
        try {
            Object objM177227s = m177227s(interfaceFutureC19207o);
            return objM177227s == null ? f225114j : objM177227s;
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

    /* renamed from: s */
    public static <V> V m177227s(Future<V> future) throws ExecutionException {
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

    /* renamed from: A */
    public final boolean m177228A() {
        Object obj = this.f225115d;
        return (obj instanceof c) && ((c) obj).f225120a;
    }

    /* renamed from: a */
    public final void m177229a(StringBuilder sb4) {
        try {
            Object objM177227s = m177227s(this);
            sb4.append("SUCCESS, result=[");
            sb4.append(m177238z(objM177227s));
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

    @Override // com.google.common.util.concurrent.InterfaceFutureC19207o
    public final void addListener(Runnable runnable, Executor executor) {
        m177223k(runnable);
        m177223k(executor);
        e eVar = this.f225116e;
        if (eVar != e.f225124d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f225127c = eVar;
                if (f225113i.mo177239a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f225116e;
                }
            } while (eVar != e.f225124d);
        }
        m177225p(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z14) {
        Object obj = this.f225115d;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        c cVar = f225111g ? new c(z14, new CancellationException("Future.cancel() was called.")) : z14 ? c.f225118c : c.f225119d;
        boolean z15 = false;
        while (true) {
            if (f225113i.mo177240b(this, obj, cVar)) {
                if (z14) {
                    this.m177232t();
                }
                m177224m(this);
                if (!(obj instanceof g)) {
                    break;
                }
                InterfaceFutureC19207o<? extends V> interfaceFutureC19207o = ((g) obj).f225134e;
                if (!(interfaceFutureC19207o instanceof AbstractC56827a)) {
                    interfaceFutureC19207o.cancel(z14);
                    break;
                }
                this = (AbstractC56827a) interfaceFutureC19207o;
                obj = this.f225115d;
                if (!(obj == null) && !(obj instanceof g)) {
                    break;
                }
                z15 = true;
            } else {
                obj = this.f225115d;
                if (!(obj instanceof g)) {
                    return z15;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j14);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f225115d;
        if ((obj != null) && (!(obj instanceof g))) {
            return m177231q(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f225117f;
            if (iVar != i.f225135c) {
                i iVar2 = new i();
                do {
                    iVar2.m177244a(iVar);
                    if (f225113i.mo177241c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m177235w(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f225115d;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m177231q(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m177235w(iVar2);
                    } else {
                        iVar = this.f225117f;
                    }
                } while (iVar != i.f225135c);
            }
            return m177231q(this.f225115d);
        }
        while (nanos > 0) {
            Object obj3 = this.f225115d;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m177231q(obj3);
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
        return this.f225115d instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r2 instanceof g)) & (this.f225115d != null);
    }

    /* renamed from: l */
    public final e m177230l(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f225116e;
        } while (!f225113i.mo177239a(this, eVar2, e.f225124d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f225127c;
            eVar.f225127c = eVar3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final V m177231q(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m177222i("Task was cancelled.", ((c) obj).f225121b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f225123a);
        }
        if (obj == f225114j) {
            return null;
        }
        return obj;
    }

    public String toString() {
        String strMo177233u;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(super.toString());
        sb4.append("[status=");
        if (isCancelled()) {
            sb4.append("CANCELLED");
        } else if (isDone()) {
            m177229a(sb4);
        } else {
            try {
                strMo177233u = mo177233u();
            } catch (RuntimeException e14) {
                strMo177233u = "Exception thrown from implementation: " + e14.getClass();
            }
            if (strMo177233u != null && !strMo177233u.isEmpty()) {
                sb4.append("PENDING, info=[");
                sb4.append(strMo177233u);
                sb4.append("]");
            } else if (isDone()) {
                m177229a(sb4);
            } else {
                sb4.append("PENDING");
            }
        }
        sb4.append("]");
        return sb4.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public String mo177233u() {
        Object obj = this.f225115d;
        if (obj instanceof g) {
            return "setFuture=[" + m177238z(((g) obj).f225134e) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* renamed from: v */
    public final void m177234v() {
        i iVar;
        do {
            iVar = this.f225117f;
        } while (!f225113i.mo177241c(this, iVar, i.f225135c));
        while (iVar != null) {
            iVar.m177245b();
            iVar = iVar.f225137b;
        }
    }

    /* renamed from: w */
    public final void m177235w(i iVar) {
        iVar.f225136a = null;
        while (true) {
            i iVar2 = this.f225117f;
            if (iVar2 == i.f225135c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f225137b;
                if (iVar2.f225136a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f225137b = iVar4;
                    if (iVar3.f225136a == null) {
                        break;
                    }
                } else if (!f225113i.mo177241c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    /* renamed from: x */
    public boolean mo177236x(V v14) {
        if (v14 == null) {
            v14 = (V) f225114j;
        }
        if (!f225113i.mo177240b(this, null, v14)) {
            return false;
        }
        m177224m(this);
        return true;
    }

    /* renamed from: y */
    public boolean mo177237y(Throwable th4) {
        if (!f225113i.mo177240b(this, null, new d((Throwable) m177223k(th4)))) {
            return false;
        }
        m177224m(this);
        return true;
    }

    /* renamed from: z */
    public final String m177238z(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* renamed from: b */
    public void mo104725b() {
    }

    /* renamed from: t */
    public void m177232t() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f225115d;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m177231q(obj2);
            }
            i iVar = this.f225117f;
            if (iVar != i.f225135c) {
                i iVar2 = new i();
                do {
                    iVar2.m177244a(iVar);
                    if (f225113i.mo177241c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f225115d;
                            } else {
                                m177235w(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m177231q(obj);
                    }
                    iVar = this.f225117f;
                } while (iVar != i.f225135c);
            }
            return m177231q(this.f225115d);
        }
        throw new InterruptedException();
    }
}
