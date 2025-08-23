package dg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import if0.BackPressureStrategy;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg0.InterfaceExecutorServiceC43844a;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackPressureExecutorService.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0017B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Ldg0/a;", "Ljava/util/concurrent/ThreadPoolExecutor;", "Llg0/a;", "Lbf0/a;", "logger", "", "executorContext", "Lif0/b;", "backpressureStrategy", "<init>", "(Lbf0/a;Ljava/lang/String;Lif0/b;)V", "Ljava/lang/Runnable;", "r", "", "t", "", "afterExecute", "(Ljava/lang/Runnable;Ljava/lang/Throwable;)V", "d", "Lbf0/a;", "getLogger", "()Lbf0/a;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dg0.a */
/* loaded from: classes17.dex */
public final class C21738a extends ThreadPoolExecutor implements InterfaceExecutorServiceC43844a {

    /* renamed from: f */
    public static final long f75230f = TimeUnit.SECONDS.toMillis(5);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a logger;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21738a(@NotNull InterfaceC6448a logger, @NotNull String executorContext, @NotNull BackPressureStrategy backpressureStrategy) {
        super(1, 1, f75230f, TimeUnit.MILLISECONDS, new C21739b(logger, executorContext, backpressureStrategy), new ThreadFactoryC21740c(executorContext));
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        Intrinsics.checkNotNullParameter(backpressureStrategy, "backpressureStrategy");
        this.logger = logger;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable r14, Throwable t14) throws ExecutionException, InterruptedException {
        super.afterExecute(r14, t14);
        C21744g.m63849a(r14, t14, this.logger);
    }
}
