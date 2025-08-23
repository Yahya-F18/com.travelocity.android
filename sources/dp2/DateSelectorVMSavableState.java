package dp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorVMSavableState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ldp2/a;", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "flexibleDatesContentState", "", "selectedCalendarFlexDateIndex", "selectedTabIndex", "", "showLegalTextPopover", "showLegalTextBottomSheet", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;IIZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "e", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dp2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DateSelectorVMSavableState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlexibleDatesContentState flexibleDatesContentState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int selectedCalendarFlexDateIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int selectedTabIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showLegalTextPopover;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showLegalTextBottomSheet;

    public DateSelectorVMSavableState(@NotNull FlexibleDatesContentState flexibleDatesContentState, int i14, int i15, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(flexibleDatesContentState, "flexibleDatesContentState");
        this.flexibleDatesContentState = flexibleDatesContentState;
        this.selectedCalendarFlexDateIndex = i14;
        this.selectedTabIndex = i15;
        this.showLegalTextPopover = z14;
        this.showLegalTextBottomSheet = z15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlexibleDatesContentState getFlexibleDatesContentState() {
        return this.flexibleDatesContentState;
    }

    /* renamed from: b, reason: from getter */
    public final int getSelectedCalendarFlexDateIndex() {
        return this.selectedCalendarFlexDateIndex;
    }

    /* renamed from: c, reason: from getter */
    public final int getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowLegalTextBottomSheet() {
        return this.showLegalTextBottomSheet;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowLegalTextPopover() {
        return this.showLegalTextPopover;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSelectorVMSavableState)) {
            return false;
        }
        DateSelectorVMSavableState dateSelectorVMSavableState = (DateSelectorVMSavableState) other;
        return Intrinsics.m123810e(this.flexibleDatesContentState, dateSelectorVMSavableState.flexibleDatesContentState) && this.selectedCalendarFlexDateIndex == dateSelectorVMSavableState.selectedCalendarFlexDateIndex && this.selectedTabIndex == dateSelectorVMSavableState.selectedTabIndex && this.showLegalTextPopover == dateSelectorVMSavableState.showLegalTextPopover && this.showLegalTextBottomSheet == dateSelectorVMSavableState.showLegalTextBottomSheet;
    }

    public int hashCode() {
        return (((((((this.flexibleDatesContentState.hashCode() * 31) + Integer.hashCode(this.selectedCalendarFlexDateIndex)) * 31) + Integer.hashCode(this.selectedTabIndex)) * 31) + Boolean.hashCode(this.showLegalTextPopover)) * 31) + Boolean.hashCode(this.showLegalTextBottomSheet);
    }

    @NotNull
    public String toString() {
        return "DateSelectorVMSavableState(flexibleDatesContentState=" + this.flexibleDatesContentState + ", selectedCalendarFlexDateIndex=" + this.selectedCalendarFlexDateIndex + ", selectedTabIndex=" + this.selectedTabIndex + ", showLegalTextPopover=" + this.showLegalTextPopover + ", showLegalTextBottomSheet=" + this.showLegalTextBottomSheet + ")";
    }
}
