package bp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatePickerPricingInsightsData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lbp2/b;", "", "Lbp2/f;", "monthlyPriceInsights", "", "pageName", "<init>", "(Lbp2/f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbp2/f;", "()Lbp2/f;", "b", "Ljava/lang/String;", "getPageName", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bp2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DatePickerPricingInsightsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final MonthlyPriceInsights monthlyPriceInsights;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* JADX WARN: Multi-variable type inference failed */
    public DatePickerPricingInsightsData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final MonthlyPriceInsights getMonthlyPriceInsights() {
        return this.monthlyPriceInsights;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatePickerPricingInsightsData)) {
            return false;
        }
        DatePickerPricingInsightsData datePickerPricingInsightsData = (DatePickerPricingInsightsData) other;
        return Intrinsics.m123810e(this.monthlyPriceInsights, datePickerPricingInsightsData.monthlyPriceInsights) && Intrinsics.m123810e(this.pageName, datePickerPricingInsightsData.pageName);
    }

    public int hashCode() {
        return (this.monthlyPriceInsights.hashCode() * 31) + this.pageName.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatePickerPricingInsightsData(monthlyPriceInsights=" + this.monthlyPriceInsights + ", pageName=" + this.pageName + ")";
    }

    public DatePickerPricingInsightsData(@NotNull MonthlyPriceInsights monthlyPriceInsights, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(monthlyPriceInsights, "monthlyPriceInsights");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.monthlyPriceInsights = monthlyPriceInsights;
        this.pageName = pageName;
    }

    public /* synthetic */ DatePickerPricingInsightsData(MonthlyPriceInsights c6837f, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new MonthlyPriceInsights(null, null, false, 7, null) : c6837f, (i14 & 2) != 0 ? "" : str);
    }
}
