package kotlin.time;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;

/* compiled from: longSaturatedMath.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, m122960d2 = {"", "value", "Lkotlin/time/Duration;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J", "origin1", "origin2", "Lkotlin/time/DurationUnit;", "unit", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JJLkotlin/time/DurationUnit;)J", "value1", "value2", "b", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LongSaturatedMathKt {
    /* renamed from: a */
    public static final long m130519a(long j14) {
        return j14 < 0 ? Duration.INSTANCE.m130486b() : Duration.INSTANCE.m130485a();
    }

    /* renamed from: b */
    public static final long m130520b(long j14, long j15, DurationUnit durationUnit) {
        long j16 = j14 - j15;
        if (((j16 ^ j14) & (~(j16 ^ j15))) >= 0) {
            return DurationKt.m130509t(j16, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.f164533g;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return Duration.m130466X(m130519a(j16));
        }
        long jM130513b = DurationUnitKt__DurationUnitJvmKt.m130513b(1L, durationUnit2, durationUnit);
        long j17 = (j14 / jM130513b) - (j15 / jM130513b);
        long j18 = (j14 % jM130513b) - (j15 % jM130513b);
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m130459Q(DurationKt.m130509t(j17, durationUnit2), DurationKt.m130509t(j18, durationUnit));
    }

    /* renamed from: c */
    public static final long m130521c(long j14, long j15, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return ((j15 - 1) | 1) == Long.MAX_VALUE ? j14 == j15 ? Duration.INSTANCE.m130487c() : Duration.m130466X(m130519a(j15)) : (1 | (j14 - 1)) == Long.MAX_VALUE ? m130519a(j14) : m130520b(j14, j15, unit);
    }
}
