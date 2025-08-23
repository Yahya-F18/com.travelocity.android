package p401l7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: PagingConfig.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 \u00142\u00020\u0001:\u0001\fBC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0015"}, m122960d2 = {"Ll7/k0;", "", "", "pageSize", "prefetchDistance", "", "enablePlaceholders", "initialLoadSize", "maxSize", "jumpThreshold", "<init>", "(IIZIII)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "e", PhoneLaunchActivity.TAG, "g", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.k0 */
/* loaded from: classes12.dex */
public final class C43173k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    public final int pageSize;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public final int prefetchDistance;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    public final boolean enablePlaceholders;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public final int initialLoadSize;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final int maxSize;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public final int jumpThreshold;

    @JvmOverloads
    public C43173k0(int i14, int i15, boolean z14, int i16, int i17, int i18) {
        this.pageSize = i14;
        this.prefetchDistance = i15;
        this.enablePlaceholders = z14;
        this.initialLoadSize = i16;
        this.maxSize = i17;
        this.jumpThreshold = i18;
        if (!z14 && i15 == 0) {
            throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
        }
        if (i17 == Integer.MAX_VALUE || i17 >= (i15 * 2) + i14) {
            if (i18 != Integer.MIN_VALUE && i18 <= 0) {
                throw new IllegalArgumentException("jumpThreshold must be positive to enable jumps or COUNT_UNDEFINED to disable jumping.");
            }
            return;
        }
        throw new IllegalArgumentException("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=" + i14 + ", prefetchDist=" + i15 + ", maxSize=" + i17);
    }

    public /* synthetic */ C43173k0(int i14, int i15, boolean z14, int i16, int i17, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i19 & 2) != 0 ? i14 : i15, (i19 & 4) != 0 ? true : z14, (i19 & 8) != 0 ? i14 * 3 : i16, (i19 & 16) != 0 ? Integer.MAX_VALUE : i17, (i19 & 32) != 0 ? Integer.MIN_VALUE : i18);
    }
}
