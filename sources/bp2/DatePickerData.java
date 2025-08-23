package bp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EGDSOpenDatePickerActionFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatePickerData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lbp2/a;", "", "Lj10/q$b;", "picker", "Lbp2/e;", "flexibleDatesIncludeWeekendExtData", "Lbp2/b;", "pricingInsightsData", "<init>", "(Lj10/q$b;Lbp2/e;Lbp2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj10/q$b;", "b", "()Lj10/q$b;", "Lbp2/e;", "()Lbp2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbp2/b;", "()Lbp2/b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bp2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DatePickerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EGDSOpenDatePickerActionFragment.DatePicker picker;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DatePickerPricingInsightsData pricingInsightsData;

    public DatePickerData() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlexibleDatesIncludeWeekendExtData getFlexibleDatesIncludeWeekendExtData() {
        return this.flexibleDatesIncludeWeekendExtData;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSOpenDatePickerActionFragment.DatePicker getPicker() {
        return this.picker;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DatePickerPricingInsightsData getPricingInsightsData() {
        return this.pricingInsightsData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatePickerData)) {
            return false;
        }
        DatePickerData datePickerData = (DatePickerData) other;
        return Intrinsics.m123810e(this.picker, datePickerData.picker) && Intrinsics.m123810e(this.flexibleDatesIncludeWeekendExtData, datePickerData.flexibleDatesIncludeWeekendExtData) && Intrinsics.m123810e(this.pricingInsightsData, datePickerData.pricingInsightsData);
    }

    public int hashCode() {
        EGDSOpenDatePickerActionFragment.DatePicker datePicker = this.picker;
        return ((((datePicker == null ? 0 : datePicker.hashCode()) * 31) + this.flexibleDatesIncludeWeekendExtData.hashCode()) * 31) + this.pricingInsightsData.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatePickerData(picker=" + this.picker + ", flexibleDatesIncludeWeekendExtData=" + this.flexibleDatesIncludeWeekendExtData + ", pricingInsightsData=" + this.pricingInsightsData + ")";
    }

    public DatePickerData(EGDSOpenDatePickerActionFragment.DatePicker datePicker, @NotNull FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData, @NotNull DatePickerPricingInsightsData pricingInsightsData) {
        Intrinsics.checkNotNullParameter(flexibleDatesIncludeWeekendExtData, "flexibleDatesIncludeWeekendExtData");
        Intrinsics.checkNotNullParameter(pricingInsightsData, "pricingInsightsData");
        this.picker = datePicker;
        this.flexibleDatesIncludeWeekendExtData = flexibleDatesIncludeWeekendExtData;
        this.pricingInsightsData = pricingInsightsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ DatePickerData(EGDSOpenDatePickerActionFragment.DatePicker datePicker, FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData, DatePickerPricingInsightsData datePickerPricingInsightsData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : datePicker, (i14 & 2) != 0 ? new FlexibleDatesIncludeWeekendExtData(null, null, false, 7, null) : flexibleDatesIncludeWeekendExtData, (i14 & 4) != 0 ? new DatePickerPricingInsightsData(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : datePickerPricingInsightsData);
    }
}
