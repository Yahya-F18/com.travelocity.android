package bp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x10.SearchFormPriceInsightsQuery;

/* compiled from: MonthlyPriceInsights.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbp2/f;", "", "", "gaiaId", "Lx10/c$c;", "monthlyPrices", "", "isLoading", "<init>", "(Ljava/lang/String;Lx10/c$c;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getGaiaId", "b", "Lx10/c$c;", "()Lx10/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bp2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MonthlyPriceInsights {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String gaiaId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SearchFormPriceInsightsQuery.Data monthlyPrices;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isLoading;

    public MonthlyPriceInsights() {
        this(null, null, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final SearchFormPriceInsightsQuery.Data getMonthlyPrices() {
        return this.monthlyPrices;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthlyPriceInsights)) {
            return false;
        }
        MonthlyPriceInsights monthlyPriceInsights = (MonthlyPriceInsights) other;
        return Intrinsics.m123810e(this.gaiaId, monthlyPriceInsights.gaiaId) && Intrinsics.m123810e(this.monthlyPrices, monthlyPriceInsights.monthlyPrices) && this.isLoading == monthlyPriceInsights.isLoading;
    }

    public int hashCode() {
        String str = this.gaiaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SearchFormPriceInsightsQuery.Data cVar = this.monthlyPrices;
        return ((iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLoading);
    }

    @NotNull
    public String toString() {
        return "MonthlyPriceInsights(gaiaId=" + this.gaiaId + ", monthlyPrices=" + this.monthlyPrices + ", isLoading=" + this.isLoading + ")";
    }

    public MonthlyPriceInsights(String str, SearchFormPriceInsightsQuery.Data cVar, boolean z14) {
        this.gaiaId = str;
        this.monthlyPrices = cVar;
        this.isLoading = z14;
    }

    public /* synthetic */ MonthlyPriceInsights(String str, SearchFormPriceInsightsQuery.Data cVar, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : cVar, (i14 & 4) != 0 ? false : z14);
    }
}
