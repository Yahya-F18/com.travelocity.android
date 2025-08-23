package com.google.common.util.concurrent;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import mm3.C52609q;
import mm3.C52615w;
import p462o2.C56828b;
import rm3.AbstractC65727a;
import rm3.C65728b;
import sun.misc.Unsafe;

/* compiled from: AbstractFuture.java */
/* renamed from: com.google.common.util.concurrent.b */
/* loaded from: classes10.dex */
public abstract class AbstractC19194b<V> extends AbstractC65727a implements InterfaceFutureC19207o<V> {
    private static final b ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    static final C19206n log;
    private volatile e listeners;
    private volatile Object value;
    private volatile l waiters;

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$b */
    public static abstract class b {
        public b() {
        }

        /* renamed from: a */
        public abstract boolean mo52248a(AbstractC19194b<?> abstractC19194b, e eVar, e eVar2);

        /* renamed from: b */
        public abstract boolean mo52249b(AbstractC19194b<?> abstractC19194b, Object obj, Object obj2);

        /* renamed from: c */
        public abstract boolean mo52250c(AbstractC19194b<?> abstractC19194b, l lVar, l lVar2);

        /* renamed from: d */
        public abstract e mo52251d(AbstractC19194b<?> abstractC19194b, e eVar);

        /* renamed from: e */
        public abstract l mo52252e(AbstractC19194b<?> abstractC19194b, l lVar);

        /* renamed from: f */
        public abstract void mo52253f(l lVar, l lVar2);

        /* renamed from: g */
        public abstract void mo52254g(l lVar, Thread thread);
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$c */
    public static final class c {

        /* renamed from: c */
        static final c f63376c;

        /* renamed from: d */
        static final c f63377d;

        /* renamed from: a */
        final boolean f63378a;

        /* renamed from: b */
        final Throwable f63379b;

        static {
            if (AbstractC19194b.GENERATE_CANCELLATION_CAUSES) {
                f63377d = null;
                f63376c = null;
            } else {
                f63377d = new c(false, null);
                f63376c = new c(true, null);
            }
        }

