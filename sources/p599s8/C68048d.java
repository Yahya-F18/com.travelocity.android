package p599s8;

import androidx.work.InterfaceC4897d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p567r8.C63818a0;
import p567r8.InterfaceC63844n0;

/* compiled from: TimeLimiter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ls8/d;", "", "Landroidx/work/d0;", "runnableScheduler", "Lr8/n0;", "launcher", "", "timeoutMs", "<init>", "(Landroidx/work/d0;Lr8/n0;J)V", "Lr8/a0;", "token", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lr8/a0;)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/work/d0;", "Lr8/n0;", "J", "d", "Ljava/lang/Object;", "lock", "", "Ljava/lang/Runnable;", "e", "Ljava/util/Map;", "tracked", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s8.d */
/* loaded from: classes12.dex */
public final class C68048d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4897d0 runnableScheduler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC63844n0 launcher;

    /* renamed from: c, reason: from kotlin metadata */
    public final long timeoutMs;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<C63818a0, Runnable> tracked;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C68048d(@NotNull InterfaceC4897d0 runnableScheduler, @NotNull InterfaceC63844n0 launcher) {
        this(runnableScheduler, launcher, 0L, 4, null);
        Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
    }

    /* renamed from: d */
    public static final void m213564d(C68048d this$0, C63818a0 token) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(token, "$token");
        this$0.launcher.mo198593a(token, 3);
    }

    /* renamed from: b */
    public final void m213565b(@NotNull C63818a0 token) {
        Runnable runnableRemove;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.lock) {
            runnableRemove = this.tracked.remove(token);
        }
        if (runnableRemove != null) {
            this.runnableScheduler.mo23366a(runnableRemove);
        }
    }

    /* renamed from: c */
    public final void m213566c(@NotNull final C63818a0 token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Runnable runnable = new Runnable() { // from class: s8.c
            @Override // java.lang.Runnable
            public final void run() {
                C68048d.m213564d(this.f272122d, token);
            }
        };
        synchronized (this.lock) {
            this.tracked.put(token, runnable);
        }
        this.runnableScheduler.mo23367b(this.timeoutMs, runnable);
    }

    @JvmOverloads
    public C68048d(@NotNull InterfaceC4897d0 runnableScheduler, @NotNull InterfaceC63844n0 launcher, long j14) {
        Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.runnableScheduler = runnableScheduler;
        this.launcher = launcher;
        this.timeoutMs = j14;
        this.lock = new Object();
        this.tracked = new LinkedHashMap();
    }

    public /* synthetic */ C68048d(InterfaceC4897d0 interfaceC4897d0, InterfaceC63844n0 interfaceC63844n0, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC4897d0, interfaceC63844n0, (i14 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j14);
    }
}
