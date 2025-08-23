package com.expedia.search.p141vo;

import com.expedia.bookings.analytics.PageData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.data.sdui.SDUIPageLoadTracking;
import com.expedia.bookings.data.sdui.search.SDUISearchFormButton;
import com.expedia.bookings.data.sdui.search.SDUISearchFormElement;
import com.expedia.bookings.data.sdui.search.SDUISearchFormErrorSummary;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormState.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003Ji\u0010-\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, m122960d2 = {"Lcom/expedia/search/vo/SearchFormState;", "", "elements", "", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "selectedDates", "Lkotlin/ranges/LongRange;", "selectedTravelers", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelerSelectorInputConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "submitButton", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;", "errorSummary", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormErrorSummary;", "tracking", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "<init>", "(Ljava/util/List;Lkotlin/ranges/LongRange;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;Lcom/expedia/bookings/data/sdui/search/SDUISearchFormErrorSummary;Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;Lcom/expedia/bookings/analytics/PageData;)V", "getElements", "()Ljava/util/List;", "getSelectedDates", "()Lkotlin/ranges/LongRange;", "getSelectedTravelers", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "getTravelerSelectorInputConfig", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getSubmitButton", "()Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;", "getErrorSummary", "()Lcom/expedia/bookings/data/sdui/search/SDUISearchFormErrorSummary;", "getTracking", "()Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "getPageData", "()Lcom/expedia/bookings/analytics/PageData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SearchFormState {
    public static final int $stable = 8;

    @NotNull
    private final List<SDUISearchFormElement> elements;
    private final SDUISearchFormErrorSummary errorSummary;
    private final PageData pageData;
    private final LongRange selectedDates;
    private final TravelerSelectionInfo selectedTravelers;

    @NotNull
    private final SDUISearchFormButton submitButton;
    private final SDUIPageLoadTracking tracking;

    @NotNull
    private final TravelerSelectorInputConfig travelerSelectorInputConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchFormState(@NotNull List<? extends SDUISearchFormElement> elements, LongRange longRange, TravelerSelectionInfo travelerSelectionInfo, @NotNull TravelerSelectorInputConfig travelerSelectorInputConfig, @NotNull SDUISearchFormButton submitButton, SDUISearchFormErrorSummary sDUISearchFormErrorSummary, SDUIPageLoadTracking sDUIPageLoadTracking, PageData pageData) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(travelerSelectorInputConfig, "travelerSelectorInputConfig");
        Intrinsics.checkNotNullParameter(submitButton, "submitButton");
        this.elements = elements;
        this.selectedDates = longRange;
        this.selectedTravelers = travelerSelectionInfo;
        this.travelerSelectorInputConfig = travelerSelectorInputConfig;
        this.submitButton = submitButton;
        this.errorSummary = sDUISearchFormErrorSummary;
        this.tracking = sDUIPageLoadTracking;
        this.pageData = pageData;
    }

    public static /* synthetic */ SearchFormState copy$default(SearchFormState searchFormState, List list, LongRange longRange, TravelerSelectionInfo travelerSelectionInfo, TravelerSelectorInputConfig travelerSelectorInputConfig, SDUISearchFormButton sDUISearchFormButton, SDUISearchFormErrorSummary sDUISearchFormErrorSummary, SDUIPageLoadTracking sDUIPageLoadTracking, PageData pageData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = searchFormState.elements;
        }
        if ((i14 & 2) != 0) {
            longRange = searchFormState.selectedDates;
        }
        if ((i14 & 4) != 0) {
            travelerSelectionInfo = searchFormState.selectedTravelers;
        }
        if ((i14 & 8) != 0) {
            travelerSelectorInputConfig = searchFormState.travelerSelectorInputConfig;
        }
        if ((i14 & 16) != 0) {
            sDUISearchFormButton = searchFormState.submitButton;
        }
        if ((i14 & 32) != 0) {
            sDUISearchFormErrorSummary = searchFormState.errorSummary;
        }
        if ((i14 & 64) != 0) {
            sDUIPageLoadTracking = searchFormState.tracking;
        }
        if ((i14 & 128) != 0) {
            pageData = searchFormState.pageData;
        }
        SDUIPageLoadTracking sDUIPageLoadTracking2 = sDUIPageLoadTracking;
        PageData pageData2 = pageData;
        SDUISearchFormButton sDUISearchFormButton2 = sDUISearchFormButton;
        SDUISearchFormErrorSummary sDUISearchFormErrorSummary2 = sDUISearchFormErrorSummary;
        return searchFormState.copy(list, longRange, travelerSelectionInfo, travelerSelectorInputConfig, sDUISearchFormButton2, sDUISearchFormErrorSummary2, sDUIPageLoadTracking2, pageData2);
    }

    @NotNull
    public final List<SDUISearchFormElement> component1() {
        return this.elements;
    }

    /* renamed from: component2, reason: from getter */
    public final LongRange getSelectedDates() {
        return this.selectedDates;
    }

    /* renamed from: component3, reason: from getter */
    public final TravelerSelectionInfo getSelectedTravelers() {
        return this.selectedTravelers;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final TravelerSelectorInputConfig getTravelerSelectorInputConfig() {
        return this.travelerSelectorInputConfig;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final SDUISearchFormButton getSubmitButton() {
        return this.submitButton;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUISearchFormErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    /* renamed from: component7, reason: from getter */
    public final SDUIPageLoadTracking getTracking() {
        return this.tracking;
    }

    /* renamed from: component8, reason: from getter */
    public final PageData getPageData() {
        return this.pageData;
    }

    @NotNull
    public final SearchFormState copy(@NotNull List<? extends SDUISearchFormElement> elements, LongRange selectedDates, TravelerSelectionInfo selectedTravelers, @NotNull TravelerSelectorInputConfig travelerSelectorInputConfig, @NotNull SDUISearchFormButton submitButton, SDUISearchFormErrorSummary errorSummary, SDUIPageLoadTracking tracking, PageData pageData) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(travelerSelectorInputConfig, "travelerSelectorInputConfig");
        Intrinsics.checkNotNullParameter(submitButton, "submitButton");
        return new SearchFormState(elements, selectedDates, selectedTravelers, travelerSelectorInputConfig, submitButton, errorSummary, tracking, pageData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFormState)) {
            return false;
        }
        SearchFormState searchFormState = (SearchFormState) other;
        return Intrinsics.m123810e(this.elements, searchFormState.elements) && Intrinsics.m123810e(this.selectedDates, searchFormState.selectedDates) && Intrinsics.m123810e(this.selectedTravelers, searchFormState.selectedTravelers) && Intrinsics.m123810e(this.travelerSelectorInputConfig, searchFormState.travelerSelectorInputConfig) && Intrinsics.m123810e(this.submitButton, searchFormState.submitButton) && Intrinsics.m123810e(this.errorSummary, searchFormState.errorSummary) && Intrinsics.m123810e(this.tracking, searchFormState.tracking) && Intrinsics.m123810e(this.pageData, searchFormState.pageData);
    }

    @NotNull
    public final List<SDUISearchFormElement> getElements() {
        return this.elements;
    }

    public final SDUISearchFormErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    public final PageData getPageData() {
        return this.pageData;
    }

    public final LongRange getSelectedDates() {
        return this.selectedDates;
    }

    public final TravelerSelectionInfo getSelectedTravelers() {
        return this.selectedTravelers;
    }

    @NotNull
    public final SDUISearchFormButton getSubmitButton() {
        return this.submitButton;
    }

    public final SDUIPageLoadTracking getTracking() {
        return this.tracking;
    }

    @NotNull
    public final TravelerSelectorInputConfig getTravelerSelectorInputConfig() {
        return this.travelerSelectorInputConfig;
    }

    public int hashCode() {
        int iHashCode = this.elements.hashCode() * 31;
        LongRange longRange = this.selectedDates;
        int iHashCode2 = (iHashCode + (longRange == null ? 0 : longRange.hashCode())) * 31;
        TravelerSelectionInfo travelerSelectionInfo = this.selectedTravelers;
        int iHashCode3 = (((((iHashCode2 + (travelerSelectionInfo == null ? 0 : travelerSelectionInfo.hashCode())) * 31) + this.travelerSelectorInputConfig.hashCode()) * 31) + this.submitButton.hashCode()) * 31;
        SDUISearchFormErrorSummary sDUISearchFormErrorSummary = this.errorSummary;
        int iHashCode4 = (iHashCode3 + (sDUISearchFormErrorSummary == null ? 0 : sDUISearchFormErrorSummary.hashCode())) * 31;
        SDUIPageLoadTracking sDUIPageLoadTracking = this.tracking;
        int iHashCode5 = (iHashCode4 + (sDUIPageLoadTracking == null ? 0 : sDUIPageLoadTracking.hashCode())) * 31;
        PageData pageData = this.pageData;
        return iHashCode5 + (pageData != null ? pageData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchFormState(elements=" + this.elements + ", selectedDates=" + this.selectedDates + ", selectedTravelers=" + this.selectedTravelers + ", travelerSelectorInputConfig=" + this.travelerSelectorInputConfig + ", submitButton=" + this.submitButton + ", errorSummary=" + this.errorSummary + ", tracking=" + this.tracking + ", pageData=" + this.pageData + ")";
    }

    public /* synthetic */ SearchFormState(List list, LongRange longRange, TravelerSelectionInfo travelerSelectionInfo, TravelerSelectorInputConfig travelerSelectorInputConfig, SDUISearchFormButton sDUISearchFormButton, SDUISearchFormErrorSummary sDUISearchFormErrorSummary, SDUIPageLoadTracking sDUIPageLoadTracking, PageData pageData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, longRange, travelerSelectionInfo, travelerSelectorInputConfig, sDUISearchFormButton, sDUISearchFormErrorSummary, (i14 & 64) != 0 ? null : sDUIPageLoadTracking, (i14 & 128) != 0 ? null : pageData);
    }
}
