package a42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSHeadingFragment;

/* compiled from: BagsSizeAndWeightRowData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000e¨\u0006\""}, m122960d2 = {"La42/a;", "", "", "Lmp/s4;", "egcsAnalytics", "La42/f;", "content", "Lwr/z;", "toolbarTitle", "", "closeIconToken", "<init>", "(Ljava/util/List;La42/f;Lwr/z;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "La42/f;", "()La42/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/z;", "()Lwr/z;", "d", "Ljava/lang/String;", "getCloseIconToken", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a42.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsBagSizeAndWeightLimitSheetData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsClickStreamAnalyticsFragment> egcsAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSheetMessageContent content;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSHeadingFragment toolbarTitle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closeIconToken;

    public FlightsBagSizeAndWeightLimitSheetData(@NotNull List<FlightsClickStreamAnalyticsFragment> egcsAnalytics, @NotNull FlightsSheetMessageContent content, EGDSHeadingFragment c80780z, @NotNull String closeIconToken) {
        Intrinsics.checkNotNullParameter(egcsAnalytics, "egcsAnalytics");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(closeIconToken, "closeIconToken");
        this.egcsAnalytics = egcsAnalytics;
        this.content = content;
        this.toolbarTitle = c80780z;
        this.closeIconToken = closeIconToken;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsSheetMessageContent getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsClickStreamAnalyticsFragment> m680b() {
        return this.egcsAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final EGDSHeadingFragment getToolbarTitle() {
        return this.toolbarTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBagSizeAndWeightLimitSheetData)) {
            return false;
        }
        FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData = (FlightsBagSizeAndWeightLimitSheetData) other;
        return Intrinsics.m123810e(this.egcsAnalytics, flightsBagSizeAndWeightLimitSheetData.egcsAnalytics) && Intrinsics.m123810e(this.content, flightsBagSizeAndWeightLimitSheetData.content) && Intrinsics.m123810e(this.toolbarTitle, flightsBagSizeAndWeightLimitSheetData.toolbarTitle) && Intrinsics.m123810e(this.closeIconToken, flightsBagSizeAndWeightLimitSheetData.closeIconToken);
    }

    public int hashCode() {
        int iHashCode = ((this.egcsAnalytics.hashCode() * 31) + this.content.hashCode()) * 31;
        EGDSHeadingFragment c80780z = this.toolbarTitle;
        return ((iHashCode + (c80780z == null ? 0 : c80780z.hashCode())) * 31) + this.closeIconToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBagSizeAndWeightLimitSheetData(egcsAnalytics=" + this.egcsAnalytics + ", content=" + this.content + ", toolbarTitle=" + this.toolbarTitle + ", closeIconToken=" + this.closeIconToken + ")";
    }
}
