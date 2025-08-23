package androidx.compose.foundation.lazy.layout;

import androidx.collection.C1766m0;
import androidx.collection.C1784v0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutPrefetchState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR$\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/s0;", "", "<init>", "()V", "", "new", "current", "d", "(JJ)J", "Landroidx/collection/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/m0;", PhoneLaunchActivity.TAG, "()Landroidx/collection/m0;", "averageCompositionTimeNanosByContentType", "b", "h", "averageMeasureTimeNanosByContentType", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "e", "()J", "averageCompositionTimeNanos", "g", "averageMeasureTimeNanos", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.s0 */
/* loaded from: classes.dex */
public final class C2186s0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1766m0<Object> averageCompositionTimeNanosByContentType = C1784v0.m6261a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C1766m0<Object> averageMeasureTimeNanosByContentType = C1784v0.m6261a();

    /* renamed from: c, reason: from kotlin metadata */
    public long averageCompositionTimeNanos;

    /* renamed from: d, reason: from kotlin metadata */
    public long averageMeasureTimeNanos;

    /* renamed from: d */
    public final long m8202d(long j14, long current) {
        if (current == 0) {
            return j14;
        }
        long j15 = 4;
        return ((current / j15) * 3) + (j14 / j15);
    }

    /* renamed from: e, reason: from getter */
    public final long getAverageCompositionTimeNanos() {
        return this.averageCompositionTimeNanos;
    }

    @NotNull
    /* renamed from: f */
    public final C1766m0<Object> m8204f() {
        return this.averageCompositionTimeNanosByContentType;
    }

    /* renamed from: g, reason: from getter */
    public final long getAverageMeasureTimeNanos() {
        return this.averageMeasureTimeNanos;
    }

    @NotNull
    /* renamed from: h */
    public final C1766m0<Object> m8206h() {
        return this.averageMeasureTimeNanosByContentType;
    }
}
