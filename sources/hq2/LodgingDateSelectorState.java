package hq2;

import bp2.FlexibleDatesIncludeWeekendExtData;
import bp2.MonthlyPriceInsights;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cp2.EnumC20426g;
import j10.EgdsSearchFormDatePickerField;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z10.EGUisMicroMessageFragment;

/* compiled from: LodgingDateSelectorState.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b%\b\u0081\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u009a\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b7\u00109\u001a\u0004\b+\u0010:R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b4\u0010=R\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b;\u0010\u001dR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b/\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b-\u0010A\u001a\u0004\b0\u0010B¨\u0006C"}, m122960d2 = {"Lhq2/a;", "", "Lj10/f0;", "datePickerField", "Lcp2/g;", "flexibleDatesMode", "", "showFlexibleDates", "showFlexibleCalendarDates", "showErrorMessage", "", "errorMessage", "showMonthlyPriceInsights", "Lbp2/f;", "monthlyPriceInsights", "Lz10/l;", "adaptExSuccessEventDatePrefill", "Lbp2/e;", "flexibleDatesIncludeWeekendExtData", "pageName", "Lhq2/v;", "softPackagesState", "Lke/l;", "datePrefillAnalytics", "<init>", "(Lj10/f0;Lcp2/g;ZZZLjava/lang/String;ZLbp2/f;Lz10/l;Lbp2/e;Ljava/lang/String;Lhq2/v;Lke/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj10/f0;Lcp2/g;ZZZLjava/lang/String;ZLbp2/f;Lz10/l;Lbp2/e;Ljava/lang/String;Lhq2/v;Lke/l;)Lhq2/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lj10/f0;", "d", "()Lj10/f0;", "b", "Lcp2/g;", "h", "()Lcp2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "m", "()Z", "l", "e", "k", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "n", "Lbp2/f;", "i", "()Lbp2/f;", "Lz10/l;", "()Lz10/l;", "j", "Lbp2/e;", "()Lbp2/e;", "Lhq2/v;", "getSoftPackagesState", "()Lhq2/v;", "Lke/l;", "()Lke/l;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingDateSelectorState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePickerField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC20426g flexibleDatesMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showFlexibleDates;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showFlexibleCalendarDates;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showErrorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean showMonthlyPriceInsights;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MonthlyPriceInsights monthlyPriceInsights;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EGUisMicroMessageFragment adaptExSuccessEventDatePrefill;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final SoftPackagesState softPackagesState;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics datePrefillAnalytics;

    public LodgingDateSelectorState() {
        this(null, null, false, false, false, null, false, null, null, null, null, null, null, 8191, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingDateSelectorState m96938b(LodgingDateSelectorState lodgingDateSelectorState, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EnumC20426g enumC20426g, boolean z14, boolean z15, boolean z16, String str, boolean z17, MonthlyPriceInsights monthlyPriceInsights, EGUisMicroMessageFragment eGUisMicroMessageFragment, FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData, String str2, SoftPackagesState softPackagesState, ClientSideAnalytics clientSideAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            egdsSearchFormDatePickerField = lodgingDateSelectorState.datePickerField;
        }
        return lodgingDateSelectorState.m96939a(egdsSearchFormDatePickerField, (i14 & 2) != 0 ? lodgingDateSelectorState.flexibleDatesMode : enumC20426g, (i14 & 4) != 0 ? lodgingDateSelectorState.showFlexibleDates : z14, (i14 & 8) != 0 ? lodgingDateSelectorState.showFlexibleCalendarDates : z15, (i14 & 16) != 0 ? lodgingDateSelectorState.showErrorMessage : z16, (i14 & 32) != 0 ? lodgingDateSelectorState.errorMessage : str, (i14 & 64) != 0 ? lodgingDateSelectorState.showMonthlyPriceInsights : z17, (i14 & 128) != 0 ? lodgingDateSelectorState.monthlyPriceInsights : monthlyPriceInsights, (i14 & 256) != 0 ? lodgingDateSelectorState.adaptExSuccessEventDatePrefill : eGUisMicroMessageFragment, (i14 & 512) != 0 ? lodgingDateSelectorState.flexibleDatesIncludeWeekendExtData : flexibleDatesIncludeWeekendExtData, (i14 & 1024) != 0 ? lodgingDateSelectorState.pageName : str2, (i14 & 2048) != 0 ? lodgingDateSelectorState.softPackagesState : softPackagesState, (i14 & 4096) != 0 ? lodgingDateSelectorState.datePrefillAnalytics : clientSideAnalytics);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingDateSelectorState m96939a(EgdsSearchFormDatePickerField datePickerField, @NotNull EnumC20426g flexibleDatesMode, boolean showFlexibleDates, boolean showFlexibleCalendarDates, boolean showErrorMessage, @NotNull String errorMessage, boolean showMonthlyPriceInsights, MonthlyPriceInsights monthlyPriceInsights, EGUisMicroMessageFragment adaptExSuccessEventDatePrefill, @NotNull FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData, @NotNull String pageName, @NotNull SoftPackagesState softPackagesState, ClientSideAnalytics datePrefillAnalytics) {
        Intrinsics.checkNotNullParameter(flexibleDatesMode, "flexibleDatesMode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(flexibleDatesIncludeWeekendExtData, "flexibleDatesIncludeWeekendExtData");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(softPackagesState, "softPackagesState");
        return new LodgingDateSelectorState(datePickerField, flexibleDatesMode, showFlexibleDates, showFlexibleCalendarDates, showErrorMessage, errorMessage, showMonthlyPriceInsights, monthlyPriceInsights, adaptExSuccessEventDatePrefill, flexibleDatesIncludeWeekendExtData, pageName, softPackagesState, datePrefillAnalytics);
    }

    /* renamed from: c, reason: from getter */
    public final EGUisMicroMessageFragment getAdaptExSuccessEventDatePrefill() {
        return this.adaptExSuccessEventDatePrefill;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsSearchFormDatePickerField getDatePickerField() {
        return this.datePickerField;
    }

    /* renamed from: e, reason: from getter */
    public final ClientSideAnalytics getDatePrefillAnalytics() {
        return this.datePrefillAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingDateSelectorState)) {
            return false;
        }
        LodgingDateSelectorState lodgingDateSelectorState = (LodgingDateSelectorState) other;
        return Intrinsics.m123810e(this.datePickerField, lodgingDateSelectorState.datePickerField) && this.flexibleDatesMode == lodgingDateSelectorState.flexibleDatesMode && this.showFlexibleDates == lodgingDateSelectorState.showFlexibleDates && this.showFlexibleCalendarDates == lodgingDateSelectorState.showFlexibleCalendarDates && this.showErrorMessage == lodgingDateSelectorState.showErrorMessage && Intrinsics.m123810e(this.errorMessage, lodgingDateSelectorState.errorMessage) && this.showMonthlyPriceInsights == lodgingDateSelectorState.showMonthlyPriceInsights && Intrinsics.m123810e(this.monthlyPriceInsights, lodgingDateSelectorState.monthlyPriceInsights) && Intrinsics.m123810e(this.adaptExSuccessEventDatePrefill, lodgingDateSelectorState.adaptExSuccessEventDatePrefill) && Intrinsics.m123810e(this.flexibleDatesIncludeWeekendExtData, lodgingDateSelectorState.flexibleDatesIncludeWeekendExtData) && Intrinsics.m123810e(this.pageName, lodgingDateSelectorState.pageName) && Intrinsics.m123810e(this.softPackagesState, lodgingDateSelectorState.softPackagesState) && Intrinsics.m123810e(this.datePrefillAnalytics, lodgingDateSelectorState.datePrefillAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final FlexibleDatesIncludeWeekendExtData getFlexibleDatesIncludeWeekendExtData() {
        return this.flexibleDatesIncludeWeekendExtData;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final EnumC20426g getFlexibleDatesMode() {
        return this.flexibleDatesMode;
    }

    public int hashCode() {
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePickerField;
        int iHashCode = (((((((((((((egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode()) * 31) + this.flexibleDatesMode.hashCode()) * 31) + Boolean.hashCode(this.showFlexibleDates)) * 31) + Boolean.hashCode(this.showFlexibleCalendarDates)) * 31) + Boolean.hashCode(this.showErrorMessage)) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.showMonthlyPriceInsights)) * 31;
        MonthlyPriceInsights monthlyPriceInsights = this.monthlyPriceInsights;
        int iHashCode2 = (iHashCode + (monthlyPriceInsights == null ? 0 : monthlyPriceInsights.hashCode())) * 31;
        EGUisMicroMessageFragment eGUisMicroMessageFragment = this.adaptExSuccessEventDatePrefill;
        int iHashCode3 = (((((((iHashCode2 + (eGUisMicroMessageFragment == null ? 0 : eGUisMicroMessageFragment.hashCode())) * 31) + this.flexibleDatesIncludeWeekendExtData.hashCode()) * 31) + this.pageName.hashCode()) * 31) + this.softPackagesState.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.datePrefillAnalytics;
        return iHashCode3 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final MonthlyPriceInsights getMonthlyPriceInsights() {
        return this.monthlyPriceInsights;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getShowFlexibleCalendarDates() {
        return this.showFlexibleCalendarDates;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getShowFlexibleDates() {
        return this.showFlexibleDates;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getShowMonthlyPriceInsights() {
        return this.showMonthlyPriceInsights;
    }

    @NotNull
    public String toString() {
        return "LodgingDateSelectorState(datePickerField=" + this.datePickerField + ", flexibleDatesMode=" + this.flexibleDatesMode + ", showFlexibleDates=" + this.showFlexibleDates + ", showFlexibleCalendarDates=" + this.showFlexibleCalendarDates + ", showErrorMessage=" + this.showErrorMessage + ", errorMessage=" + this.errorMessage + ", showMonthlyPriceInsights=" + this.showMonthlyPriceInsights + ", monthlyPriceInsights=" + this.monthlyPriceInsights + ", adaptExSuccessEventDatePrefill=" + this.adaptExSuccessEventDatePrefill + ", flexibleDatesIncludeWeekendExtData=" + this.flexibleDatesIncludeWeekendExtData + ", pageName=" + this.pageName + ", softPackagesState=" + this.softPackagesState + ", datePrefillAnalytics=" + this.datePrefillAnalytics + ")";
    }

    public LodgingDateSelectorState(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, @NotNull EnumC20426g flexibleDatesMode, boolean z14, boolean z15, boolean z16, @NotNull String errorMessage, boolean z17, MonthlyPriceInsights monthlyPriceInsights, EGUisMicroMessageFragment eGUisMicroMessageFragment, @NotNull FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData, @NotNull String pageName, @NotNull SoftPackagesState softPackagesState, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(flexibleDatesMode, "flexibleDatesMode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(flexibleDatesIncludeWeekendExtData, "flexibleDatesIncludeWeekendExtData");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(softPackagesState, "softPackagesState");
        this.datePickerField = egdsSearchFormDatePickerField;
        this.flexibleDatesMode = flexibleDatesMode;
        this.showFlexibleDates = z14;
        this.showFlexibleCalendarDates = z15;
        this.showErrorMessage = z16;
        this.errorMessage = errorMessage;
        this.showMonthlyPriceInsights = z17;
        this.monthlyPriceInsights = monthlyPriceInsights;
        this.adaptExSuccessEventDatePrefill = eGUisMicroMessageFragment;
        this.flexibleDatesIncludeWeekendExtData = flexibleDatesIncludeWeekendExtData;
        this.pageName = pageName;
        this.softPackagesState = softPackagesState;
        this.datePrefillAnalytics = clientSideAnalytics;
    }

    public /* synthetic */ LodgingDateSelectorState(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EnumC20426g enumC20426g, boolean z14, boolean z15, boolean z16, String str, boolean z17, MonthlyPriceInsights monthlyPriceInsights, EGUisMicroMessageFragment eGUisMicroMessageFragment, FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData, String str2, SoftPackagesState softPackagesState, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSearchFormDatePickerField, (i14 & 2) != 0 ? EnumC20426g.f70186d : enumC20426g, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? false : z16, (i14 & 32) != 0 ? "" : str, (i14 & 64) == 0 ? z17 : false, (i14 & 128) != 0 ? null : monthlyPriceInsights, (i14 & 256) != 0 ? null : eGUisMicroMessageFragment, (i14 & 512) != 0 ? new FlexibleDatesIncludeWeekendExtData(null, null, false, 7, null) : flexibleDatesIncludeWeekendExtData, (i14 & 1024) == 0 ? str2 : "", (i14 & 2048) != 0 ? new SoftPackagesState(null, null, null, null, null, null, null, 127, null) : softPackagesState, (i14 & 4096) != 0 ? null : clientSideAnalytics);
    }
}
