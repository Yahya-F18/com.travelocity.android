package xy1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationTravelGuideRecommendationData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lxy1/d;", "", "", "primary", "resource", "Lmd0/uq4;", "target", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "clickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uq4;Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uq4;", "d", "()Lmd0/uq4;", "getAccessibility", "e", "Lke/l;", "()Lke/l;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xy1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DestinationTravelGuideRecommendationButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String resource;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final uq4 target;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clickAnalytics;

    public DestinationTravelGuideRecommendationButton(String str, String str2, uq4 uq4Var, String str3, ClientSideAnalytics clientSideAnalytics) {
        this.primary = str;
        this.resource = str2;
        this.target = uq4Var;
        this.accessibility = str3;
        this.clickAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: c, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    /* renamed from: d, reason: from getter */
    public final uq4 getTarget() {
        return this.target;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTravelGuideRecommendationButton)) {
            return false;
        }
        DestinationTravelGuideRecommendationButton destinationTravelGuideRecommendationButton = (DestinationTravelGuideRecommendationButton) other;
        return Intrinsics.m123810e(this.primary, destinationTravelGuideRecommendationButton.primary) && Intrinsics.m123810e(this.resource, destinationTravelGuideRecommendationButton.resource) && this.target == destinationTravelGuideRecommendationButton.target && Intrinsics.m123810e(this.accessibility, destinationTravelGuideRecommendationButton.accessibility) && Intrinsics.m123810e(this.clickAnalytics, destinationTravelGuideRecommendationButton.clickAnalytics);
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resource;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        uq4 uq4Var = this.target;
        int iHashCode3 = (iHashCode2 + (uq4Var == null ? 0 : uq4Var.hashCode())) * 31;
        String str3 = this.accessibility;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clickAnalytics;
        return iHashCode4 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DestinationTravelGuideRecommendationButton(primary=" + this.primary + ", resource=" + this.resource + ", target=" + this.target + ", accessibility=" + this.accessibility + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
