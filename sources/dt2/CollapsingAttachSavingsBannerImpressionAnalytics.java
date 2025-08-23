package dt2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCollapsingAttachSavingsBanner.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ldt2/a;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "event", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dt2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CollapsingAttachSavingsBannerImpressionAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String event;

    public CollapsingAttachSavingsBannerImpressionAnalytics(@NotNull String referrerId, @NotNull String linkName, @NotNull String event) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(event, "event");
        this.referrerId = referrerId;
        this.linkName = linkName;
        this.event = event;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollapsingAttachSavingsBannerImpressionAnalytics)) {
            return false;
        }
        CollapsingAttachSavingsBannerImpressionAnalytics collapsingAttachSavingsBannerImpressionAnalytics = (CollapsingAttachSavingsBannerImpressionAnalytics) other;
        return Intrinsics.m123810e(this.referrerId, collapsingAttachSavingsBannerImpressionAnalytics.referrerId) && Intrinsics.m123810e(this.linkName, collapsingAttachSavingsBannerImpressionAnalytics.linkName) && Intrinsics.m123810e(this.event, collapsingAttachSavingsBannerImpressionAnalytics.event);
    }

    public int hashCode() {
        return (((this.referrerId.hashCode() * 31) + this.linkName.hashCode()) * 31) + this.event.hashCode();
    }

    @NotNull
    public String toString() {
        return "CollapsingAttachSavingsBannerImpressionAnalytics(referrerId=" + this.referrerId + ", linkName=" + this.linkName + ", event=" + this.event + ")";
    }
}
