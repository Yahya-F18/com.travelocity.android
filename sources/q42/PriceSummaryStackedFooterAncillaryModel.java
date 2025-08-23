package q42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceSummaryFooterStackedModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lq42/f;", "", "", "priceSummaryStackedFooterAncillaryCount", "priceSummaryStackedFooterPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q42.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceSummaryStackedFooterAncillaryModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String priceSummaryStackedFooterAncillaryCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String priceSummaryStackedFooterPrice;

    public PriceSummaryStackedFooterAncillaryModel(String str, String str2) {
        this.priceSummaryStackedFooterAncillaryCount = str;
        this.priceSummaryStackedFooterPrice = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getPriceSummaryStackedFooterAncillaryCount() {
        return this.priceSummaryStackedFooterAncillaryCount;
    }

    /* renamed from: b, reason: from getter */
    public final String getPriceSummaryStackedFooterPrice() {
        return this.priceSummaryStackedFooterPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryStackedFooterAncillaryModel)) {
            return false;
        }
        PriceSummaryStackedFooterAncillaryModel priceSummaryStackedFooterAncillaryModel = (PriceSummaryStackedFooterAncillaryModel) other;
        return Intrinsics.m123810e(this.priceSummaryStackedFooterAncillaryCount, priceSummaryStackedFooterAncillaryModel.priceSummaryStackedFooterAncillaryCount) && Intrinsics.m123810e(this.priceSummaryStackedFooterPrice, priceSummaryStackedFooterAncillaryModel.priceSummaryStackedFooterPrice);
    }

    public int hashCode() {
        String str = this.priceSummaryStackedFooterAncillaryCount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.priceSummaryStackedFooterPrice;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSummaryStackedFooterAncillaryModel(priceSummaryStackedFooterAncillaryCount=" + this.priceSummaryStackedFooterAncillaryCount + ", priceSummaryStackedFooterPrice=" + this.priceSummaryStackedFooterPrice + ")";
    }
}