        public c(boolean z14, Throwable th4) {
            this.f63378a = z14;
            this.f63379b = th4;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$d */
    public static final class d {

        /* renamed from: b */
        static final d f63380b = new d(new a("Failure occurred while trying to finish a future."));

        /* renamed from: a */
        final Throwable f63381a;

        /* compiled from: AbstractFuture.java */
        /* renamed from: com.google.common.util.concurrent.b$d$a */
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
            this.f63381a = (Throwable) C52609q.m165296q(th4);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$f */
    public static final class f extends b {

        /* renamed from: a */
        final AtomicReferenceFieldUpdater<l, Thread> f63385a;

        /* renamed from: b */
        final AtomicReferenceFieldUpdater<l, l> f63386b;

        /* renamed from: c */
        final AtomicReferenceFieldUpdater<? super AbstractC19194b<?>, l> f63387c;

        /* renamed from: d */
        final AtomicReferenceFieldUpdater<? super AbstractC19194b<?>, e> f63388d;

        /* renamed from: e */
        final AtomicReferenceFieldUpdater<? super AbstractC19194b<?>, Object> f63389e;

        public f(AtomicReferenceFieldUpdater<l, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<l, l> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<? super AbstractC19194b<?>, l> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<? super AbstractC19194b<?>, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<? super AbstractC19194b<?>, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f63385a = atomicReferenceFieldUpdater;
            this.f63386b = atomicReferenceFieldUpdater2;
            this.f63387c = atomicReferenceFieldUpdater3;
            this.f63388d = atomicReferenceFieldUpdater4;
            this.f63389e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: a */
        public boolean mo52248a(AbstractC19194b<?> abstractC19194b, e eVar, e eVar2) {
            return C56828b.m177246a(this.f63388d, abstractC19194b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: b */
        public boolean mo52249b(AbstractC19194b<?> abstractC19194b, Object obj, Object obj2) {
            return C56828b.m177246a(this.f63389e, abstractC19194b, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: c */
        public boolean mo52250c(AbstractC19194b<?> abstractC19194b, l lVar, l lVar2) {
            return C56828b.m177246a(this.f63387c, abstractC19194b, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: d */
        public e mo52251d(AbstractC19194b<?> abstractC19194b, e eVar) {
            return this.f63388d.getAndSet(abstractC19194b, eVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: e */
        public l mo52252e(AbstractC19194b<?> abstractC19194b, l lVar) {
            return this.f63387c.getAndSet(abstractC19194b, lVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: f */
        public void mo52253f(l lVar, l lVar2) {
            this.f63386b.lazySet(lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: g */
        public void mo52254g(l lVar, Thread thread) {
            this.f63385a.lazySet(lVar, thread);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$g */
    public static final class g<V> implements Runnable {

        /* renamed from: d */
        final AbstractC19194b<V> f63390d;

        /* renamed from: e */
        final InterfaceFutureC19207o<? extends V> f63391e;

        public g(AbstractC19194b<V> abstractC19194b, InterfaceFutureC19207o<? extends V> interfaceFutureC19207o) {
            this.f63390d = abstractC19194b;
            this.f63391e = interfaceFutureC19207o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC19194b) this.f63390d).value != this) {
                return;
            }
            if (AbstractC19194b.ATOMIC_HELPER.mo52249b(this.f63390d, this, AbstractC19194b.getFutureValue(this.f63391e))) {
                AbstractC19194b.complete(this.f63390d, false);
            }
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: a */
        public boolean mo52248a(AbstractC19194b<?> abstractC19194b, e eVar, e eVar2) {
            synchronized (abstractC19194b) {
                try {
                    if (((AbstractC19194b) abstractC19194b).listeners != eVar) {
                        return false;
                    }
                    ((AbstractC19194b) abstractC19194b).listeners = eVar2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: b */
        public boolean mo52249b(AbstractC19194b<?> abstractC19194b, Object obj, Object obj2) {
            synchronized (abstractC19194b) {
                try {
                    if (((AbstractC19194b) abstractC19194b).value != obj) {
                        return false;
                    }
                    ((AbstractC19194b) abstractC19194b).value = obj2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: c */
        public boolean mo52250c(AbstractC19194b<?> abstractC19194b, l lVar, l lVar2) {
            synchronized (abstractC19194b) {
                try {
                    if (((AbstractC19194b) abstractC19194b).waiters != lVar) {
                        return false;
                    }
                    ((AbstractC19194b) abstractC19194b).waiters = lVar2;
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: d */
        public e mo52251d(AbstractC19194b<?> abstractC19194b, e eVar) {
            e eVar2;
            synchronized (abstractC19194b) {
                try {
                    eVar2 = ((AbstractC19194b) abstractC19194b).listeners;
                    if (eVar2 != eVar) {
                        ((AbstractC19194b) abstractC19194b).listeners = eVar;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: e */
        public l mo52252e(AbstractC19194b<?> abstractC19194b, l lVar) {
            l lVar2;
            synchronized (abstractC19194b) {
                try {
                    lVar2 = ((AbstractC19194b) abstractC19194b).waiters;
                    if (lVar2 != lVar) {
                        ((AbstractC19194b) abstractC19194b).waiters = lVar;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: f */
        public void mo52253f(l lVar, l lVar2) {
            lVar.next = lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: g */
        public void mo52254g(l lVar, Thread thread) {
            lVar.thread = thread;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$i */
    public interface i<V> extends InterfaceFutureC19207o<V> {
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$j */
    public static abstract class j<V> extends AbstractC19194b<V> implements i<V> {
        @Override // com.google.common.util.concurrent.AbstractC19194b, com.google.common.util.concurrent.InterfaceFutureC19207o
        public final void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final boolean cancel(boolean z14) {
            return super.cancel(z14);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final V get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j14, timeUnit);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$k */
    public static final class k extends b {

        /* renamed from: a */
        static final Unsafe f63392a;

        /* renamed from: b */
        static final long f63393b;

        /* renamed from: c */
        static final long f63394c;

        /* renamed from: d */
        static final long f63395d;

        /* renamed from: e */
        static final long f63396e;

        /* renamed from: f */
        static final long f63397f;

        /* compiled from: AbstractFuture.java */
        /* renamed from: com.google.common.util.concurrent.b$k$a */
        public class a implements PrivilegedExceptionAction<Unsafe> {
            @Override // java.security.PrivilegedExceptionAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e14) {
                    throw new RuntimeException("Could not initialize intrinsics", e14.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f63394c = unsafe.objectFieldOffset(AbstractC19194b.class.getDeclaredField("waiters"));
                f63393b = unsafe.objectFieldOffset(AbstractC19194b.class.getDeclaredField("listeners"));
                f63395d = unsafe.objectFieldOffset(AbstractC19194b.class.getDeclaredField("value"));
                f63396e = unsafe.objectFieldOffset(l.class.getDeclaredField("thread"));
                f63397f = unsafe.objectFieldOffset(l.class.getDeclaredField("next"));
                f63392a = unsafe;
            } catch (NoSuchFieldException e15) {
                throw new RuntimeException(e15);
            }
        }

        public k() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: a */
        public boolean mo52248a(AbstractC19194b<?> abstractC19194b, e eVar, e eVar2) {
            return C19195c.m52258a(f63392a, abstractC19194b, f63393b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: b */
        public boolean mo52249b(AbstractC19194b<?> abstractC19194b, Object obj, Object obj2) {
            return C19195c.m52258a(f63392a, abstractC19194b, f63395d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: c */
        public boolean mo52250c(AbstractC19194b<?> abstractC19194b, l lVar, l lVar2) {
            return C19195c.m52258a(f63392a, abstractC19194b, f63394c, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: d */
        public e mo52251d(AbstractC19194b<?> abstractC19194b, e eVar) {
            e eVar2;
            do {
                eVar2 = ((AbstractC19194b) abstractC19194b).listeners;
                if (eVar == eVar2) {
                    break;
                }
            } while (!mo52248a(abstractC19194b, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: e */
        public l mo52252e(AbstractC19194b<?> abstractC19194b, l lVar) {
            l lVar2;
            do {
                lVar2 = ((AbstractC19194b) abstractC19194b).waiters;
                if (lVar == lVar2) {
                    break;
                }
            } while (!mo52250c(abstractC19194b, lVar2, lVar));
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: f */
        public void mo52253f(l lVar, l lVar2) {
            f63392a.putObject(lVar, f63397f, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b.b
        /* renamed from: g */
        public void mo52254g(l lVar, Thread thread) {
            f63392a.putObject(lVar, f63396e, thread);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$l */
    public static final class l {

        /* renamed from: a */
        static final l f63398a = new l(false);
        volatile l next;
        volatile Thread thread;

        public l(boolean z14) {
        }

        /* renamed from: a */
        public void m52256a(l lVar) {
            AbstractC19194b.ATOMIC_HELPER.mo52253f(this, lVar);
        }

        /* renamed from: b */
        public void m52257b() {
            Thread thread = this.thread;
            if (thread != null) {
                this.thread = null;
                LockSupport.unpark(thread);
            }
        }

        public l() {
            AbstractC19194b.ATOMIC_HELPER.mo52254g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.util.concurrent.b$a] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    static {
        boolean z14;
        Throwable th4;
        b fVar;
        try {
            z14 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z14 = false;
        }
        GENERATE_CANCELLATION_CAUSES = z14;
        log = new C19206n(AbstractC19194b.class);
        ?? r34 = 0;
        r34 = 0;
        try {
            fVar = new k();
            th4 = null;
        } catch (Error | Exception e14) {
            th4 = e14;
            try {
                fVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "next"), AtomicReferenceFieldUpdater.newUpdater(AbstractC19194b.class, l.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractC19194b.class, e.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractC19194b.class, Object.class, "value"));
            } catch (Error | Exception e15) {
                h hVar = new h();
                r34 = e15;
                fVar = hVar;
            }
        }
        ATOMIC_HELPER = fVar;
        if (r34 != 0) {
            C19206n c19206n = log;
            Logger loggerM52276a = c19206n.m52276a();
            Level level = Level.SEVERE;
            loggerM52276a.log(level, "UnsafeAtomicHelper is broken!", th4);
            c19206n.m52276a().log(level, "SafeAtomicHelper is broken!", r34);
        }
        NULL = new Object();
    }

    private void addDoneString(StringBuilder sb4) {
        try {
            Object uninterruptibly = getUninterruptibly(this);
            sb4.append("SUCCESS, result=[");
            appendResultObject(sb4, uninterruptibly);
            sb4.append("]");
        } catch (CancellationException unused) {
            sb4.append("CANCELLED");
        } catch (ExecutionException e14) {
            sb4.append("FAILURE, cause=[");
            sb4.append(e14.getCause());
            sb4.append("]");
        } catch (Exception e15) {
            sb4.append("UNKNOWN, cause=[");
            sb4.append(e15.getClass());
            sb4.append(" thrown from get()]");
        }
    }

    private void addPendingString(StringBuilder sb4) {
        String strM165333a;
        int length = sb4.length();
        sb4.append("PENDING");
        Object obj = this.value;
        if (obj instanceof g) {
            sb4.append(", setFuture=[");
            appendUserObject(sb4, ((g) obj).f63391e);
            sb4.append("]");
        } else {
            try {
                strM165333a = C52615w.m165333a(pendingToString());
            } catch (Exception | StackOverflowError e14) {
                strM165333a = "Exception thrown from implementation: " + e14.getClass();
            }
            if (strM165333a != null) {
                sb4.append(", info=[");
                sb4.append(strM165333a);
                sb4.append("]");
            }
        }
        if (isDone()) {
            sb4.delete(length, sb4.length());
            addDoneString(sb4);
        }
    }

    private void appendResultObject(StringBuilder sb4, Object obj) {
        if (obj == null) {
            sb4.append("null");
        } else {
            if (obj == this) {
                sb4.append("this future");
                return;
            }
            sb4.append(obj.getClass().getName());
            sb4.append("@");
            sb4.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    private void appendUserObject(StringBuilder sb4, Object obj) {
        try {
            if (obj == this) {
                sb4.append("this future");
            } else {
                sb4.append(obj);
            }
        } catch (Exception | StackOverflowError e14) {
            sb4.append("Exception thrown from implementation: ");
            sb4.append(e14.getClass());
        }
    }

    private static CancellationException cancellationExceptionWithCause(String str, Throwable th4) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th4);
        return cancellationException;
    }

    private e clearListeners(e eVar) {
        e eVarMo52251d = ATOMIC_HELPER.mo52251d(this, e.f63382c);
        e eVar2 = eVar;
        while (eVarMo52251d != null) {
            e eVar3 = eVarMo52251d.next;
            eVarMo52251d.next = eVar2;
            eVar2 = eVarMo52251d;
            eVarMo52251d = eVar3;
        }
        return eVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void complete(AbstractC19194b<?> abstractC19194b, boolean z14) {
        e eVar = null;
        while (true) {
            abstractC19194b.releaseWaiters();
            if (z14) {
                abstractC19194b.interruptTask();
                z14 = false;
            }
            abstractC19194b.afterDone();
            e eVarClearListeners = abstractC19194b.clearListeners(eVar);
            while (eVarClearListeners != null) {
                eVar = eVarClearListeners.next;
                Runnable runnable = eVarClearListeners.f63383a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    abstractC19194b = gVar.f63390d;
                    if (((AbstractC19194b) abstractC19194b).value == gVar) {
                        if (ATOMIC_HELPER.mo52249b(abstractC19194b, gVar, getFutureValue(gVar.f63391e))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarClearListeners.f63384b;
                    Objects.requireNonNull(executor);
                    executeListener(runnable2, executor);
                }
                eVarClearListeners = eVar;
            }
            return;
        }
    }

    private static void executeListener(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e14) {
            log.m52276a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw cancellationExceptionWithCause("Task was cancelled.", ((c) obj).f63379b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f63381a);
        }
        return obj == NULL ? (V) C19209q.m52280b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object getFutureValue(InterfaceFutureC19207o<?> interfaceFutureC19207o) {
        Throwable thM206032a;
        if (interfaceFutureC19207o instanceof i) {
            Object cVar = ((AbstractC19194b) interfaceFutureC19207o).value;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f63378a) {
                    cVar = cVar2.f63379b != null ? new c(false, cVar2.f63379b) : c.f63377d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((interfaceFutureC19207o instanceof AbstractC65727a) && (thM206032a = C65728b.m206032a((AbstractC65727a) interfaceFutureC19207o)) != null) {
            return new d(thM206032a);
        }
        boolean zIsCancelled = interfaceFutureC19207o.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            c cVar3 = c.f63377d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object uninterruptibly = getUninterruptibly(interfaceFutureC19207o);
            if (!zIsCancelled) {
                return uninterruptibly == null ? NULL : uninterruptibly;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC19207o));
        } catch (Error | Exception e14) {
            return new d(e14);
        } catch (CancellationException e15) {
            if (zIsCancelled) {
                return new c(false, e15);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC19207o, e15));
        } catch (ExecutionException e16) {
            if (!zIsCancelled) {
                return new d(e16.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC19207o, e16));
        }
    }

    private static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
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

    private void releaseWaiters() {
        for (l lVarMo52252e = ATOMIC_HELPER.mo52252e(this, l.f63398a); lVarMo52252e != null; lVarMo52252e = lVarMo52252e.next) {
            lVarMo52252e.m52257b();
        }
    }

    private void removeWaiter(l lVar) {
        lVar.thread = null;
        while (true) {
            l lVar2 = this.waiters;
            if (lVar2 == l.f63398a) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.next;
                if (lVar2.thread != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.next = lVar4;
                    if (lVar3.thread == null) {
                        break;
                    }
                } else if (!ATOMIC_HELPER.mo52250c(this, lVar2, lVar4)) {
                    break;
                }
                lVar2 = lVar4;
            }
            return;
        }
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC19207o
    public void addListener(Runnable runnable, Executor executor) {
        e eVar;
        C52609q.m165297r(runnable, "Runnable was null.");
        C52609q.m165297r(executor, "Executor was null.");
        if (!isDone() && (eVar = this.listeners) != e.f63382c) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.next = eVar;
                if (ATOMIC_HELPER.mo52248a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.listeners;
                }
            } while (eVar != e.f63382c);
        }
        executeListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z14) {
        c cVar;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            cVar = new c(z14, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z14 ? c.f63376c : c.f63377d;
            Objects.requireNonNull(cVar);
        }
        boolean z15 = false;
        while (true) {
            if (ATOMIC_HELPER.mo52249b(this, obj, cVar)) {
                complete(this, z14);
                if (!(obj instanceof g)) {
                    break;
                }
                InterfaceFutureC19207o<? extends V> interfaceFutureC19207o = ((g) obj).f63391e;
                if (!(interfaceFutureC19207o instanceof i)) {
                    interfaceFutureC19207o.cancel(z14);
                    break;
                }
                this = (AbstractC19194b) interfaceFutureC19207o;
                obj = this.value;
                if (!(obj == null) && !(obj instanceof g)) {
                    break;
                }
                z15 = true;
            } else {
                obj = this.value;
                if (!(obj instanceof g)) {
                    return z15;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public V get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j14);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof g))) {
            return getDoneValue(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.waiters;
            if (lVar != l.f63398a) {
                l lVar2 = new l();
                do {
                    lVar2.m52256a(lVar);
                    if (ATOMIC_HELPER.mo52250c(this, lVar, lVar2)) {
                        do {
                            C19210r.m52281a(this, nanos);
                            if (Thread.interrupted()) {
                                removeWaiter(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return getDoneValue(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        removeWaiter(lVar2);
                    } else {
                        lVar = this.waiters;
                    }
                } while (lVar != l.f63398a);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return getDoneValue(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.value;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return getDoneValue(obj4);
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
    public boolean isCancelled() {
        return this.value instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r2 instanceof g)) & (this.value != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(V v14) {
        if (v14 == null) {
            v14 = (V) NULL;
        }
        if (!ATOMIC_HELPER.mo52249b(this, null, v14)) {
            return false;
        }
        complete(this, false);
        return true;
    }

    public boolean setException(Throwable th4) {
        if (!ATOMIC_HELPER.mo52249b(this, null, new d((Throwable) C52609q.m165296q(th4)))) {
            return false;
        }
        complete(this, false);
        return true;
    }

    public boolean setFuture(InterfaceFutureC19207o<? extends V> interfaceFutureC19207o) {
        d dVar;
        C52609q.m165296q(interfaceFutureC19207o);
        Object obj = this.value;
        if (obj == null) {
            if (interfaceFutureC19207o.isDone()) {
                if (!ATOMIC_HELPER.mo52249b(this, null, getFutureValue(interfaceFutureC19207o))) {
                    return false;
                }
                complete(this, false);
                return true;
            }
            g gVar = new g(this, interfaceFutureC19207o);
            if (ATOMIC_HELPER.mo52249b(this, null, gVar)) {
                try {
                    interfaceFutureC19207o.addListener(gVar, EnumC19198f.INSTANCE);
                } catch (Throwable th4) {
                    try {
                        dVar = new d(th4);
                    } catch (Error | Exception unused) {
                        dVar = d.f63380b;
                    }
                    ATOMIC_HELPER.mo52249b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof c) {
            interfaceFutureC19207o.cancel(((c) obj).f63378a);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb4.append(getClass().getSimpleName());
        } else {
            sb4.append(getClass().getName());
        }
        sb4.append('@');
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        sb4.append("[status=");
        if (isCancelled()) {
            sb4.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(sb4);
        } else {
            addPendingString(sb4);
        }
        sb4.append("]");
        return sb4.toString();
    }

    @Override // rm3.AbstractC65727a
    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof d) {
            return ((d) obj).f63381a;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof c) && ((c) obj).f63378a;
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: com.google.common.util.concurrent.b$e */
    public static final class e {

        /* renamed from: c */
        static final e f63382c = new e();

        /* renamed from: a */
        final Runnable f63383a;

        /* renamed from: b */
        final Executor f63384b;
        e next;

        public e(Runnable runnable, Executor executor) {
            this.f63383a = runnable;
            this.f63384b = executor;
        }

        public e() {
            this.f63383a = null;
            this.f63384b = null;
        }
    }

    public void afterDone() {
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return getDoneValue(obj2);
            }
            l lVar = this.waiters;
            if (lVar != l.f63398a) {
                l lVar2 = new l();
                do {
                    lVar2.m52256a(lVar);
                    if (ATOMIC_HELPER.mo52250c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                removeWaiter(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return getDoneValue(obj);
                    }
                    lVar = this.waiters;
                } while (lVar != l.f63398a);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return getDoneValue(obj3);
        }
        throw new InterruptedException();
    }
}
