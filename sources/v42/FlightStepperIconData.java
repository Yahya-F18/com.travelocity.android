package v42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: FlightInfoSiteStepIndicator.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lv42/e;", "", "", "resId", "Lpc3/a;", "size", "contentDescription", "<init>", "(Ljava/lang/String;Lpc3/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpc3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpc3/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v42.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightStepperIconData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC59867a size;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public FlightStepperIconData(@NotNull String resId, @NotNull EnumC59867a size, String str) {
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(size, "size");
        this.resId = resId;
        this.size = size;
        this.contentDescription = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getResId() {
        return this.resId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC59867a getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightStepperIconData)) {
            return false;
        }
        FlightStepperIconData flightStepperIconData = (FlightStepperIconData) other;
        return Intrinsics.m123810e(this.resId, flightStepperIconData.resId) && this.size == flightStepperIconData.size && Intrinsics.m123810e(this.contentDescription, flightStepperIconData.contentDescription);
    }

    public int hashCode() {
        int iHashCode = ((this.resId.hashCode() * 31) + this.size.hashCode()) * 31;
        String str = this.contentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightStepperIconData(resId=" + this.resId + ", size=" + this.size + ", contentDescription=" + this.contentDescription + ")";
    }
}
