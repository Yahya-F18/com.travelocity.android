package gw3;

import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.C20875c0;
import cw3.C20907x;
import io.ably.lib.transport.Defaults;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import xv3.C84048c;
import xv3.C84119s0;

/* compiled from: CoroutineScheduler.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0003V!<B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00032\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u0004\u0018\u00010\f*\b\u0018\u00010\u0011R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010\u0013J)\u0010)\u001a\u00020\u00192\n\u0010\u0014\u001a\u00060\u0011R\u00020\u00002\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u000e2\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000¢\u0006\u0004\b+\u0010,J\u001b\u00100\u001a\u00020\u00192\n\u0010/\u001a\u00060-j\u0002`.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J1\u0010:\u001a\u00020\u00192\n\u00107\u001a\u00060-j\u0002`.2\f\b\u0002\u00109\u001a\u00060\u000ej\u0002`82\b\b\u0002\u0010#\u001a\u00020\u000e¢\u0006\u0004\b:\u0010;J%\u0010<\u001a\u00020\f2\n\u00107\u001a\u00060-j\u0002`.2\n\u00109\u001a\u00060\u000ej\u0002`8¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0019¢\u0006\u0004\b>\u00103J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020F8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020F8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u001e\u0010O\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000L8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0011\u0010P\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bP\u0010 R\u000b\u0010R\u001a\u00020Q8\u0002X\u0082\u0004R\u000b\u0010S\u001a\u00020Q8\u0002X\u0082\u0004R\u000b\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¨\u0006W"}, m122960d2 = {"Lgw3/a;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lgw3/h;", "task", "", "b", "(Lgw3/h;)Z", "Lgw3/a$c;", Defaults.ABLY_VERSION_PARAM, "()Lgw3/a$c;", "worker", "r", "(Lgw3/a$c;)I", "stateSnapshot", "skipUnpark", "", "I", "(JZ)V", "state", "Z", "(J)Z", "i0", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "tailDispatch", "Y", "(Lgw3/a$c;Lgw3/h;Z)Lgw3/h;", "e", "oldIndex", "newIndex", "y", "(Lgw3/a$c;II)V", "x", "(Lgw3/a$c;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "command", "execute", "(Ljava/lang/Runnable;)V", "close", "()V", "timeout", "A", "(J)V", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", PhoneLaunchActivity.TAG, "(Ljava/lang/Runnable;ZZ)V", "d", "(Ljava/lang/Runnable;Z)Lgw3/h;", "Q", "toString", "()Ljava/lang/String;", "z", "(Lgw3/h;)V", "J", "g", "Ljava/lang/String;", "Lgw3/d;", "h", "Lgw3/d;", "globalCpuQueue", "i", "globalBlockingQueue", "Lcw3/x;", "j", "Lcw3/x;", "workers", "isTerminated", "", "parkedWorkersStack", "controlState", "_isTerminated", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw3.a */
/* loaded from: classes11.dex */
public final class ExecutorC30980a implements Executor, Closeable {

    /* renamed from: l */
    public static final /* synthetic */ AtomicLongFieldUpdater f115906l = AtomicLongFieldUpdater.newUpdater(ExecutorC30980a.class, "parkedWorkersStack$volatile");

    /* renamed from: m */
    public static final /* synthetic */ AtomicLongFieldUpdater f115907m = AtomicLongFieldUpdater.newUpdater(ExecutorC30980a.class, "controlState$volatile");

    /* renamed from: n */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f115908n = AtomicIntegerFieldUpdater.newUpdater(ExecutorC30980a.class, "_isTerminated$volatile");

