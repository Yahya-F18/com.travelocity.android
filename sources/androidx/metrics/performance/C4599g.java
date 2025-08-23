package androidx.metrics.performance;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JankStatsBaseImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0010\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Landroidx/metrics/performance/g;", "", "Landroidx/metrics/performance/c;", "jankStats", "<init>", "(Landroidx/metrics/performance/c;)V", "", "enable", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/metrics/performance/c;", "getJankStats", "()Landroidx/metrics/performance/c;", "b", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.metrics.performance.g */
/* loaded from: classes12.dex */
public class C4599g {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static long f25530c = -1;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4595c jankStats;

    /* compiled from: JankStatsBaseImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/metrics/performance/g$a;", "", "<init>", "()V", "", "frameDuration", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "b", "(J)V", "", "NANOS_PER_MS", "I", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.metrics.performance.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m22006a() {
            return C4599g.f25530c;
        }

        /* renamed from: b */
        public final void m22007b(long j14) {
            C4599g.f25530c = j14;
        }

        public Companion() {
        }
    }

    public C4599g(@NotNull C4595c jankStats) {
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        this.jankStats = jankStats;
    }

    /* renamed from: c */
    public void mo21995c(boolean enable) {
        throw null;
    }
}
