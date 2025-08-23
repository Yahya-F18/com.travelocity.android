package gw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import zv3.C88753l;

/* compiled from: WorkQueue.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\u001eJ!\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\u001eJ\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010,R\u0014\u00100\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0013\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00018\u0002X\u0082\u0004R\u000b\u00104\u001a\u00020\u00018\u0002X\u0082\u0004R\u000b\u00105\u001a\u00020\u00018\u0002X\u0082\u0004R\u000b\u00106\u001a\u00020\u00018\u0002X\u0082\u0004¨\u00067"}, m122960d2 = {"Lgw3/l;", "", "<init>", "()V", "Lgw3/h;", "task", "b", "(Lgw3/h;)Lgw3/h;", "", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "p", "(I)Lgw3/h;", "", "onlyBlocking", "o", "(Z)Lgw3/h;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "q", "(IZ)Lgw3/h;", "Lkotlin/jvm/internal/Ref$ObjectRef;", "stolenTaskRef", "", "s", "(ILkotlin/jvm/internal/Ref$ObjectRef;)J", "Lgw3/d;", "queue", "n", "(Lgw3/d;)Z", "m", "()Lgw3/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lgw3/h;)V", "k", "fair", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgw3/h;Z)Lgw3/h;", "r", "l", "globalQueue", "j", "(Lgw3/d;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "e", "()I", "bufferSize", "i", "size", "lastScheduledTask", "producerIndex", "consumerIndex", "blockingTasksInBuffer", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw3.l */
/* loaded from: classes11.dex */
public final class C30991l {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f115953b = AtomicReferenceFieldUpdater.newUpdater(C30991l.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f115954c = AtomicIntegerFieldUpdater.newUpdater(C30991l.class, "producerIndex$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f115955d = AtomicIntegerFieldUpdater.newUpdater(C30991l.class, "consumerIndex$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f115956e = AtomicIntegerFieldUpdater.newUpdater(C30991l.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReferenceArray<AbstractRunnableC30987h> buffer = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* renamed from: a */
    public final AbstractRunnableC30987h m92387a(@NotNull AbstractRunnableC30987h task, boolean fair) {
        if (fair) {
            return m92388b(task);
        }
        AbstractRunnableC30987h abstractRunnableC30987h = (AbstractRunnableC30987h) f115953b.getAndSet(this, task);
        if (abstractRunnableC30987h == null) {
            return null;
        }
        return m92388b(abstractRunnableC30987h);
    }

    /* renamed from: b */
    public final AbstractRunnableC30987h m92388b(AbstractRunnableC30987h task) {
        if (m92390e() == 127) {
            return task;
        }
        if (task.taskContext) {
            f115956e.incrementAndGet(this);
        }
        int i14 = f115954c.get(this) & 127;
        while (this.buffer.get(i14) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(i14, task);
        f115954c.incrementAndGet(this);
        return null;
    }

    /* renamed from: c */
    public final void m92389c(AbstractRunnableC30987h abstractRunnableC30987h) {
        if (abstractRunnableC30987h == null || !abstractRunnableC30987h.taskContext) {
            return;
        }
        f115956e.decrementAndGet(this);
    }

    /* renamed from: e */
    public final int m92390e() {
        return f115954c.get(this) - f115955d.get(this);
    }

    /* renamed from: i */
    public final int m92391i() {
        Object obj = f115953b.get(this);
        int iM92390e = m92390e();
        return obj != null ? iM92390e + 1 : iM92390e;
    }

    /* renamed from: j */
    public final void m92392j(@NotNull C30983d globalQueue) {
        AbstractRunnableC30987h abstractRunnableC30987h = (AbstractRunnableC30987h) f115953b.getAndSet(this, null);
        if (abstractRunnableC30987h != null) {
            globalQueue.m61139a(abstractRunnableC30987h);
        }
        while (m92396n(globalQueue)) {
        }
    }

    /* renamed from: k */
    public final AbstractRunnableC30987h m92393k() {
        AbstractRunnableC30987h abstractRunnableC30987h = (AbstractRunnableC30987h) f115953b.getAndSet(this, null);
        return abstractRunnableC30987h == null ? m92395m() : abstractRunnableC30987h;
    }

    /* renamed from: l */
    public final AbstractRunnableC30987h m92394l() {
        return m92397o(true);
    }

    /* renamed from: m */
    public final AbstractRunnableC30987h m92395m() {
        AbstractRunnableC30987h andSet;
        while (true) {
            int i14 = f115955d.get(this);
            if (i14 - f115954c.get(this) == 0) {
                return null;
            }
            int i15 = i14 & 127;
            if (f115955d.compareAndSet(this, i14, i14 + 1) && (andSet = this.buffer.getAndSet(i15, null)) != null) {
                m92389c(andSet);
                return andSet;
            }
        }
    }

    /* renamed from: n */
    public final boolean m92396n(C30983d queue) {
        AbstractRunnableC30987h abstractRunnableC30987hM92395m = m92395m();
        if (abstractRunnableC30987hM92395m == null) {
            return false;
        }
        queue.m61139a(abstractRunnableC30987hM92395m);
        return true;
    }

    /* renamed from: o */
    public final AbstractRunnableC30987h m92397o(boolean onlyBlocking) {
        AbstractRunnableC30987h abstractRunnableC30987h;
        do {
            abstractRunnableC30987h = (AbstractRunnableC30987h) f115953b.get(this);
            if (abstractRunnableC30987h == null || abstractRunnableC30987h.taskContext != onlyBlocking) {
                int i14 = f115955d.get(this);
                int i15 = f115954c.get(this);
                while (i14 != i15) {
                    if (onlyBlocking && f115956e.get(this) == 0) {
                        return null;
                    }
                    i15--;
                    AbstractRunnableC30987h abstractRunnableC30987hM92399q = m92399q(i15, onlyBlocking);
                    if (abstractRunnableC30987hM92399q != null) {
                        return abstractRunnableC30987hM92399q;
                    }
                }
                return null;
            }
        } while (!C56828b.m177246a(f115953b, this, abstractRunnableC30987h, null));
        return abstractRunnableC30987h;
    }

    /* renamed from: p */
    public final AbstractRunnableC30987h m92398p(int stealingMode) {
        int i14 = f115955d.get(this);
        int i15 = f115954c.get(this);
        boolean z14 = stealingMode == 1;
        while (i14 != i15) {
            if (z14 && f115956e.get(this) == 0) {
                return null;
            }
            int i16 = i14 + 1;
            AbstractRunnableC30987h abstractRunnableC30987hM92399q = m92399q(i14, z14);
            if (abstractRunnableC30987hM92399q != null) {
                return abstractRunnableC30987hM92399q;
            }
            i14 = i16;
        }
        return null;
    }

    /* renamed from: q */
    public final AbstractRunnableC30987h m92399q(int index, boolean onlyBlocking) {
        int i14 = index & 127;
        AbstractRunnableC30987h abstractRunnableC30987h = this.buffer.get(i14);
        if (abstractRunnableC30987h == null || abstractRunnableC30987h.taskContext != onlyBlocking || !C88753l.m278941a(this.buffer, i14, abstractRunnableC30987h, null)) {
            return null;
        }
        if (onlyBlocking) {
            f115956e.decrementAndGet(this);
        }
        return abstractRunnableC30987h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final long m92400r(int stealingMode, @NotNull Ref.ObjectRef<AbstractRunnableC30987h> stolenTaskRef) {
        T tM92395m = stealingMode == 3 ? m92395m() : m92398p(stealingMode);
        if (tM92395m == 0) {
            return m92401s(stealingMode, stolenTaskRef);
        }
        stolenTaskRef.f160328d = tM92395m;
        return -1L;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, gw3.h, java.lang.Object] */
    /* renamed from: s */
    public final long m92401s(int stealingMode, Ref.ObjectRef<AbstractRunnableC30987h> stolenTaskRef) {
        ?? r04;
        do {
            r04 = (AbstractRunnableC30987h) f115953b.get(this);
            if (r04 == 0) {
                return -2L;
            }
            if (((r04.taskContext ? 1 : 2) & stealingMode) == 0) {
                return -2L;
            }
            long jMo92377a = C30989j.f115951f.mo92377a() - r04.submissionTime;
            long j14 = C30989j.f115947b;
            if (jMo92377a < j14) {
                return j14 - jMo92377a;
            }
        } while (!C56828b.m177246a(f115953b, this, r04, null));
        stolenTaskRef.f160328d = r04;
        return -1L;
    }
}
