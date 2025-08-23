package xv3;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lxv3/g;", "T", "Lxv3/a;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "Lxv3/k1;", "eventLoop", "<init>", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lxv3/k1;)V", "", "state", "", "C", "(Ljava/lang/Object;)V", "b1", "()Ljava/lang/Object;", "g", "Ljava/lang/Thread;", "h", "Lxv3/k1;", "", "w0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.g */
/* loaded from: classes11.dex */
public final class C84068g<T> extends AbstractC84038a<T> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Thread blockedThread;

    /* renamed from: h, reason: from kotlin metadata */
    public final AbstractC84088k1 eventLoop;

    public C84068g(@NotNull CoroutineContext coroutineContext, @NotNull Thread thread, AbstractC84088k1 abstractC84088k1) {
        super(coroutineContext, true, true);
        this.blockedThread = thread;
        this.eventLoop = abstractC84088k1;
    }

    @Override // xv3.C84071g2
    /* renamed from: C */
    public void mo61174C(Object state) {
        if (Intrinsics.m123810e(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        C84048c.m264449a();
        LockSupport.unpark(thread);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b1 */
    public final T m264521b1() throws Throwable {
        C84048c.m264449a();
        try {
            AbstractC84088k1 abstractC84088k1 = this.eventLoop;
            if (abstractC84088k1 != null) {
                AbstractC84088k1.m264632W0(abstractC84088k1, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC84088k1 abstractC84088k12 = this.eventLoop;
                    long jMo264640c1 = abstractC84088k12 != null ? abstractC84088k12.mo264640c1() : Long.MAX_VALUE;
                    if (mo264437r()) {
                        AbstractC84088k1 abstractC84088k13 = this.eventLoop;
                        if (abstractC84088k13 != null) {
                            AbstractC84088k1.m264631J0(abstractC84088k13, false, 1, null);
                        }
                        C84048c.m264449a();
                        T t14 = (T) C84076h2.m264598h(m264567p0());
                        C84049c0 c84049c0 = t14 instanceof C84049c0 ? (C84049c0) t14 : null;
                        if (c84049c0 == null) {
                            return t14;
                        }
                        throw c84049c0.cause;
                    }
                    C84048c.m264449a();
                    LockSupport.parkNanos(this, jMo264640c1);
                } catch (Throwable th4) {
                    AbstractC84088k1 abstractC84088k14 = this.eventLoop;
                    if (abstractC84088k14 != null) {
                        AbstractC84088k1.m264631J0(abstractC84088k14, false, 1, null);
                    }
                    throw th4;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            m264534F(interruptedException);
            throw interruptedException;
        } catch (Throwable th5) {
            C84048c.m264449a();
            throw th5;
        }
    }

    @Override // xv3.C84071g2
    /* renamed from: w0 */
    public boolean mo61176w0() {
        return true;
    }
}
