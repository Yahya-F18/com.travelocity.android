package in3;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* compiled from: SequentialExecutor.java */
/* renamed from: in3.z */
/* loaded from: classes10.dex */
public final class ExecutorC35061z implements Executor {

    /* renamed from: i */
    public static final Logger f133594i = Logger.getLogger(ExecutorC35061z.class.getName());

    /* renamed from: d */
    public final Executor f133595d;

    /* renamed from: e */
    public final Deque<Runnable> f133596e = new ArrayDeque();

    /* renamed from: f */
    public c f133597f = c.IDLE;

    /* renamed from: g */
    public long f133598g = 0;

    /* renamed from: h */
    public final b f133599h = new b(this, null);

    /* compiled from: SequentialExecutor.java */
    /* renamed from: in3.z$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Runnable f133600d;

        public a(Runnable runnable) {
            this.f133600d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f133600d.run();
        }

        public String toString() {
            return this.f133600d.toString();
        }
    }

    /* compiled from: SequentialExecutor.java */
    /* renamed from: in3.z$b */
    public final class b implements Runnable {

        /* renamed from: d */
        public Runnable f133602d;

        public b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
            r2 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.f133602d.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            in3.ExecutorC35061z.f133594i.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f133602d, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.f133602d = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m104735a() {
            /*
                r8 = this;
                r0 = 0
                r1 = r0
            L2:
                in3.z r2 = in3.ExecutorC35061z.this     // Catch: java.lang.Throwable -> L58
                java.util.Deque r2 = in3.ExecutorC35061z.m104730a(r2)     // Catch: java.lang.Throwable -> L58
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L2d
                in3.z r0 = in3.ExecutorC35061z.this     // Catch: java.lang.Throwable -> L20
                in3.z$c r0 = in3.ExecutorC35061z.m104731b(r0)     // Catch: java.lang.Throwable -> L20
                in3.z$c r3 = in3.ExecutorC35061z.c.RUNNING     // Catch: java.lang.Throwable -> L20
                if (r0 != r3) goto L22
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
            L18:
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                r8.interrupt()
                goto L48
            L20:
                r8 = move-exception
                goto L7d
            L22:
                in3.z r0 = in3.ExecutorC35061z.this     // Catch: java.lang.Throwable -> L20
                in3.ExecutorC35061z.m104733d(r0)     // Catch: java.lang.Throwable -> L20
                in3.z r0 = in3.ExecutorC35061z.this     // Catch: java.lang.Throwable -> L20
                in3.ExecutorC35061z.m104732c(r0, r3)     // Catch: java.lang.Throwable -> L20
                r0 = 1
            L2d:
                in3.z r3 = in3.ExecutorC35061z.this     // Catch: java.lang.Throwable -> L20
                java.util.Deque r3 = in3.ExecutorC35061z.m104730a(r3)     // Catch: java.lang.Throwable -> L20
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
                r8.f133602d = r3     // Catch: java.lang.Throwable -> L20
                if (r3 != 0) goto L49
                in3.z r8 = in3.ExecutorC35061z.this     // Catch: java.lang.Throwable -> L20
                in3.z$c r0 = in3.ExecutorC35061z.c.IDLE     // Catch: java.lang.Throwable -> L20
                in3.ExecutorC35061z.m104732c(r8, r0)     // Catch: java.lang.Throwable -> L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
                goto L18
            L48:
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r8.f133602d     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
                r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            L55:
                r8.f133602d = r2     // Catch: java.lang.Throwable -> L58
                goto L2
            L58:
                r8 = move-exception
                goto L7f
            L5a:
                r0 = move-exception
                goto L7a
            L5c:
                r3 = move-exception
                java.util.logging.Logger r4 = in3.ExecutorC35061z.m104734e()     // Catch: java.lang.Throwable -> L5a
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
                r6.<init>()     // Catch: java.lang.Throwable -> L5a
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.Runnable r7 = r8.f133602d     // Catch: java.lang.Throwable -> L5a
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
                goto L55
            L7a:
                r8.f133602d = r2     // Catch: java.lang.Throwable -> L58
                throw r0     // Catch: java.lang.Throwable -> L58
            L7d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                throw r8     // Catch: java.lang.Throwable -> L58
            L7f:
                if (r1 == 0) goto L88
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L88:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: in3.ExecutorC35061z.b.m104735a():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m104735a();
            } catch (Error e14) {
                synchronized (ExecutorC35061z.this.f133596e) {
                    ExecutorC35061z.this.f133597f = c.IDLE;
                    throw e14;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f133602d;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + ExecutorC35061z.this.f133597f + "}";
        }

        public /* synthetic */ b(ExecutorC35061z executorC35061z, a aVar) {
            this();
        }
    }

