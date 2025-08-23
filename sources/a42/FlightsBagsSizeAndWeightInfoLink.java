package a42;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagsSizeAndWeightRowData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"La42/b;", "", "", "linkText", "linkIconToken", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lmp/s4;", "egcsAnalytics", "egcsClickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a42.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsBagsSizeAndWeightInfoLink {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkIconToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsClickStreamAnalyticsFragment> egcsAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsClickStreamAnalyticsFragment> egcsClickAnalytics;

    public FlightsBagsSizeAndWeightInfoLink(@NotNull String linkText, @NotNull String linkIconToken, String str, @NotNull List<FlightsClickStreamAnalyticsFragment> egcsAnalytics, @NotNull List<FlightsClickStreamAnalyticsFragment> egcsClickAnalytics) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(linkIconToken, "linkIconToken");
        Intrinsics.checkNotNullParameter(egcsAnalytics, "egcsAnalytics");
        Intrinsics.checkNotNullParameter(egcsClickAnalytics, "egcsClickAnalytics");
        this.linkText = linkText;
        this.linkIconToken = linkIconToken;
        this.accessibility = str;
        this.egcsAnalytics = egcsAnalytics;
        this.egcsClickAnalytics = egcsClickAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsClickStreamAnalyticsFragment> m683b() {
        return this.egcsAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<FlightsClickStreamAnalyticsFragment> m684c() {
        return this.egcsClickAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLinkIconToken() {
        return this.linkIconToken;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBagsSizeAndWeightInfoLink)) {
            return false;
        }
        FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLink = (FlightsBagsSizeAndWeightInfoLink) other;
        return Intrinsics.m123810e(this.linkText, flightsBagsSizeAndWeightInfoLink.linkText) && Intrinsics.m123810e(this.linkIconToken, flightsBagsSizeAndWeightInfoLink.linkIconToken) && Intrinsics.m123810e(this.accessibility, flightsBagsSizeAndWeightInfoLink.accessibility) && Intrinsics.m123810e(this.egcsAnalytics, flightsBagsSizeAndWeightInfoLink.egcsAnalytics) && Intrinsics.m123810e(this.egcsClickAnalytics, flightsBagsSizeAndWeightInfoLink.egcsClickAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.linkText.hashCode() * 31) + this.linkIconToken.hashCode()) * 31;
        String str = this.accessibility;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.egcsAnalytics.hashCode()) * 31) + this.egcsClickAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBagsSizeAndWeightInfoLink(linkText=" + this.linkText + ", linkIconToken=" + this.linkIconToken + ", accessibility=" + this.accessibility + ", egcsAnalytics=" + this.egcsAnalytics + ", egcsClickAnalytics=" + this.egcsClickAnalytics + ")";
    }
}
