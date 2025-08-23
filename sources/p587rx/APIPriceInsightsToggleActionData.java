package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsToggleActionData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u001f"}, m122960d2 = {"Lrx/l5;", "Lma/m0;", "", "lowestPredictedPrice", "", "lowestPredictedPriceDate", "priceTrend", "", "timeSeriesTierShown", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Double;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Double;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "I", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.l5, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsToggleActionData implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Double lowestPredictedPrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String lowestPredictedPriceDate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String priceTrend;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int timeSeriesTierShown;

    public APIPriceInsightsToggleActionData(Double d14, String str, String str2, int i14) {
        this.lowestPredictedPrice = d14;
        this.lowestPredictedPriceDate = str;
        this.priceTrend = str2;
        this.timeSeriesTierShown = i14;
    }

    /* renamed from: a, reason: from getter */
    public final Double getLowestPredictedPrice() {
        return this.lowestPredictedPrice;
    }

    /* renamed from: b, reason: from getter */
    public final String getLowestPredictedPriceDate() {
        return this.lowestPredictedPriceDate;
    }

    /* renamed from: c, reason: from getter */
    public final String getPriceTrend() {
        return this.priceTrend;
    }

    /* renamed from: d, reason: from getter */
    public final int getTimeSeriesTierShown() {
        return this.timeSeriesTierShown;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsToggleActionData)) {
            return false;
        }
        APIPriceInsightsToggleActionData aPIPriceInsightsToggleActionData = (APIPriceInsightsToggleActionData) other;
        return Intrinsics.m123810e(this.lowestPredictedPrice, aPIPriceInsightsToggleActionData.lowestPredictedPrice) && Intrinsics.m123810e(this.lowestPredictedPriceDate, aPIPriceInsightsToggleActionData.lowestPredictedPriceDate) && Intrinsics.m123810e(this.priceTrend, aPIPriceInsightsToggleActionData.priceTrend) && this.timeSeriesTierShown == aPIPriceInsightsToggleActionData.timeSeriesTierShown;
    }

    public int hashCode() {
        Double d14 = this.lowestPredictedPrice;
        int iHashCode = (d14 == null ? 0 : d14.hashCode()) * 31;
        String str = this.lowestPredictedPriceDate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.priceTrend;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.timeSeriesTierShown);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsToggleActionData(lowestPredictedPrice=" + this.lowestPredictedPrice + ", lowestPredictedPriceDate=" + this.lowestPredictedPriceDate + ", priceTrend=" + this.priceTrend + ", timeSeriesTierShown=" + this.timeSeriesTierShown + ")";
    }
}
