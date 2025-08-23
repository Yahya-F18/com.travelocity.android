package xv3;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84092l1;

/* compiled from: EventLoop.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lxv3/m1;", "Lxv3/k1;", "<init>", "()V", "", "h1", "", "now", "Lxv3/l1$c;", "delayedTask", "g1", "(JLxv3/l1$c;)V", "Ljava/lang/Thread;", "f1", "()Ljava/lang/Thread;", "thread", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.m1 */
/* loaded from: classes11.dex */
public abstract class AbstractC84096m1 extends AbstractC84088k1 {
    @NotNull
    /* renamed from: f1 */
    public abstract Thread getThread();

    /* renamed from: g1 */
    public void mo264672g1(long now, @NotNull AbstractC84092l1.c delayedTask) {
        RunnableC84123t0.f346818k.m264662u1(now, delayedTask);
    }

    /* renamed from: h1 */
    public final void m264673h1() {
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            C84048c.m264449a();
            LockSupport.unpark(thread);
        }
    }
}
