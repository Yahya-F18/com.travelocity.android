package com.expedia.bookings.androidcommon.filters.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositeFilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "title", "", "filterOptions", "", "toolbarDetails", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToolbarDetails;", "bottomButtonDetails", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToolbarDetails;Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;)V", "getTitle", "()Ljava/lang/String;", "getFilterOptions", "()Ljava/util/List;", "getToolbarDetails", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToolbarDetails;", "getBottomButtonDetails", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CompositeFilterOptions extends FilterOptions {
    public static final int $stable = 8;
    private final ButtonDetails bottomButtonDetails;

    @NotNull
    private final List<FilterOptions> filterOptions;

    @NotNull
    private final String title;
    private final ToolbarDetails toolbarDetails;

    public /* synthetic */ CompositeFilterOptions(String str, List list, ToolbarDetails toolbarDetails, ButtonDetails buttonDetails, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i14 & 4) != 0 ? null : toolbarDetails, (i14 & 8) != 0 ? null : buttonDetails);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompositeFilterOptions copy$default(CompositeFilterOptions compositeFilterOptions, String str, List list, ToolbarDetails toolbarDetails, ButtonDetails buttonDetails, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = compositeFilterOptions.title;
        }
        if ((i14 & 2) != 0) {
            list = compositeFilterOptions.filterOptions;
        }
        if ((i14 & 4) != 0) {
            toolbarDetails = compositeFilterOptions.toolbarDetails;
        }
        if ((i14 & 8) != 0) {
            buttonDetails = compositeFilterOptions.bottomButtonDetails;
        }
        return compositeFilterOptions.copy(str, list, toolbarDetails, buttonDetails);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<FilterOptions> component2() {
        return this.filterOptions;
    }

    /* renamed from: component3, reason: from getter */
    public final ToolbarDetails getToolbarDetails() {
        return this.toolbarDetails;
    }

    /* renamed from: component4, reason: from getter */
    public final ButtonDetails getBottomButtonDetails() {
        return this.bottomButtonDetails;
    }

    @NotNull
    public final CompositeFilterOptions copy(@NotNull String title, @NotNull List<? extends FilterOptions> filterOptions, ToolbarDetails toolbarDetails, ButtonDetails bottomButtonDetails) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        return new CompositeFilterOptions(title, filterOptions, toolbarDetails, bottomButtonDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompositeFilterOptions)) {
            return false;
        }
        CompositeFilterOptions compositeFilterOptions = (CompositeFilterOptions) other;
        return Intrinsics.m123810e(this.title, compositeFilterOptions.title) && Intrinsics.m123810e(this.filterOptions, compositeFilterOptions.filterOptions) && Intrinsics.m123810e(this.toolbarDetails, compositeFilterOptions.toolbarDetails) && Intrinsics.m123810e(this.bottomButtonDetails, compositeFilterOptions.bottomButtonDetails);
    }

    public final ButtonDetails getBottomButtonDetails() {
        return this.bottomButtonDetails;
    }

    @NotNull
    public final List<FilterOptions> getFilterOptions() {
        return this.filterOptions;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions
    @NotNull
    public String getTitle() {
        return this.title;
    }

    public final ToolbarDetails getToolbarDetails() {
        return this.toolbarDetails;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.filterOptions.hashCode()) * 31;
        ToolbarDetails toolbarDetails = this.toolbarDetails;
        int iHashCode2 = (iHashCode + (toolbarDetails == null ? 0 : toolbarDetails.hashCode())) * 31;
        ButtonDetails buttonDetails = this.bottomButtonDetails;
        return iHashCode2 + (buttonDetails != null ? buttonDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CompositeFilterOptions(title=" + this.title + ", filterOptions=" + this.filterOptions + ", toolbarDetails=" + this.toolbarDetails + ", bottomButtonDetails=" + this.bottomButtonDetails + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CompositeFilterOptions(@NotNull String title, @NotNull List<? extends FilterOptions> filterOptions, ToolbarDetails toolbarDetails, ButtonDetails buttonDetails) {
        super(FilterType.COMPOSITE, title, null, 4, null);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        this.title = title;
        this.filterOptions = filterOptions;
        this.toolbarDetails = toolbarDetails;
        this.bottomButtonDetails = buttonDetails;
    }
}
