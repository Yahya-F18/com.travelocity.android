package com.expedia.bookings.data.sdui.search;

import com.expedia.bookings.analytics.PageData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchForm.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchForm;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchForm;", "elements", "", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "button", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;", "inputIds", "Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchFormInputIds;", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "errorSummary", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormErrorSummary;", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchFormInputIds;Lcom/expedia/bookings/analytics/PageData;Lcom/expedia/bookings/data/sdui/search/SDUISearchFormErrorSummary;)V", "getElements", "()Ljava/util/List;", "getButton", "()Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;", "getInputIds", "()Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchFormInputIds;", "getPageData", "()Lcom/expedia/bookings/analytics/PageData;", "getErrorSummary", "()Lcom/expedia/bookings/data/sdui/search/SDUISearchFormErrorSummary;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUILodgingSearchForm extends SDUISearchForm {

    @NotNull
    private final SDUISearchFormButton button;

    @NotNull
    private final List<SDUISearchFormElement> elements;
    private final SDUISearchFormErrorSummary errorSummary;

    @NotNull
    private final SDUILodgingSearchFormInputIds inputIds;
    private final PageData pageData;

    public /* synthetic */ SDUILodgingSearchForm(List list, SDUISearchFormButton sDUISearchFormButton, SDUILodgingSearchFormInputIds sDUILodgingSearchFormInputIds, PageData pageData, SDUISearchFormErrorSummary sDUISearchFormErrorSummary, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, sDUISearchFormButton, sDUILodgingSearchFormInputIds, (i14 & 8) != 0 ? null : pageData, sDUISearchFormErrorSummary);
    }

    public static /* synthetic */ SDUILodgingSearchForm copy$default(SDUILodgingSearchForm sDUILodgingSearchForm, List list, SDUISearchFormButton sDUISearchFormButton, SDUILodgingSearchFormInputIds sDUILodgingSearchFormInputIds, PageData pageData, SDUISearchFormErrorSummary sDUISearchFormErrorSummary, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUILodgingSearchForm.elements;
        }
        if ((i14 & 2) != 0) {
            sDUISearchFormButton = sDUILodgingSearchForm.button;
        }
        if ((i14 & 4) != 0) {
            sDUILodgingSearchFormInputIds = sDUILodgingSearchForm.inputIds;
        }
        if ((i14 & 8) != 0) {
            pageData = sDUILodgingSearchForm.pageData;
        }
        if ((i14 & 16) != 0) {
            sDUISearchFormErrorSummary = sDUILodgingSearchForm.errorSummary;
        }
        SDUISearchFormErrorSummary sDUISearchFormErrorSummary2 = sDUISearchFormErrorSummary;
        SDUILodgingSearchFormInputIds sDUILodgingSearchFormInputIds2 = sDUILodgingSearchFormInputIds;
        return sDUILodgingSearchForm.copy(list, sDUISearchFormButton, sDUILodgingSearchFormInputIds2, pageData, sDUISearchFormErrorSummary2);
    }

    @NotNull
    public final List<SDUISearchFormElement> component1() {
        return this.elements;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUISearchFormButton getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final SDUILodgingSearchFormInputIds getInputIds() {
        return this.inputIds;
    }

    /* renamed from: component4, reason: from getter */
    public final PageData getPageData() {
        return this.pageData;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUISearchFormErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    @NotNull
    public final SDUILodgingSearchForm copy(@NotNull List<? extends SDUISearchFormElement> elements, @NotNull SDUISearchFormButton button, @NotNull SDUILodgingSearchFormInputIds inputIds, PageData pageData, SDUISearchFormErrorSummary errorSummary) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(inputIds, "inputIds");
        return new SDUILodgingSearchForm(elements, button, inputIds, pageData, errorSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUILodgingSearchForm)) {
            return false;
        }
        SDUILodgingSearchForm sDUILodgingSearchForm = (SDUILodgingSearchForm) other;
        return Intrinsics.m123810e(this.elements, sDUILodgingSearchForm.elements) && Intrinsics.m123810e(this.button, sDUILodgingSearchForm.button) && Intrinsics.m123810e(this.inputIds, sDUILodgingSearchForm.inputIds) && Intrinsics.m123810e(this.pageData, sDUILodgingSearchForm.pageData) && Intrinsics.m123810e(this.errorSummary, sDUILodgingSearchForm.errorSummary);
    }

    @NotNull
    public final SDUISearchFormButton getButton() {
        return this.button;
    }

    @Override // com.expedia.bookings.data.sdui.search.SDUISearchForm
    @NotNull
    public List<SDUISearchFormElement> getElements() {
        return this.elements;
    }

    public final SDUISearchFormErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    @NotNull
    public final SDUILodgingSearchFormInputIds getInputIds() {
        return this.inputIds;
    }

    public final PageData getPageData() {
        return this.pageData;
    }

    public int hashCode() {
        int iHashCode = ((((this.elements.hashCode() * 31) + this.button.hashCode()) * 31) + this.inputIds.hashCode()) * 31;
        PageData pageData = this.pageData;
        int iHashCode2 = (iHashCode + (pageData == null ? 0 : pageData.hashCode())) * 31;
        SDUISearchFormErrorSummary sDUISearchFormErrorSummary = this.errorSummary;
        return iHashCode2 + (sDUISearchFormErrorSummary != null ? sDUISearchFormErrorSummary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUILodgingSearchForm(elements=" + this.elements + ", button=" + this.button + ", inputIds=" + this.inputIds + ", pageData=" + this.pageData + ", errorSummary=" + this.errorSummary + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SDUILodgingSearchForm(@NotNull List<? extends SDUISearchFormElement> elements, @NotNull SDUISearchFormButton button, @NotNull SDUILodgingSearchFormInputIds inputIds, PageData pageData, SDUISearchFormErrorSummary sDUISearchFormErrorSummary) {
        super(null);
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(inputIds, "inputIds");
        this.elements = elements;
        this.button = button;
        this.inputIds = inputIds;
        this.pageData = pageData;
        this.errorSummary = sDUISearchFormErrorSummary;
    }
}
