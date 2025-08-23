package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightsDisableMutationDataInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lmd0/ot2;", "", "Lma/w0;", "", "lowestPredictedPrice", "", "lowestPredictedPriceDate", "priceTrend", "", "timeSeriesTierShown", "<init>", "(Lma/w0;Lma/w0;Lma/w0;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "I", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ot2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PriceInsightsDisableMutationDataInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Double> lowestPredictedPrice;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> lowestPredictedPriceDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> priceTrend;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int timeSeriesTierShown;

    public PriceInsightsDisableMutationDataInput(@NotNull AbstractC46506w0<Double> lowestPredictedPrice, @NotNull AbstractC46506w0<String> lowestPredictedPriceDate, @NotNull AbstractC46506w0<String> priceTrend, int i14) {
        Intrinsics.checkNotNullParameter(lowestPredictedPrice, "lowestPredictedPrice");
        Intrinsics.checkNotNullParameter(lowestPredictedPriceDate, "lowestPredictedPriceDate");
        Intrinsics.checkNotNullParameter(priceTrend, "priceTrend");
        this.lowestPredictedPrice = lowestPredictedPrice;
        this.lowestPredictedPriceDate = lowestPredictedPriceDate;
        this.priceTrend = priceTrend;
        this.timeSeriesTierShown = i14;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Double> m155207a() {
        return this.lowestPredictedPrice;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m155208b() {
        return this.lowestPredictedPriceDate;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m155209c() {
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
        if (!(other instanceof PriceInsightsDisableMutationDataInput)) {
            return false;
        }
        PriceInsightsDisableMutationDataInput priceInsightsDisableMutationDataInput = (PriceInsightsDisableMutationDataInput) other;
        return Intrinsics.m123810e(this.lowestPredictedPrice, priceInsightsDisableMutationDataInput.lowestPredictedPrice) && Intrinsics.m123810e(this.lowestPredictedPriceDate, priceInsightsDisableMutationDataInput.lowestPredictedPriceDate) && Intrinsics.m123810e(this.priceTrend, priceInsightsDisableMutationDataInput.priceTrend) && this.timeSeriesTierShown == priceInsightsDisableMutationDataInput.timeSeriesTierShown;
    }

    public int hashCode() {
        return (((((this.lowestPredictedPrice.hashCode() * 31) + this.lowestPredictedPriceDate.hashCode()) * 31) + this.priceTrend.hashCode()) * 31) + Integer.hashCode(this.timeSeriesTierShown);
    }

    @NotNull
    public String toString() {
        return "PriceInsightsDisableMutationDataInput(lowestPredictedPrice=" + this.lowestPredictedPrice + ", lowestPredictedPriceDate=" + this.lowestPredictedPriceDate + ", priceTrend=" + this.priceTrend + ", timeSeriesTierShown=" + this.timeSeriesTierShown + ")";
    }
}