    /* compiled from: SequentialExecutor.java */
    /* renamed from: in3.z$c */
    public enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public ExecutorC35061z(Executor executor) {
        this.f133595d = (Executor) Preconditions.checkNotNull(executor);
    }

    /* renamed from: d */
    public static /* synthetic */ long m104733d(ExecutorC35061z executorC35061z) {
        long j14 = executorC35061z.f133598g;
        executorC35061z.f133598g = 1 + j14;
        return j14;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute(java.lang.Runnable r8) {
        /*
            r7 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            java.util.Deque<java.lang.Runnable> r0 = r7.f133596e
            monitor-enter(r0)
            in3.z$c r1 = r7.f133597f     // Catch: java.lang.Throwable -> L6b
            in3.z$c r2 = in3.ExecutorC35061z.c.RUNNING     // Catch: java.lang.Throwable -> L6b
            if (r1 == r2) goto L6d
            in3.z$c r2 = in3.ExecutorC35061z.c.QUEUED     // Catch: java.lang.Throwable -> L6b
            if (r1 != r2) goto L11
            goto L6d
        L11:
            long r3 = r7.f133598g     // Catch: java.lang.Throwable -> L6b
            in3.z$a r1 = new in3.z$a     // Catch: java.lang.Throwable -> L6b
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L6b
            java.util.Deque<java.lang.Runnable> r8 = r7.f133596e     // Catch: java.lang.Throwable -> L6b
            r8.add(r1)     // Catch: java.lang.Throwable -> L6b
            in3.z$c r8 = in3.ExecutorC35061z.c.QUEUING     // Catch: java.lang.Throwable -> L6b
            r7.f133597f = r8     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            java.util.concurrent.Executor r0 = r7.f133595d     // Catch: java.lang.Throwable -> L44
            in3.z$b r5 = r7.f133599h     // Catch: java.lang.Throwable -> L44
            r0.execute(r5)     // Catch: java.lang.Throwable -> L44
            in3.z$c r0 = r7.f133597f
            if (r0 == r8) goto L2e
            return
        L2e:
            java.util.Deque<java.lang.Runnable> r0 = r7.f133596e
            monitor-enter(r0)
            long r5 = r7.f133598g     // Catch: java.lang.Throwable -> L3e
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L40
            in3.z$c r1 = r7.f133597f     // Catch: java.lang.Throwable -> L3e
            if (r1 != r8) goto L40
            r7.f133597f = r2     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            r7 = move-exception
            goto L42
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r7
        L44:
            r8 = move-exception
            java.util.Deque<java.lang.Runnable> r2 = r7.f133596e
            monitor-enter(r2)
            in3.z$c r0 = r7.f133597f     // Catch: java.lang.Throwable -> L53
            in3.z$c r3 = in3.ExecutorC35061z.c.IDLE     // Catch: java.lang.Throwable -> L53
            if (r0 == r3) goto L55
            in3.z$c r3 = in3.ExecutorC35061z.c.QUEUING     // Catch: java.lang.Throwable -> L53
            if (r0 != r3) goto L5f
            goto L55
        L53:
            r7 = move-exception
            goto L69
        L55:
            java.util.Deque<java.lang.Runnable> r7 = r7.f133596e     // Catch: java.lang.Throwable -> L53
            boolean r7 = r7.removeLastOccurrence(r1)     // Catch: java.lang.Throwable -> L53
            if (r7 == 0) goto L5f
            r7 = 1
            goto L60
        L5f:
            r7 = 0
        L60:
            boolean r0 = r8 instanceof java.util.concurrent.RejectedExecutionException     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L68
            if (r7 != 0) goto L68
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L53
            return
        L68:
            throw r8     // Catch: java.lang.Throwable -> L53
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L53
            throw r7
        L6b:
            r7 = move-exception
            goto L74
        L6d:
            java.util.Deque<java.lang.Runnable> r7 = r7.f133596e     // Catch: java.lang.Throwable -> L6b
            r7.add(r8)     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            return
        L74:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: in3.ExecutorC35061z.execute(java.lang.Runnable):void");
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f133595d + "}";
    }
}
