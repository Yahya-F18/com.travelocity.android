package bp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cp2.EnumC20426g;
import hq2.SoftPackagesState;
import j10.EGDSOpenDatePickerActionFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorInternalData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lbp2/d;", "", "Lj10/q$b;", "datePicker", "Lcp2/g;", "modeSelected", "Lbp2/e;", "flexibleDatesIncludeWeekendExtData", "Lhq2/v;", "softPackagesState", "<init>", "(Lj10/q$b;Lcp2/g;Lbp2/e;Lhq2/v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj10/q$b;", "()Lj10/q$b;", "b", "Lcp2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcp2/g;", "Lbp2/e;", "()Lbp2/e;", "d", "Lhq2/v;", "()Lhq2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bp2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DateSelectorInternalData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSOpenDatePickerActionFragment.DatePicker datePicker;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC20426g modeSelected;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SoftPackagesState softPackagesState;

    public DateSelectorInternalData(@NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker, @NotNull EnumC20426g modeSelected, @NotNull FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData, @NotNull SoftPackagesState softPackagesState) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        Intrinsics.checkNotNullParameter(modeSelected, "modeSelected");
        Intrinsics.checkNotNullParameter(flexibleDatesIncludeWeekendExtData, "flexibleDatesIncludeWeekendExtData");
        Intrinsics.checkNotNullParameter(softPackagesState, "softPackagesState");
        this.datePicker = datePicker;
        this.modeSelected = modeSelected;
        this.flexibleDatesIncludeWeekendExtData = flexibleDatesIncludeWeekendExtData;
        this.softPackagesState = softPackagesState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSOpenDatePickerActionFragment.DatePicker getDatePicker() {
        return this.datePicker;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlexibleDatesIncludeWeekendExtData getFlexibleDatesIncludeWeekendExtData() {
        return this.flexibleDatesIncludeWeekendExtData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC20426g getModeSelected() {
        return this.modeSelected;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SoftPackagesState getSoftPackagesState() {
        return this.softPackagesState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSelectorInternalData)) {
            return false;
        }
        DateSelectorInternalData dateSelectorInternalData = (DateSelectorInternalData) other;
        return Intrinsics.m123810e(this.datePicker, dateSelectorInternalData.datePicker) && this.modeSelected == dateSelectorInternalData.modeSelected && Intrinsics.m123810e(this.flexibleDatesIncludeWeekendExtData, dateSelectorInternalData.flexibleDatesIncludeWeekendExtData) && Intrinsics.m123810e(this.softPackagesState, dateSelectorInternalData.softPackagesState);
    }

    public int hashCode() {
        return (((((this.datePicker.hashCode() * 31) + this.modeSelected.hashCode()) * 31) + this.flexibleDatesIncludeWeekendExtData.hashCode()) * 31) + this.softPackagesState.hashCode();
    }

    @NotNull
    public String toString() {
        return "DateSelectorInternalData(datePicker=" + this.datePicker + ", modeSelected=" + this.modeSelected + ", flexibleDatesIncludeWeekendExtData=" + this.flexibleDatesIncludeWeekendExtData + ", softPackagesState=" + this.softPackagesState + ")";
    }
}
