package hi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityOfferFilterInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityOfferLazyQueryParams.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhi1/a;", "", "", "offerId", "Lmd0/z2;", "activityOfferFilterInput", "<init>", "(Ljava/lang/String;Lmd0/z2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/z2;", "()Lmd0/z2;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hi1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityOfferLazyQueryParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String offerId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityOfferFilterInput activityOfferFilterInput;

    public ActivityOfferLazyQueryParams(@NotNull String offerId, @NotNull ActivityOfferFilterInput activityOfferFilterInput) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(activityOfferFilterInput, "activityOfferFilterInput");
        this.offerId = offerId;
        this.activityOfferFilterInput = activityOfferFilterInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ActivityOfferFilterInput getActivityOfferFilterInput() {
        return this.activityOfferFilterInput;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityOfferLazyQueryParams)) {
            return false;
        }
        ActivityOfferLazyQueryParams activityOfferLazyQueryParams = (ActivityOfferLazyQueryParams) other;
        return Intrinsics.m123810e(this.offerId, activityOfferLazyQueryParams.offerId) && Intrinsics.m123810e(this.activityOfferFilterInput, activityOfferLazyQueryParams.activityOfferFilterInput);
    }

    public int hashCode() {
        return (this.offerId.hashCode() * 31) + this.activityOfferFilterInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityOfferLazyQueryParams(offerId=" + this.offerId + ", activityOfferFilterInput=" + this.activityOfferFilterInput + ")";
    }
}
