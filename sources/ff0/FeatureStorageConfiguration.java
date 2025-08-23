package ff0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureStorageConfiguration.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0015B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"Lff0/d;", "", "", "maxItemSize", "", "maxItemsPerBatch", C20116a.f68533k, "oldBatchThreshold", "<init>", "(JIJJ)V", "b", "(JIJJ)Lff0/d;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "e", "()J", "I", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "g", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ff0.d, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FeatureStorageConfiguration {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final FeatureStorageConfiguration f99279f = new FeatureStorageConfiguration(524288, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 4194304, 64800000);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long maxItemSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int maxItemsPerBatch;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long maxBatchSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long oldBatchThreshold;

    /* compiled from: FeatureStorageConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lff0/d$a;", "", "<init>", "()V", "Lff0/d;", OneKeyLoyaltyFragment.DEFAULT, "Lff0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lff0/d;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ff0.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FeatureStorageConfiguration m80399a() {
            return FeatureStorageConfiguration.f99279f;
        }

        public Companion() {
        }
    }

    public FeatureStorageConfiguration(long j14, int i14, long j15, long j16) {
        this.maxItemSize = j14;
        this.maxItemsPerBatch = i14;
        this.maxBatchSize = j15;
        this.oldBatchThreshold = j16;
    }

    /* renamed from: c */
    public static /* synthetic */ FeatureStorageConfiguration m80393c(FeatureStorageConfiguration featureStorageConfiguration, long j14, int i14, long j15, long j16, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            j14 = featureStorageConfiguration.maxItemSize;
        }
        long j17 = j14;
        if ((i15 & 2) != 0) {
            i14 = featureStorageConfiguration.maxItemsPerBatch;
        }
        int i16 = i14;
        if ((i15 & 4) != 0) {
            j15 = featureStorageConfiguration.maxBatchSize;
        }
        long j18 = j15;
        if ((i15 & 8) != 0) {
            j16 = featureStorageConfiguration.oldBatchThreshold;
        }
        return featureStorageConfiguration.m80394b(j17, i16, j18, j16);
    }

    @NotNull
    /* renamed from: b */
    public final FeatureStorageConfiguration m80394b(long maxItemSize, int maxItemsPerBatch, long maxBatchSize, long oldBatchThreshold) {
        return new FeatureStorageConfiguration(maxItemSize, maxItemsPerBatch, maxBatchSize, oldBatchThreshold);
    }

    /* renamed from: d, reason: from getter */
    public final long getMaxBatchSize() {
        return this.maxBatchSize;
    }

    /* renamed from: e, reason: from getter */
    public final long getMaxItemSize() {
        return this.maxItemSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureStorageConfiguration)) {
            return false;
        }
        FeatureStorageConfiguration featureStorageConfiguration = (FeatureStorageConfiguration) other;
        return this.maxItemSize == featureStorageConfiguration.maxItemSize && this.maxItemsPerBatch == featureStorageConfiguration.maxItemsPerBatch && this.maxBatchSize == featureStorageConfiguration.maxBatchSize && this.oldBatchThreshold == featureStorageConfiguration.oldBatchThreshold;
    }

    /* renamed from: f, reason: from getter */
    public final int getMaxItemsPerBatch() {
        return this.maxItemsPerBatch;
    }

    /* renamed from: g, reason: from getter */
    public final long getOldBatchThreshold() {
        return this.oldBatchThreshold;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.maxItemSize) * 31) + Integer.hashCode(this.maxItemsPerBatch)) * 31) + Long.hashCode(this.maxBatchSize)) * 31) + Long.hashCode(this.oldBatchThreshold);
    }

    @NotNull
    public String toString() {
        return "FeatureStorageConfiguration(maxItemSize=" + this.maxItemSize + ", maxItemsPerBatch=" + this.maxItemsPerBatch + ", maxBatchSize=" + this.maxBatchSize + ", oldBatchThreshold=" + this.oldBatchThreshold + ")";
    }
}
