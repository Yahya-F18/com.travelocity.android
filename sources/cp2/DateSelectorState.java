package cp2;

import bp2.MonthlyPriceInsights;
import cc3.EnumC7844b;
import cf3.C8145a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import ec3.Selection;
import h10.EGDSDatePickerFlexibilityContentFragment;
import j10.EGDSOpenDatePickerActionFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorState.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b$\b\u0081\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0080\u0001\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b,\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010 R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\b3\u00107R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b*\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b&\u0010?\u001a\u0004\b0\u0010@R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b;\u0010CR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b=\u0010D\u001a\u0004\bA\u0010E¨\u0006F"}, m122960d2 = {"Lcp2/e;", "", "Lj10/q$b;", "initialDatePicker", "Lcp2/d;", "features", "Lh10/e;", "dateSelectorFlexibility", "Lcf3/a;", "bottomSheetState", "", "selectedTabIndex", "Lec3/c;", "dateSelection", "Lcc3/b;", "selectionMode", "Lbp2/f;", "monthlyPriceInsights", "Lcp2/b;", "calendarFlexDateState", "Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "flexibleDatesContentState", "Lcp2/h;", "legalTextState", "<init>", "(Lj10/q$b;Lcp2/d;Lh10/e;Lcf3/a;ILec3/c;Lcc3/b;Lbp2/f;Lcp2/b;Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lcp2/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj10/q$b;Lcp2/d;Lh10/e;Lcf3/a;ILec3/c;Lcc3/b;Lbp2/f;Lcp2/b;Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lcp2/h;)Lcp2/e;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lj10/q$b;", "i", "()Lj10/q$b;", "b", "Lcp2/d;", "g", "()Lcp2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lh10/e;", PhoneLaunchActivity.TAG, "()Lh10/e;", "d", "Lcf3/a;", "()Lcf3/a;", "e", "I", "l", "Lec3/c;", "()Lec3/c;", "Lcc3/b;", "m", "()Lcc3/b;", "h", "Lbp2/f;", "k", "()Lbp2/f;", "Lcp2/b;", "()Lcp2/b;", "j", "Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "Lcp2/h;", "()Lcp2/h;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DateSelectorState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSOpenDatePickerActionFragment.DatePicker initialDatePicker;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateSelectorFeatures features;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSDatePickerFlexibilityContentFragment dateSelectorFlexibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final C8145a bottomSheetState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int selectedTabIndex;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Selection dateSelection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC7844b selectionMode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final MonthlyPriceInsights monthlyPriceInsights;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final CalendarFlexDateState calendarFlexDateState;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlexibleDatesContentState flexibleDatesContentState;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final LegalTextState legalTextState;

    public DateSelectorState(@NotNull EGDSOpenDatePickerActionFragment.DatePicker initialDatePicker, @NotNull DateSelectorFeatures features, EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment, @NotNull C8145a bottomSheetState, int i14, @NotNull Selection dateSelection, @NotNull EnumC7844b selectionMode, @NotNull MonthlyPriceInsights monthlyPriceInsights, @NotNull CalendarFlexDateState calendarFlexDateState, @NotNull FlexibleDatesContentState flexibleDatesContentState, @NotNull LegalTextState legalTextState) {
        Intrinsics.checkNotNullParameter(initialDatePicker, "initialDatePicker");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(dateSelection, "dateSelection");
        Intrinsics.checkNotNullParameter(selectionMode, "selectionMode");
        Intrinsics.checkNotNullParameter(monthlyPriceInsights, "monthlyPriceInsights");
        Intrinsics.checkNotNullParameter(calendarFlexDateState, "calendarFlexDateState");
        Intrinsics.checkNotNullParameter(flexibleDatesContentState, "flexibleDatesContentState");
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        this.initialDatePicker = initialDatePicker;
        this.features = features;
        this.dateSelectorFlexibility = eGDSDatePickerFlexibilityContentFragment;
        this.bottomSheetState = bottomSheetState;
        this.selectedTabIndex = i14;
        this.dateSelection = dateSelection;
        this.selectionMode = selectionMode;
        this.monthlyPriceInsights = monthlyPriceInsights;
        this.calendarFlexDateState = calendarFlexDateState;
        this.flexibleDatesContentState = flexibleDatesContentState;
        this.legalTextState = legalTextState;
    }

    /* renamed from: b */
    public static /* synthetic */ DateSelectorState m59370b(DateSelectorState dateSelectorState, EGDSOpenDatePickerActionFragment.DatePicker datePicker, DateSelectorFeatures dateSelectorFeatures, EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment, C8145a c8145a, int i14, Selection selection, EnumC7844b enumC7844b, MonthlyPriceInsights monthlyPriceInsights, CalendarFlexDateState calendarFlexDateState, FlexibleDatesContentState flexibleDatesContentState, LegalTextState legalTextState, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            datePicker = dateSelectorState.initialDatePicker;
        }
        if ((i15 & 2) != 0) {
            dateSelectorFeatures = dateSelectorState.features;
        }
        if ((i15 & 4) != 0) {
            eGDSDatePickerFlexibilityContentFragment = dateSelectorState.dateSelectorFlexibility;
        }
        if ((i15 & 8) != 0) {
            c8145a = dateSelectorState.bottomSheetState;
        }
        if ((i15 & 16) != 0) {
            i14 = dateSelectorState.selectedTabIndex;
        }
        if ((i15 & 32) != 0) {
            selection = dateSelectorState.dateSelection;
        }
        if ((i15 & 64) != 0) {
            enumC7844b = dateSelectorState.selectionMode;
        }
        if ((i15 & 128) != 0) {
            monthlyPriceInsights = dateSelectorState.monthlyPriceInsights;
        }
        if ((i15 & 256) != 0) {
            calendarFlexDateState = dateSelectorState.calendarFlexDateState;
        }
        if ((i15 & 512) != 0) {
            flexibleDatesContentState = dateSelectorState.flexibleDatesContentState;
        }
        if ((i15 & 1024) != 0) {
            legalTextState = dateSelectorState.legalTextState;
        }
        FlexibleDatesContentState flexibleDatesContentState2 = flexibleDatesContentState;
        LegalTextState legalTextState2 = legalTextState;
        MonthlyPriceInsights monthlyPriceInsights2 = monthlyPriceInsights;
        CalendarFlexDateState calendarFlexDateState2 = calendarFlexDateState;
        Selection selection2 = selection;
        EnumC7844b enumC7844b2 = enumC7844b;
        int i16 = i14;
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment2 = eGDSDatePickerFlexibilityContentFragment;
        return dateSelectorState.m59371a(datePicker, dateSelectorFeatures, eGDSDatePickerFlexibilityContentFragment2, c8145a, i16, selection2, enumC7844b2, monthlyPriceInsights2, calendarFlexDateState2, flexibleDatesContentState2, legalTextState2);
    }

    @NotNull
    /* renamed from: a */
    public final DateSelectorState m59371a(@NotNull EGDSOpenDatePickerActionFragment.DatePicker initialDatePicker, @NotNull DateSelectorFeatures features, EGDSDatePickerFlexibilityContentFragment dateSelectorFlexibility, @NotNull C8145a bottomSheetState, int selectedTabIndex, @NotNull Selection dateSelection, @NotNull EnumC7844b selectionMode, @NotNull MonthlyPriceInsights monthlyPriceInsights, @NotNull CalendarFlexDateState calendarFlexDateState, @NotNull FlexibleDatesContentState flexibleDatesContentState, @NotNull LegalTextState legalTextState) {
        Intrinsics.checkNotNullParameter(initialDatePicker, "initialDatePicker");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(dateSelection, "dateSelection");
        Intrinsics.checkNotNullParameter(selectionMode, "selectionMode");
        Intrinsics.checkNotNullParameter(monthlyPriceInsights, "monthlyPriceInsights");
        Intrinsics.checkNotNullParameter(calendarFlexDateState, "calendarFlexDateState");
        Intrinsics.checkNotNullParameter(flexibleDatesContentState, "flexibleDatesContentState");
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        return new DateSelectorState(initialDatePicker, features, dateSelectorFlexibility, bottomSheetState, selectedTabIndex, dateSelection, selectionMode, monthlyPriceInsights, calendarFlexDateState, flexibleDatesContentState, legalTextState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final C8145a getBottomSheetState() {
        return this.bottomSheetState;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CalendarFlexDateState getCalendarFlexDateState() {
        return this.calendarFlexDateState;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Selection getDateSelection() {
        return this.dateSelection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSelectorState)) {
            return false;
        }
        DateSelectorState dateSelectorState = (DateSelectorState) other;
        return Intrinsics.m123810e(this.initialDatePicker, dateSelectorState.initialDatePicker) && Intrinsics.m123810e(this.features, dateSelectorState.features) && Intrinsics.m123810e(this.dateSelectorFlexibility, dateSelectorState.dateSelectorFlexibility) && Intrinsics.m123810e(this.bottomSheetState, dateSelectorState.bottomSheetState) && this.selectedTabIndex == dateSelectorState.selectedTabIndex && Intrinsics.m123810e(this.dateSelection, dateSelectorState.dateSelection) && this.selectionMode == dateSelectorState.selectionMode && Intrinsics.m123810e(this.monthlyPriceInsights, dateSelectorState.monthlyPriceInsights) && Intrinsics.m123810e(this.calendarFlexDateState, dateSelectorState.calendarFlexDateState) && Intrinsics.m123810e(this.flexibleDatesContentState, dateSelectorState.flexibleDatesContentState) && Intrinsics.m123810e(this.legalTextState, dateSelectorState.legalTextState);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSDatePickerFlexibilityContentFragment getDateSelectorFlexibility() {
        return this.dateSelectorFlexibility;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DateSelectorFeatures getFeatures() {
        return this.features;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final FlexibleDatesContentState getFlexibleDatesContentState() {
        return this.flexibleDatesContentState;
    }

    public int hashCode() {
        int iHashCode = ((this.initialDatePicker.hashCode() * 31) + this.features.hashCode()) * 31;
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment = this.dateSelectorFlexibility;
        return ((((((((((((((((iHashCode + (eGDSDatePickerFlexibilityContentFragment == null ? 0 : eGDSDatePickerFlexibilityContentFragment.hashCode())) * 31) + this.bottomSheetState.hashCode()) * 31) + Integer.hashCode(this.selectedTabIndex)) * 31) + this.dateSelection.hashCode()) * 31) + this.selectionMode.hashCode()) * 31) + this.monthlyPriceInsights.hashCode()) * 31) + this.calendarFlexDateState.hashCode()) * 31) + this.flexibleDatesContentState.hashCode()) * 31) + this.legalTextState.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final EGDSOpenDatePickerActionFragment.DatePicker getInitialDatePicker() {
        return this.initialDatePicker;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final LegalTextState getLegalTextState() {
        return this.legalTextState;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final MonthlyPriceInsights getMonthlyPriceInsights() {
        return this.monthlyPriceInsights;
    }

    /* renamed from: l, reason: from getter */
    public final int getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final EnumC7844b getSelectionMode() {
        return this.selectionMode;
    }

    @NotNull
    public String toString() {
        return "DateSelectorState(initialDatePicker=" + this.initialDatePicker + ", features=" + this.features + ", dateSelectorFlexibility=" + this.dateSelectorFlexibility + ", bottomSheetState=" + this.bottomSheetState + ", selectedTabIndex=" + this.selectedTabIndex + ", dateSelection=" + this.dateSelection + ", selectionMode=" + this.selectionMode + ", monthlyPriceInsights=" + this.monthlyPriceInsights + ", calendarFlexDateState=" + this.calendarFlexDateState + ", flexibleDatesContentState=" + this.flexibleDatesContentState + ", legalTextState=" + this.legalTextState + ")";
    }

    public /* synthetic */ DateSelectorState(EGDSOpenDatePickerActionFragment.DatePicker datePicker, DateSelectorFeatures dateSelectorFeatures, EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment, C8145a c8145a, int i14, Selection selection, EnumC7844b enumC7844b, MonthlyPriceInsights monthlyPriceInsights, CalendarFlexDateState calendarFlexDateState, FlexibleDatesContentState flexibleDatesContentState, LegalTextState legalTextState, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(datePicker, dateSelectorFeatures, (i15 & 4) != 0 ? null : eGDSDatePickerFlexibilityContentFragment, (i15 & 8) != 0 ? new C8145a(true) : c8145a, (i15 & 16) != 0 ? 0 : i14, (i15 & 32) != 0 ? new Selection(null, false, 3, null) : selection, (i15 & 64) != 0 ? EnumC7844b.f40264f : enumC7844b, (i15 & 128) != 0 ? new MonthlyPriceInsights(null, null, false, 7, null) : monthlyPriceInsights, (i15 & 256) != 0 ? new CalendarFlexDateState(0, null, 3, null) : calendarFlexDateState, (i15 & 512) != 0 ? new FlexibleDatesContentState(null, null, null, null, null, false, 63, null) : flexibleDatesContentState, (i15 & 1024) != 0 ? new LegalTextState(false, false, null, null, null, null, null, 127, null) : legalTextState);
    }
}
