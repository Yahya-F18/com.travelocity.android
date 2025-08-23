package nf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import if0.EnumC34192g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataUploadConfiguration.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\n\b\u0080\b\u0018\u0000  2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u001c\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u0011\u0010\u001b¨\u0006!"}, m122960d2 = {"Lnf0/a;", "", "Lif0/g;", "frequency", "", "maxBatchesPerUploadJob", "<init>", "(Lif0/g;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lif0/g;", "getFrequency$dd_sdk_android_core_release", "()Lif0/g;", "b", "I", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "d", "()J", "minDelayMs", "maxDelayMs", "e", "defaultDelayMs", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: nf0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DataUploadConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC34192g frequency;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int maxBatchesPerUploadJob;

    /* renamed from: c, reason: from kotlin metadata */
    public final long minDelayMs;

    /* renamed from: d, reason: from kotlin metadata */
    public final long maxDelayMs;

    /* renamed from: e, reason: from kotlin metadata */
    public final long defaultDelayMs;

    public DataUploadConfiguration(@NotNull EnumC34192g frequency, int i14) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        this.frequency = frequency;
        this.maxBatchesPerUploadJob = i14;
        this.minDelayMs = frequency.getBaseStepMs();
        this.maxDelayMs = 10 * frequency.getBaseStepMs();
        this.defaultDelayMs = 5 * frequency.getBaseStepMs();
    }

    /* renamed from: a, reason: from getter */
    public final long getDefaultDelayMs() {
        return this.defaultDelayMs;
    }

    /* renamed from: b, reason: from getter */
    public final int getMaxBatchesPerUploadJob() {
        return this.maxBatchesPerUploadJob;
    }

    /* renamed from: c, reason: from getter */
    public final long getMaxDelayMs() {
        return this.maxDelayMs;
    }

    /* renamed from: d, reason: from getter */
    public final long getMinDelayMs() {
        return this.minDelayMs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataUploadConfiguration)) {
            return false;
        }
        DataUploadConfiguration dataUploadConfiguration = (DataUploadConfiguration) other;
        return this.frequency == dataUploadConfiguration.frequency && this.maxBatchesPerUploadJob == dataUploadConfiguration.maxBatchesPerUploadJob;
    }

    public int hashCode() {
        return (this.frequency.hashCode() * 31) + Integer.hashCode(this.maxBatchesPerUploadJob);
    }

    @NotNull
    public String toString() {
        return "DataUploadConfiguration(frequency=" + this.frequency + ", maxBatchesPerUploadJob=" + this.maxBatchesPerUploadJob + ")";
    }
}