    /* renamed from: o */
    @JvmField
    @NotNull
    public static final C20875c0 f115909o = new C20875c0("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public final int corePoolSize;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final int maxPoolSize;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public final long idleWorkerKeepAliveNs;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final String schedulerName;

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final C30983d globalCpuQueue;

    /* renamed from: i, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final C30983d globalBlockingQueue;

    /* renamed from: j, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final C20907x<c> workers;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* compiled from: CoroutineScheduler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw3.a$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f115917a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.f115929f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.f115928e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.f115927d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.f115930g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.f115931h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f115917a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CoroutineScheduler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lgw3/a$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw3.a$d */
    public static final class d {

        /* renamed from: d */
        public static final d f115927d = new d("CPU_ACQUIRED", 0);

        /* renamed from: e */
        public static final d f115928e = new d("BLOCKING", 1);

        /* renamed from: f */
        public static final d f115929f = new d("PARKING", 2);

        /* renamed from: g */
        public static final d f115930g = new d("DORMANT", 3);

        /* renamed from: h */
        public static final d f115931h = new d("TERMINATED", 4);

        /* renamed from: i */
        public static final /* synthetic */ d[] f115932i;

        /* renamed from: j */
        public static final /* synthetic */ EnumEntries f115933j;

        static {
            d[] dVarArrM92376a = m92376a();
            f115932i = dVarArrM92376a;
            f115933j = EnumEntriesKt.m123683a(dVarArrM92376a);
        }

        public d(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ d[] m92376a() {
            return new d[]{f115927d, f115928e, f115929f, f115930g, f115931h};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f115932i.clone();
        }
    }

    public ExecutorC30980a(int i14, int i15, long j14, @NotNull String str) {
        this.corePoolSize = i14;
        this.maxPoolSize = i15;
        this.idleWorkerKeepAliveNs = j14;
        this.schedulerName = str;
        if (i14 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i14 + " should be at least 1").toString());
        }
        if (i15 < i14) {
            throw new IllegalArgumentException(("Max pool size " + i15 + " should be greater than or equals to core pool size " + i14).toString());
        }
        if (i15 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i15 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j14 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j14 + " must be positive").toString());
        }
        this.globalCpuQueue = new C30983d();
        this.globalBlockingQueue = new C30983d();
        this.workers = new C20907x<>((i14 + 1) * 2);
        this.controlState$volatile = i14 << 42;
        this._isTerminated$volatile = 0;
    }

    /* renamed from: c0 */
    public static /* synthetic */ boolean m92335c0(ExecutorC30980a executorC30980a, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = f115907m.get(executorC30980a);
        }
        return executorC30980a.m92344Z(j14);
    }

    /* renamed from: g */
    public static /* synthetic */ void m92336g(ExecutorC30980a executorC30980a, Runnable runnable, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        executorC30980a.m92349f(runnable, z14, z15);
    }

    /* renamed from: h */
    public static final /* synthetic */ AtomicLongFieldUpdater m92337h() {
        return f115907m;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m92340A(long r8) throws java.lang.InterruptedException {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = m92339m()
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Ld
            return
        Ld:
            gw3.a$c r0 = r7.m92348e()
            cw3.x<gw3.a$c> r1 = r7.workers
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = m92334a()     // Catch: java.lang.Throwable -> L8f
            long r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L8f
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r3 = (int) r3
            monitor-exit(r1)
            if (r2 > r3) goto L4d
            r1 = r2
        L25:
            cw3.x<gw3.a$c> r4 = r7.workers
            java.lang.Object r4 = r4.m61172b(r1)
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            gw3.a$c r4 = (gw3.ExecutorC30980a.c) r4
            if (r4 == r0) goto L48
        L32:
            java.lang.Thread$State r5 = r4.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L41
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r8)
            goto L32
        L41:
            gw3.l r4 = r4.localQueue
            gw3.d r5 = r7.globalBlockingQueue
            r4.m92392j(r5)
        L48:
            if (r1 == r3) goto L4d
            int r1 = r1 + 1
            goto L25
        L4d:
            gw3.d r8 = r7.globalBlockingQueue
            r8.m61140b()
            gw3.d r8 = r7.globalCpuQueue
            r8.m61140b()
        L57:
            if (r0 == 0) goto L5f
            gw3.h r8 = r0.m92361e(r2)
            if (r8 != 0) goto L8b
        L5f:
            gw3.d r8 = r7.globalCpuQueue
            java.lang.Object r8 = r8.m61142e()
            gw3.h r8 = (gw3.AbstractRunnableC30987h) r8
            if (r8 != 0) goto L8b
            gw3.d r8 = r7.globalBlockingQueue
            java.lang.Object r8 = r8.m61142e()
            gw3.h r8 = (gw3.AbstractRunnableC30987h) r8
            if (r8 != 0) goto L8b
            if (r0 == 0) goto L7a
            gw3.a$d r8 = gw3.ExecutorC30980a.d.f115931h
            r0.m92373r(r8)
        L7a:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = m92338l()
            r0 = 0
            r8.set(r7, r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = m92337h()
            r8.set(r7, r0)
            return
        L8b:
            r7.m92355z(r8)
            goto L57
        L8f:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gw3.ExecutorC30980a.m92340A(long):void");
    }

    /* renamed from: I */
    public final void m92341I(long stateSnapshot, boolean skipUnpark) {
        if (skipUnpark || m92350i0() || m92344Z(stateSnapshot)) {
            return;
        }
        m92350i0();
    }

    /* renamed from: Q */
    public final void m92342Q() {
        if (m92350i0() || m92335c0(this, 0L, 1, null)) {
            return;
        }
        m92350i0();
    }

    /* renamed from: Y */
    public final AbstractRunnableC30987h m92343Y(c cVar, AbstractRunnableC30987h abstractRunnableC30987h, boolean z14) {
        d dVar;
        if (cVar == null || (dVar = cVar.state) == d.f115931h) {
            return abstractRunnableC30987h;
        }
        if (!abstractRunnableC30987h.taskContext && dVar == d.f115928e) {
            return abstractRunnableC30987h;
        }
        cVar.mayHaveLocalTasks = true;
        return cVar.localQueue.m92387a(abstractRunnableC30987h, z14);
    }

    /* renamed from: Z */
    public final boolean m92344Z(long state) {
        if (C41123b.m123969g(((int) (2097151 & state)) - ((int) ((state & 4398044413952L) >> 21)), 0) < this.corePoolSize) {
            int iM92346c = m92346c();
            if (iM92346c == 1 && this.corePoolSize > 1) {
                m92346c();
            }
            if (iM92346c > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m92345b(AbstractRunnableC30987h task) {
        return task.taskContext ? this.globalBlockingQueue.m61139a(task) : this.globalCpuQueue.m61139a(task);
    }

    /* renamed from: c */
    public final int m92346c() {
        synchronized (this.workers) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j14 = f115907m.get(this);
                int i14 = (int) (j14 & 2097151);
                int iM123969g = C41123b.m123969g(i14 - ((int) ((j14 & 4398044413952L) >> 21)), 0);
                if (iM123969g >= this.corePoolSize) {
                    return 0;
                }
                if (i14 >= this.maxPoolSize) {
                    return 0;
                }
                int i15 = ((int) (m92337h().get(this) & 2097151)) + 1;
                if (i15 <= 0 || this.workers.m61172b(i15) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i15);
                this.workers.m61173c(i15, cVar);
                if (i15 != ((int) (2097151 & f115907m.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i16 = iM123969g + 1;
                cVar.start();
                return i16;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m92340A(ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY);
    }

    @NotNull
    /* renamed from: d */
    public final AbstractRunnableC30987h m92347d(@NotNull Runnable block, boolean taskContext) {
        long jMo92377a = C30989j.f115951f.mo92377a();
        if (!(block instanceof AbstractRunnableC30987h)) {
            return C30989j.m92381b(block, jMo92377a, taskContext);
        }
        AbstractRunnableC30987h abstractRunnableC30987h = (AbstractRunnableC30987h) block;
        abstractRunnableC30987h.submissionTime = jMo92377a;
        abstractRunnableC30987h.taskContext = taskContext;
        return abstractRunnableC30987h;
    }

    /* renamed from: e */
    public final c m92348e() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics.m123810e(ExecutorC30980a.this, this)) {
            return null;
        }
        return cVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable command) {
        m92336g(this, command, false, false, 6, null);
    }

    /* renamed from: f */
    public final void m92349f(@NotNull Runnable block, boolean taskContext, boolean tailDispatch) {
        C84048c.m264449a();
        AbstractRunnableC30987h abstractRunnableC30987hM92347d = m92347d(block, taskContext);
        boolean z14 = abstractRunnableC30987hM92347d.taskContext;
        long jAddAndGet = z14 ? f115907m.addAndGet(this, 2097152L) : 0L;
        c cVarM92348e = m92348e();
        AbstractRunnableC30987h abstractRunnableC30987hM92343Y = m92343Y(cVarM92348e, abstractRunnableC30987hM92347d, tailDispatch);
        if (abstractRunnableC30987hM92343Y != null && !m92345b(abstractRunnableC30987hM92343Y)) {
            throw new RejectedExecutionException(this.schedulerName + " was terminated");
        }
        boolean z15 = tailDispatch && cVarM92348e != null;
        if (z14) {
            m92341I(jAddAndGet, z15);
        } else {
            if (z15) {
                return;
            }
            m92342Q();
        }
    }

    /* renamed from: i0 */
    public final boolean m92350i0() {
        c cVarM92352v;
        do {
            cVarM92352v = m92352v();
            if (cVarM92352v == null) {
                return false;
            }
        } while (!c.f115918l.compareAndSet(cVarM92352v, -1, 0));
        LockSupport.unpark(cVarM92352v);
        return true;
    }

    public final boolean isTerminated() {
        return f115908n.get(this) != 0;
    }

    /* renamed from: r */
    public final int m92351r(c worker) {
        Object nextParkedWorker = worker.getNextParkedWorker();
        while (nextParkedWorker != f115909o) {
            if (nextParkedWorker == null) {
                return 0;
            }
            c cVar = (c) nextParkedWorker;
            int indexInArray = cVar.getIndexInArray();
            if (indexInArray != 0) {
                return indexInArray;
            }
            nextParkedWorker = cVar.getNextParkedWorker();
        }
        return -1;
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM61171a = this.workers.m61171a();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 1; i19 < iM61171a; i19++) {
            c cVarM61172b = this.workers.m61172b(i19);
            if (cVarM61172b != null) {
                int iM92391i = cVarM61172b.localQueue.m92391i();
                int i24 = b.f115917a[cVarM61172b.state.ordinal()];
                if (i24 == 1) {
                    i16++;
                } else if (i24 == 2) {
                    i15++;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(iM92391i);
                    sb4.append('b');
                    arrayList.add(sb4.toString());
                } else if (i24 == 3) {
                    i14++;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(iM92391i);
                    sb5.append('c');
                    arrayList.add(sb5.toString());
                } else if (i24 == 4) {
                    i17++;
                    if (iM92391i > 0) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(iM92391i);
                        sb6.append('d');
                        arrayList.add(sb6.toString());
                    }
                } else {
                    if (i24 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i18++;
                }
            }
        }
        long j14 = f115907m.get(this);
        return this.schedulerName + '@' + C84119s0.m264734b(this) + "[Pool Size {core = " + this.corePoolSize + ", max = " + this.maxPoolSize + "}, Worker States {CPU = " + i14 + ", blocking = " + i15 + ", parked = " + i16 + ", dormant = " + i17 + ", terminated = " + i18 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.globalCpuQueue.m61141c() + ", global blocking queue size = " + this.globalBlockingQueue.m61141c() + ", Control State {created workers= " + ((int) (2097151 & j14)) + ", blocking tasks = " + ((int) ((4398044413952L & j14) >> 21)) + ", CPUs acquired = " + (this.corePoolSize - ((int) ((9223367638808264704L & j14) >> 42))) + "}]";
    }

    /* renamed from: v */
    public final c m92352v() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f115906l;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            c cVarM61172b = this.workers.m61172b((int) (2097151 & j14));
            if (cVarM61172b == null) {
                return null;
            }
            long j15 = (2097152 + j14) & (-2097152);
            int iM92351r = this.m92351r(cVarM61172b);
            if (iM92351r >= 0) {
                ExecutorC30980a executorC30980a = this;
                if (f115906l.compareAndSet(executorC30980a, j14, iM92351r | j15)) {
                    cVarM61172b.m92370o(f115909o);
                    return cVarM61172b;
                }
                this = executorC30980a;
            }
        }
    }

    /* renamed from: x */
    public final boolean m92353x(@NotNull c worker) {
        if (worker.getNextParkedWorker() != f115909o) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f115906l;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            int indexInArray = worker.getIndexInArray();
            worker.m92370o(this.workers.m61172b((int) (2097151 & j14)));
            long j15 = ((2097152 + j14) & (-2097152)) | indexInArray;
            ExecutorC30980a executorC30980a = this;
            if (f115906l.compareAndSet(executorC30980a, j14, j15)) {
                return true;
            }
            this = executorC30980a;
        }
    }

    /* renamed from: y */
    public final void m92354y(@NotNull c worker, int oldIndex, int newIndex) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f115906l;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            int iM92351r = (int) (2097151 & j14);
            long j15 = (2097152 + j14) & (-2097152);
            if (iM92351r == oldIndex) {
                iM92351r = newIndex == 0 ? this.m92351r(worker) : newIndex;
            }
            if (iM92351r >= 0) {
                ExecutorC30980a executorC30980a = this;
                if (f115906l.compareAndSet(executorC30980a, j14, j15 | iM92351r)) {
                    return;
                } else {
                    this = executorC30980a;
                }
            }
        }
    }

    /* renamed from: z */
    public final void m92355z(@NotNull AbstractRunnableC30987h task) {
        try {
            task.run();
        } catch (Throwable th4) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th4);
            } finally {
                C84048c.m264449a();
            }
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    @Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u0015J\u0011\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b$\u0010!J\u001d\u0010'\u001a\u0004\u0018\u00010\u00132\n\u0010&\u001a\u00060\u0004j\u0002`%H\u0002¢\u0006\u0004\b'\u0010(R*\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u00101\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u00100R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00103R\u0016\u00106\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R$\u0010<\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b8\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00109R\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0016\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010DR\b\u0010E\u001a\u00020;8\u0006¨\u0006F"}, m122960d2 = {"Lgw3/a$c;", "Ljava/lang/Thread;", "<init>", "(Lgw3/a;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "(Lgw3/a;I)V", "Lgw3/a$d;", "newState", "", "r", "(Lgw3/a$d;)Z", "", "run", "()V", "upperBound", "j", "(I)I", "mayHaveLocalTasks", "Lgw3/h;", "e", "(Z)Lgw3/h;", "p", "()Z", "m", "q", "i", "task", "b", "(Lgw3/h;)V", "k", "t", "d", "()Lgw3/h;", "scanLocalQueue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "s", "(I)Lgw3/h;", "indexInArray", "I", PhoneLaunchActivity.TAG, "()I", "n", "(I)V", "Lgw3/l;", "Lgw3/l;", "localQueue", "Lkotlin/jvm/internal/Ref$ObjectRef;", "Lkotlin/jvm/internal/Ref$ObjectRef;", "stolenTask", "Lgw3/a$d;", "state", "", "g", "J", "terminationDeadline", "", "nextParkedWorker", "Ljava/lang/Object;", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "h", "minDelayUntilStealableTaskNs", "rngState", "Z", "workerCtl", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gw3.a$c */
    public final class c extends Thread {

        /* renamed from: l */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f115918l = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* renamed from: d, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final C30991l localQueue;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Ref.ObjectRef<AbstractRunnableC30987h> stolenTask;

        /* renamed from: f, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public d state;

        /* renamed from: g, reason: from kotlin metadata */
        public long terminationDeadline;

        /* renamed from: h, reason: from kotlin metadata */
        public long minDelayUntilStealableTaskNs;

        /* renamed from: i, reason: from kotlin metadata */
        public int rngState;
        private volatile int indexInArray;

        /* renamed from: j, reason: from kotlin metadata */
        @JvmField
        public boolean mayHaveLocalTasks;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public c() {
            setDaemon(true);
            setContextClassLoader(ExecutorC30980a.this.getClass().getClassLoader());
            this.localQueue = new C30991l();
            this.stolenTask = new Ref.ObjectRef<>();
            this.state = d.f115930g;
            this.nextParkedWorker = ExecutorC30980a.f115909o;
            int iNanoTime = (int) System.nanoTime();
            this.rngState = iNanoTime == 0 ? 42 : iNanoTime;
        }

        /* renamed from: b */
        public final void m92358b(AbstractRunnableC30987h task) {
            this.terminationDeadline = 0L;
            if (this.state == d.f115929f) {
                this.state = d.f115928e;
            }
            if (!task.taskContext) {
                ExecutorC30980a.this.m92355z(task);
                return;
            }
            if (m92373r(d.f115928e)) {
                ExecutorC30980a.this.m92342Q();
            }
            ExecutorC30980a.this.m92355z(task);
            ExecutorC30980a.m92337h().addAndGet(ExecutorC30980a.this, -2097152L);
            if (this.state != d.f115931h) {
                this.state = d.f115930g;
            }
        }

        /* renamed from: c */
        public final AbstractRunnableC30987h m92359c(boolean scanLocalQueue) {
            AbstractRunnableC30987h abstractRunnableC30987hM92367l;
            AbstractRunnableC30987h abstractRunnableC30987hM92367l2;
            if (scanLocalQueue) {
                boolean z14 = m92365j(ExecutorC30980a.this.corePoolSize * 2) == 0;
                if (z14 && (abstractRunnableC30987hM92367l2 = m92367l()) != null) {
                    return abstractRunnableC30987hM92367l2;
                }
                AbstractRunnableC30987h abstractRunnableC30987hM92393k = this.localQueue.m92393k();
                if (abstractRunnableC30987hM92393k != null) {
                    return abstractRunnableC30987hM92393k;
                }
                if (!z14 && (abstractRunnableC30987hM92367l = m92367l()) != null) {
                    return abstractRunnableC30987hM92367l;
                }
            } else {
                AbstractRunnableC30987h abstractRunnableC30987hM92367l3 = m92367l();
                if (abstractRunnableC30987hM92367l3 != null) {
                    return abstractRunnableC30987hM92367l3;
                }
            }
            return m92374s(3);
        }

        /* renamed from: d */
        public final AbstractRunnableC30987h m92360d() {
            AbstractRunnableC30987h abstractRunnableC30987hM92394l = this.localQueue.m92394l();
            return (abstractRunnableC30987hM92394l == null && (abstractRunnableC30987hM92394l = ExecutorC30980a.this.globalBlockingQueue.m61142e()) == null) ? m92374s(1) : abstractRunnableC30987hM92394l;
        }

        /* renamed from: e */
        public final AbstractRunnableC30987h m92361e(boolean mayHaveLocalTasks) {
            return m92371p() ? m92359c(mayHaveLocalTasks) : m92360d();
        }

        /* renamed from: f, reason: from getter */
        public final int getIndexInArray() {
            return this.indexInArray;
        }

        /* renamed from: g, reason: from getter */
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        /* renamed from: i */
        public final boolean m92364i() {
            return this.nextParkedWorker != ExecutorC30980a.f115909o;
        }

        /* renamed from: j */
        public final int m92365j(int upperBound) {
            int i14 = this.rngState;
            int i15 = i14 ^ (i14 << 13);
            int i16 = i15 ^ (i15 >> 17);
            int i17 = i16 ^ (i16 << 5);
            this.rngState = i17;
            int i18 = upperBound - 1;
            return (i18 & upperBound) == 0 ? i18 & i17 : (Integer.MAX_VALUE & i17) % upperBound;
        }

        /* renamed from: k */
        public final void m92366k() {
            if (this.terminationDeadline == 0) {
                this.terminationDeadline = System.nanoTime() + ExecutorC30980a.this.idleWorkerKeepAliveNs;
            }
            LockSupport.parkNanos(ExecutorC30980a.this.idleWorkerKeepAliveNs);
            if (System.nanoTime() - this.terminationDeadline >= 0) {
                this.terminationDeadline = 0L;
                m92375t();
            }
        }

        /* renamed from: l */
        public final AbstractRunnableC30987h m92367l() {
            if (m92365j(2) == 0) {
                AbstractRunnableC30987h abstractRunnableC30987hM61142e = ExecutorC30980a.this.globalCpuQueue.m61142e();
                return abstractRunnableC30987hM61142e != null ? abstractRunnableC30987hM61142e : ExecutorC30980a.this.globalBlockingQueue.m61142e();
            }
            AbstractRunnableC30987h abstractRunnableC30987hM61142e2 = ExecutorC30980a.this.globalBlockingQueue.m61142e();
            return abstractRunnableC30987hM61142e2 != null ? abstractRunnableC30987hM61142e2 : ExecutorC30980a.this.globalCpuQueue.m61142e();
        }

        /* renamed from: m */
        public final void m92368m() {
            loop0: while (true) {
                boolean z14 = false;
                while (!ExecutorC30980a.this.isTerminated() && this.state != d.f115931h) {
                    AbstractRunnableC30987h abstractRunnableC30987hM92361e = m92361e(this.mayHaveLocalTasks);
                    if (abstractRunnableC30987hM92361e != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        m92358b(abstractRunnableC30987hM92361e);
                    } else {
                        this.mayHaveLocalTasks = false;
                        if (this.minDelayUntilStealableTaskNs == 0) {
                            m92372q();
                        } else if (z14) {
                            m92373r(d.f115929f);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                        } else {
                            z14 = true;
                        }
                    }
                }
                break loop0;
            }
            m92373r(d.f115931h);
        }

        /* renamed from: n */
        public final void m92369n(int i14) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(ExecutorC30980a.this.schedulerName);
            sb4.append("-worker-");
            sb4.append(i14 == 0 ? "TERMINATED" : String.valueOf(i14));
            setName(sb4.toString());
            this.indexInArray = i14;
        }

        /* renamed from: o */
        public final void m92370o(Object obj) {
            this.nextParkedWorker = obj;
        }

        /* renamed from: p */
        public final boolean m92371p() {
            long j14;
            if (this.state == d.f115927d) {
                return true;
            }
            ExecutorC30980a executorC30980a = ExecutorC30980a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM92337h = ExecutorC30980a.m92337h();
            do {
                j14 = atomicLongFieldUpdaterM92337h.get(executorC30980a);
                if (((int) ((9223367638808264704L & j14) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC30980a.m92337h().compareAndSet(executorC30980a, j14, j14 - 4398046511104L));
            this.state = d.f115927d;
            return true;
        }

        /* renamed from: q */
        public final void m92372q() {
            if (!m92364i()) {
                ExecutorC30980a.this.m92353x(this);
                return;
            }
            f115918l.set(this, -1);
            while (m92364i() && f115918l.get(this) == -1 && !ExecutorC30980a.this.isTerminated() && this.state != d.f115931h) {
                m92373r(d.f115929f);
                Thread.interrupted();
                m92366k();
            }
        }

        /* renamed from: r */
        public final boolean m92373r(@NotNull d newState) {
            d dVar = this.state;
            boolean z14 = dVar == d.f115927d;
            if (z14) {
                ExecutorC30980a.m92337h().addAndGet(ExecutorC30980a.this, 4398046511104L);
            }
            if (dVar != newState) {
                this.state = newState;
            }
            return z14;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m92368m();
        }

        /* renamed from: s */
        public final AbstractRunnableC30987h m92374s(int stealingMode) {
            int i14 = (int) (ExecutorC30980a.m92337h().get(ExecutorC30980a.this) & 2097151);
            if (i14 < 2) {
                return null;
            }
            int iM92365j = m92365j(i14);
            ExecutorC30980a executorC30980a = ExecutorC30980a.this;
            long jMin = Long.MAX_VALUE;
            for (int i15 = 0; i15 < i14; i15++) {
                iM92365j++;
                if (iM92365j > i14) {
                    iM92365j = 1;
                }
                c cVarM61172b = executorC30980a.workers.m61172b(iM92365j);
                if (cVarM61172b != null && cVarM61172b != this) {
                    long jM92400r = cVarM61172b.localQueue.m92400r(stealingMode, this.stolenTask);
                    if (jM92400r == -1) {
                        Ref.ObjectRef<AbstractRunnableC30987h> objectRef = this.stolenTask;
                        AbstractRunnableC30987h abstractRunnableC30987h = objectRef.f160328d;
                        objectRef.f160328d = null;
                        return abstractRunnableC30987h;
                    }
                    if (jM92400r > 0) {
                        jMin = Math.min(jMin, jM92400r);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.minDelayUntilStealableTaskNs = jMin;
            return null;
        }

        /* renamed from: t */
        public final void m92375t() {
            ExecutorC30980a executorC30980a = ExecutorC30980a.this;
            synchronized (executorC30980a.workers) {
                try {
                    if (executorC30980a.isTerminated()) {
                        return;
                    }
                    if (((int) (ExecutorC30980a.m92337h().get(executorC30980a) & 2097151)) <= executorC30980a.corePoolSize) {
                        return;
                    }
                    if (f115918l.compareAndSet(this, -1, 1)) {
                        int i14 = this.indexInArray;
                        m92369n(0);
                        executorC30980a.m92354y(this, i14, 0);
                        int andDecrement = (int) (ExecutorC30980a.m92337h().getAndDecrement(executorC30980a) & 2097151);
                        if (andDecrement != i14) {
                            c cVarM61172b = executorC30980a.workers.m61172b(andDecrement);
                            Intrinsics.m123812g(cVarM61172b);
                            c cVar = cVarM61172b;
                            executorC30980a.workers.m61173c(i14, cVar);
                            cVar.m92369n(i14);
                            executorC30980a.m92354y(cVar, andDecrement, i14);
                        }
                        executorC30980a.workers.m61173c(andDecrement, null);
                        Unit unit = Unit.f159932a;
                        this.state = d.f115931h;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        public c(ExecutorC30980a executorC30980a, int i14) {
            this();
            m92369n(i14);
        }
    }
}
