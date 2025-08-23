package cw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84095m0;
import xv3.C84127u0;
import xv3.InterfaceC84070g1;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84139x0;

/* compiled from: LimitedDispatcher.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00018B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0017¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0002¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\nH\u0097A¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00101\u001a\f\u0012\b\u0012\u00060\u0011j\u0002`\u00120.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00106\u001a\u000602j\u0002`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u000b\u00107\u001a\u0002028\u0002X\u0082\u0004¨\u00069"}, m122960d2 = {"Lcw3/j;", "Lxv3/k0;", "Lxv3/x0;", "dispatcher", "", "parallelism", "", "name", "<init>", "(Lxv3/k0;ILjava/lang/String;)V", "", "timeMillis", "Lxv3/n;", "", "continuation", "e", "(JLxv3/n;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lxv3/g1;", "i0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lxv3/g1;", "z0", "(ILjava/lang/String;)Lxv3/k0;", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "t0", "toString", "()Ljava/lang/String;", "", "N0", "()Z", "L0", "()Ljava/lang/Runnable;", "time", "delay", "(J)V", PhoneLaunchActivity.TAG, "Lxv3/k0;", "g", "I", "h", "Ljava/lang/String;", "Lcw3/o;", "i", "Lcw3/o;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "j", "Ljava/lang/Object;", "workerAllocationLock", "runningWorkers", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.j */
/* loaded from: classes11.dex */
public final class C20888j extends AbstractC84087k0 implements InterfaceC84139x0 {

    /* renamed from: k */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f71955k = AtomicIntegerFieldUpdater.newUpdater(C20888j.class, "runningWorkers$volatile");

    /* renamed from: e */
    public final /* synthetic */ InterfaceC84139x0 f71956e;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    public final int parallelism;

    /* renamed from: h, reason: from kotlin metadata */
    public final String name;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C20898o<Runnable> queue;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* compiled from: LimitedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcw3/j$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lcw3/j;Ljava/lang/Runnable;)V", "", "run", "()V", "d", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw3.j$a */
    public final class a implements Runnable {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public Runnable currentTask;

        public a(@NotNull Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i14 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th4) {
                    C84095m0.m264670a(EmptyCoroutineContext.f160155d, th4);
                }
                Runnable runnableM61085L0 = C20888j.this.m61085L0();
                if (runnableM61085L0 == null) {
                    return;
                }
                this.currentTask = runnableM61085L0;
                i14++;
                if (i14 >= 16 && C20888j.this.dispatcher.mo61167w0(C20888j.this)) {
                    C20888j.this.dispatcher.mo15152q0(C20888j.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20888j(@NotNull AbstractC84087k0 abstractC84087k0, int i14, String str) {
        InterfaceC84139x0 interfaceC84139x0 = abstractC84087k0 instanceof InterfaceC84139x0 ? (InterfaceC84139x0) abstractC84087k0 : null;
        this.f71956e = interfaceC84139x0 == null ? C84127u0.m264746a() : interfaceC84139x0;
        this.dispatcher = abstractC84087k0;
        this.parallelism = i14;
        this.name = str;
        this.queue = new C20898o<>(false);
        this.workerAllocationLock = new Object();
    }

    /* renamed from: L0 */
    public final Runnable m61085L0() {
        while (true) {
            Runnable runnableM61142e = this.queue.m61142e();
            if (runnableM61142e != null) {
                return runnableM61142e;
            }
            synchronized (this.workerAllocationLock) {
                f71955k.decrementAndGet(this);
                if (this.queue.m61141c() == 0) {
                    return null;
                }
                f71955k.incrementAndGet(this);
            }
        }
    }

    /* renamed from: N0 */
    public final boolean m61086N0() {
        synchronized (this.workerAllocationLock) {
            if (f71955k.get(this) >= this.parallelism) {
                return false;
            }
            f71955k.incrementAndGet(this);
            return true;
        }
    }

    @Override // xv3.InterfaceC84139x0
    /* renamed from: e */
    public void mo61087e(long timeMillis, @NotNull InterfaceC84098n<? super Unit> continuation) {
        this.f71956e.mo61087e(timeMillis, continuation);
    }

    @Override // xv3.InterfaceC84139x0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC84070g1 mo61088i0(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        return this.f71956e.mo61088i0(timeMillis, block, context);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Runnable runnableM61085L0;
        this.queue.m61139a(block);
        if (f71955k.get(this) >= this.parallelism || !m61086N0() || (runnableM61085L0 = m61085L0()) == null) {
            return;
        }
        this.dispatcher.mo15152q0(this, new a(runnableM61085L0));
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: t0 */
    public void mo61089t0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Runnable runnableM61085L0;
        this.queue.m61139a(block);
        if (f71955k.get(this) >= this.parallelism || !m61086N0() || (runnableM61085L0 = m61085L0()) == null) {
            return;
        }
        this.dispatcher.mo61089t0(this, new a(runnableM61085L0));
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: z0 */
    public AbstractC84087k0 mo61090z0(int parallelism, String name) {
        C20890k.m61100a(parallelism);
        return parallelism >= this.parallelism ? C20890k.m61101b(this, name) : super.mo61090z0(parallelism, name);
    }
}
