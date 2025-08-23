package nq1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageCarouselData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lnq1/g0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/p;", "analytics", "<init>", "(Ljava/lang/String;Lke/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Lke/p;", "()Lke/p;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nq1.g0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ImageClickAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideIncludeUISPrimeAnalytics analytics;

    public ImageClickAction(@NotNull String accessibility, @NotNull ClientSideIncludeUISPrimeAnalytics analytics) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.accessibility = accessibility;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClientSideIncludeUISPrimeAnalytics getAnalytics() {
        return this.analytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageClickAction)) {
            return false;
        }
        ImageClickAction imageClickAction = (ImageClickAction) other;
        return Intrinsics.m123810e(this.accessibility, imageClickAction.accessibility) && Intrinsics.m123810e(this.analytics, imageClickAction.analytics);
    }

    public int hashCode() {
        return (this.accessibility.hashCode() * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageClickAction(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ")";
    }
}
