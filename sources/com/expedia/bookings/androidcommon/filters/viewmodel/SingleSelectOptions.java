package com.expedia.bookings.androidcommon.filters.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleSelectFilterViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\tHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "id", "", "title", "filterOptions", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "collapsedItemCount", "", "contentDescLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getFilterOptions", "()Ljava/util/List;", "getCollapsedItemCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContentDescLabel", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", "equals", "", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SingleSelectOptions extends FilterOptions {
    public static final int $stable = 8;
    private final Integer collapsedItemCount;

    @NotNull
    private final String contentDescLabel;

    @NotNull
    private final List<Option> filterOptions;

    @NotNull
    private final String id;

    @NotNull
    private final String title;

    public /* synthetic */ SingleSelectOptions(String str, String str2, List list, Integer num, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, num, (i14 & 16) != 0 ? "" : str3);
    }

    public static /* synthetic */ SingleSelectOptions copy$default(SingleSelectOptions singleSelectOptions, String str, String str2, List list, Integer num, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = singleSelectOptions.id;
        }
        if ((i14 & 2) != 0) {
            str2 = singleSelectOptions.title;
        }
        if ((i14 & 4) != 0) {
            list = singleSelectOptions.filterOptions;
        }
        if ((i14 & 8) != 0) {
            num = singleSelectOptions.collapsedItemCount;
        }
        if ((i14 & 16) != 0) {
            str3 = singleSelectOptions.contentDescLabel;
        }
        String str4 = str3;
        List list2 = list;
        return singleSelectOptions.copy(str, str2, list2, num, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<Option> component3() {
        return this.filterOptions;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getCollapsedItemCount() {
        return this.collapsedItemCount;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getContentDescLabel() {
        return this.contentDescLabel;
    }

    @NotNull
    public final SingleSelectOptions copy(@NotNull String id4, @NotNull String title, @NotNull List<Option> filterOptions, Integer collapsedItemCount, @NotNull String contentDescLabel) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(contentDescLabel, "contentDescLabel");
        return new SingleSelectOptions(id4, title, filterOptions, collapsedItemCount, contentDescLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleSelectOptions)) {
            return false;
        }
        SingleSelectOptions singleSelectOptions = (SingleSelectOptions) other;
        return Intrinsics.m123810e(this.id, singleSelectOptions.id) && Intrinsics.m123810e(this.title, singleSelectOptions.title) && Intrinsics.m123810e(this.filterOptions, singleSelectOptions.filterOptions) && Intrinsics.m123810e(this.collapsedItemCount, singleSelectOptions.collapsedItemCount) && Intrinsics.m123810e(this.contentDescLabel, singleSelectOptions.contentDescLabel);
    }

    public final Integer getCollapsedItemCount() {
        return this.collapsedItemCount;
    }

    @NotNull
    public final String getContentDescLabel() {
        return this.contentDescLabel;
    }

    @NotNull
    public final List<Option> getFilterOptions() {
        return this.filterOptions;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions
    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.filterOptions.hashCode()) * 31;
        Integer num = this.collapsedItemCount;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.contentDescLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "SingleSelectOptions(id=" + this.id + ", title=" + this.title + ", filterOptions=" + this.filterOptions + ", collapsedItemCount=" + this.collapsedItemCount + ", contentDescLabel=" + this.contentDescLabel + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSelectOptions(@NotNull String id4, @NotNull String title, @NotNull List<Option> filterOptions, Integer num, @NotNull String contentDescLabel) {
        super(FilterType.SINGLE_SELECT, title, null, 4, null);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(contentDescLabel, "contentDescLabel");
        this.id = id4;
        this.title = title;
        this.filterOptions = filterOptions;
        this.collapsedItemCount = num;
        this.contentDescLabel = contentDescLabel;
    }
}
