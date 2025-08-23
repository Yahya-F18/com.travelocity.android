package xv3;

import io.ably.lib.transport.Defaults;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Interruptible.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000b\u0010!\u001a\u00020 8\u0002X\u0082\u0004¨\u0006\""}, m122960d2 = {"Lxv3/z2;", "Lxv3/f2;", "<init>", "()V", "Lxv3/b2;", "job", "", "A", "(Lxv3/b2;)V", "x", "", "cause", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "", "state", "", "z", "(I)Ljava/lang/Void;", "Ljava/lang/Thread;", "kotlin.jvm.PlatformType", "h", "Ljava/lang/Thread;", "targetThread", "Lxv3/g1;", "i", "Lxv3/g1;", "cancelHandle", "", "u", "()Z", "onCancelling", "", "_state", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.z2 */
/* loaded from: classes11.dex */
public final class C84149z2 extends AbstractC84066f2 {

    /* renamed from: j */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346835j = AtomicIntegerFieldUpdater.newUpdater(C84149z2.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* renamed from: h, reason: from kotlin metadata */
    public final Thread targetThread = Thread.currentThread();

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC84070g1 cancelHandle;

    /* renamed from: A */
    public final void m264778A(@NotNull InterfaceC84046b2 job) {
        int i14;
        this.cancelHandle = C84061e2.m264512o(job, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346835j;
        do {
            i14 = atomicIntegerFieldUpdater.get(this);
            if (i14 != 0) {
                if (i14 == 2 || i14 == 3) {
                    return;
                }
                m264780z(i14);
                throw new KotlinNothingValueException();
            }
        } while (!f346835j.compareAndSet(this, i14, 0));
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: u */
    public boolean mo264421u() {
        return true;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: v */
    public void mo264422v(Throwable cause) {
        int i14;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346835j;
        do {
            i14 = atomicIntegerFieldUpdater.get(this);
            if (i14 != 0) {
                if (i14 == 1 || i14 == 2 || i14 == 3) {
                    return;
                }
                m264780z(i14);
                throw new KotlinNothingValueException();
            }
        } while (!f346835j.compareAndSet(this, i14, 2));
        this.targetThread.interrupt();
        f346835j.set(this, 3);
    }

    /* renamed from: x */
    public final void m264779x() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346835j;
        while (true) {
            int i14 = atomicIntegerFieldUpdater.get(this);
            if (i14 != 0) {
                if (i14 != 2) {
                    if (i14 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m264780z(i14);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (f346835j.compareAndSet(this, i14, 1)) {
                InterfaceC84070g1 interfaceC84070g1 = this.cancelHandle;
                if (interfaceC84070g1 != null) {
                    interfaceC84070g1.dispose();
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: z */
    public final Void m264780z(int state) {
        throw new IllegalStateException(("Illegal state " + state).toString());
    }
}
