package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: locks.kt */
/* loaded from: classes11.dex */
public interface SimpleLock {

    /* renamed from: a */
    @NotNull
    public static final Companion f163722a = Companion.f163723a;

    /* compiled from: locks.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f163723a = new Companion();

        private Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final DefaultSimpleLock m129396a(Runnable runnable, Function1<? super InterruptedException, Unit> function1) {
            return (runnable == null || function1 == null) ? new DefaultSimpleLock(null, 1, null) : new CancellableSimpleLock(runnable, function1);
        }
    }

    void lock();

    void unlock();
}
