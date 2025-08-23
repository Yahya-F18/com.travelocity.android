package ax1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;
import yw1.DealSection;

/* compiled from: DealsListingData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u0019\u0010\"R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m122960d2 = {"Lax1/r;", "", "Lax1/q;", "dealsHeader", "", "Lax1/h;", "dealsFilters", "Lyw1/f;", "dealSection", "Lyw1/d;", "currentDealCriteriaInput", "Lkotlin/Pair;", "", "displayAnalytics", "<init>", "(Lax1/q;Ljava/util/List;Ljava/util/List;Lyw1/d;Lkotlin/Pair;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lax1/q;", "d", "()Lax1/q;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lyw1/d;", "()Lyw1/d;", "e", "Lkotlin/Pair;", "()Lkotlin/Pair;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.r, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsListingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsHeaderData dealsHeader;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC5659h> dealsFilters;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DealSection> dealSection;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DealDiscoveryResultInput currentDealCriteriaInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Pair<String, String> displayAnalytics;

    /* JADX WARN: Multi-variable type inference failed */
    public DealsListingData(@NotNull DealsHeaderData dealsHeader, @NotNull List<? extends AbstractC5659h> dealsFilters, @NotNull List<DealSection> dealSection, DealDiscoveryResultInput dealDiscoveryResultInput, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(dealsHeader, "dealsHeader");
        Intrinsics.checkNotNullParameter(dealsFilters, "dealsFilters");
        Intrinsics.checkNotNullParameter(dealSection, "dealSection");
        this.dealsHeader = dealsHeader;
        this.dealsFilters = dealsFilters;
        this.dealSection = dealSection;
        this.currentDealCriteriaInput = dealDiscoveryResultInput;
        this.displayAnalytics = pair;
    }

    /* renamed from: a, reason: from getter */
    public final DealDiscoveryResultInput getCurrentDealCriteriaInput() {
        return this.currentDealCriteriaInput;
    }

    @NotNull
    /* renamed from: b */
    public final List<DealSection> m25882b() {
        return this.dealSection;
    }

    @NotNull
    /* renamed from: c */
    public final List<AbstractC5659h> m25883c() {
        return this.dealsFilters;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DealsHeaderData getDealsHeader() {
        return this.dealsHeader;
    }

    /* renamed from: e */
    public final Pair<String, String> m25885e() {
        return this.displayAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsListingData)) {
            return false;
        }
        DealsListingData dealsListingData = (DealsListingData) other;
        return Intrinsics.m123810e(this.dealsHeader, dealsListingData.dealsHeader) && Intrinsics.m123810e(this.dealsFilters, dealsListingData.dealsFilters) && Intrinsics.m123810e(this.dealSection, dealsListingData.dealSection) && Intrinsics.m123810e(this.currentDealCriteriaInput, dealsListingData.currentDealCriteriaInput) && Intrinsics.m123810e(this.displayAnalytics, dealsListingData.displayAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((((this.dealsHeader.hashCode() * 31) + this.dealsFilters.hashCode()) * 31) + this.dealSection.hashCode()) * 31;
        DealDiscoveryResultInput dealDiscoveryResultInput = this.currentDealCriteriaInput;
        int iHashCode2 = (iHashCode + (dealDiscoveryResultInput == null ? 0 : dealDiscoveryResultInput.hashCode())) * 31;
        Pair<String, String> pair = this.displayAnalytics;
        return iHashCode2 + (pair != null ? pair.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DealsListingData(dealsHeader=" + this.dealsHeader + ", dealsFilters=" + this.dealsFilters + ", dealSection=" + this.dealSection + ", currentDealCriteriaInput=" + this.currentDealCriteriaInput + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
