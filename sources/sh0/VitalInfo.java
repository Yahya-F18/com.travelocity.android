package sh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: VitalInfo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lsh0/k;", "", "", "sampleCount", "", "minValue", "maxValue", "meanValue", "<init>", "(IDDD)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "e", "b", "D", "d", "()D", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sh0.k, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VitalInfo {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final VitalInfo f275439f = new VitalInfo(0, Double.MAX_VALUE, -1.7976931348623157E308d, MapConstants.DEFAULT_COORDINATE);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int sampleCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final double minValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final double maxValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final double meanValue;

    /* compiled from: VitalInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsh0/k$a;", "", "<init>", "()V", "Lsh0/k;", "EMPTY", "Lsh0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsh0/k;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final VitalInfo m214816a() {
            return VitalInfo.f275439f;
        }

        public Companion() {
        }
    }

    public VitalInfo(int i14, double d14, double d15, double d16) {
        this.sampleCount = i14;
        this.minValue = d14;
        this.maxValue = d15;
        this.meanValue = d16;
    }

    /* renamed from: b, reason: from getter */
    public final double getMaxValue() {
        return this.maxValue;
    }

    /* renamed from: c, reason: from getter */
    public final double getMeanValue() {
        return this.meanValue;
    }

    /* renamed from: d, reason: from getter */
    public final double getMinValue() {
        return this.minValue;
    }

    /* renamed from: e, reason: from getter */
    public final int getSampleCount() {
        return this.sampleCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VitalInfo)) {
            return false;
        }
        VitalInfo vitalInfo = (VitalInfo) other;
        return this.sampleCount == vitalInfo.sampleCount && Double.compare(this.minValue, vitalInfo.minValue) == 0 && Double.compare(this.maxValue, vitalInfo.maxValue) == 0 && Double.compare(this.meanValue, vitalInfo.meanValue) == 0;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.sampleCount) * 31) + Double.hashCode(this.minValue)) * 31) + Double.hashCode(this.maxValue)) * 31) + Double.hashCode(this.meanValue);
    }

    @NotNull
    public String toString() {
        return "VitalInfo(sampleCount=" + this.sampleCount + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", meanValue=" + this.meanValue + ")";
    }
}
