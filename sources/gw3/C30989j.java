package gw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20877d0;
import cw3.C20881f0;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n*\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013\"\u0014\u0010\u0018\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010\"\u0016\u0010\u001c\u001a\u00020\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b*\f\b\u0000\u0010\u001d\"\u00020\u00002\u00020\u0000¨\u0006\u001e"}, m122960d2 = {"", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ljava/lang/String;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "submissionTime", "Lgw3/h;", "b", "(Ljava/lang/Runnable;JZ)Lgw3/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "DEFAULT_SCHEDULER_NAME", "J", "WORK_STEALING_TIME_RESOLUTION_NS", "", "I", "CORE_POOL_SIZE", "d", "MAX_POOL_SIZE", "e", "IDLE_WORKER_KEEP_ALIVE_NS", "Lgw3/g;", PhoneLaunchActivity.TAG, "Lgw3/g;", "schedulerTimeSource", "TaskContext", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw3.j */
/* loaded from: classes11.dex */
public final class C30989j {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final String f115946a = C20877d0.m61050e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b */
    @JvmField
    public static final long f115947b = C20881f0.m61064f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* renamed from: c */
    @JvmField
    public static final int f115948c = C20881f0.m61063e("kotlinx.coroutines.scheduler.core.pool.size", C41123b.m123969g(C20877d0.m61046a(), 2), 1, 0, 8, null);

    /* renamed from: d */
    @JvmField
    public static final int f115949d = C20881f0.m61063e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* renamed from: e */
    @JvmField
    public static final long f115950e = TimeUnit.SECONDS.toNanos(C20881f0.m61064f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* renamed from: f */
    @JvmField
    @NotNull
    public static AbstractC30986g f115951f = C30984e.f115937a;

    @NotNull
    /* renamed from: b */
    public static final AbstractRunnableC30987h m92381b(@NotNull Runnable runnable, long j14, boolean z14) {
        return new C30988i(runnable, j14, z14);
    }

    /* renamed from: c */
    public static final String m92382c(boolean z14) {
        return z14 ? "Blocking" : "Non-blocking";
    }
}
