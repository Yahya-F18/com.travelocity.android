package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003*\f\b\u0007\u0010\u0005\"\u00020\u00042\u00020\u0004¨\u0006\u0006"}, m122960d2 = {"Ljava/util/concurrent/Executor;", "Lxv3/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/concurrent/Executor;)Lxv3/k0;", "Lxv3/r1;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.t1 */
/* loaded from: classes11.dex */
public final class C84124t1 {
    @JvmName
    @NotNull
    /* renamed from: a */
    public static final AbstractC84087k0 m264745a(@NotNull Executor executor) {
        AbstractC84087k0 abstractC84087k0;
        ExecutorC84055d1 executorC84055d1 = executor instanceof ExecutorC84055d1 ? (ExecutorC84055d1) executor : null;
        return (executorC84055d1 == null || (abstractC84087k0 = executorC84055d1.dispatcher) == null) ? new C84120s1(executor) : abstractC84087k0;
    }
}
