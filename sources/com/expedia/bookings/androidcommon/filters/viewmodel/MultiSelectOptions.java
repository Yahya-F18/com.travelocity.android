package com.expedia.bookings.androidcommon.filters.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiSelectFilterViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0018JR\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\fHÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "filterType", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;", "id", "", "title", "rightTitle", "filterOptions", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "displayCountSetting", "", "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "getFilterType", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;", "getId", "()Ljava/lang/String;", "getTitle", "getRightTitle", "getFilterOptions", "()Ljava/util/List;", "getDisplayCountSetting", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "equals", "", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MultiSelectOptions extends FilterOptions {
    public static final int $stable = 8;
    private final Integer displayCountSetting;

    @NotNull
    private final List<Option> filterOptions;

    @NotNull
    private final FilterType filterType;

    @NotNull
    private final String id;

    @NotNull
    private final String rightTitle;

    @NotNull
    private final String title;

    public /* synthetic */ MultiSelectOptions(FilterType filterType, String str, String str2, String str3, List list, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(filterType, str, str2, (i14 & 8) != 0 ? "" : str3, list, num);
    }

    public static /* synthetic */ MultiSelectOptions copy$default(MultiSelectOptions multiSelectOptions, FilterType filterType, String str, String str2, String str3, List list, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            filterType = multiSelectOptions.filterType;
        }
        if ((i14 & 2) != 0) {
            str = multiSelectOptions.id;
        }
        if ((i14 & 4) != 0) {
            str2 = multiSelectOptions.title;
        }
        if ((i14 & 8) != 0) {
            str3 = multiSelectOptions.rightTitle;
        }
        if ((i14 & 16) != 0) {
            list = multiSelectOptions.filterOptions;
        }
        if ((i14 & 32) != 0) {
            num = multiSelectOptions.displayCountSetting;
        }
        List list2 = list;
        Integer num2 = num;
        return multiSelectOptions.copy(filterType, str, str2, str3, list2, num2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FilterType getFilterType() {
        return this.filterType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getRightTitle() {
        return this.rightTitle;
    }

    @NotNull
    public final List<Option> component5() {
        return this.filterOptions;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getDisplayCountSetting() {
        return this.displayCountSetting;
    }

    @NotNull
    public final MultiSelectOptions copy(@NotNull FilterType filterType, @NotNull String id4, @NotNull String title, @NotNull String rightTitle, @NotNull List<Option> filterOptions, Integer displayCountSetting) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(rightTitle, "rightTitle");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        return new MultiSelectOptions(filterType, id4, title, rightTitle, filterOptions, displayCountSetting);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiSelectOptions)) {
            return false;
        }
        MultiSelectOptions multiSelectOptions = (MultiSelectOptions) other;
        return this.filterType == multiSelectOptions.filterType && Intrinsics.m123810e(this.id, multiSelectOptions.id) && Intrinsics.m123810e(this.title, multiSelectOptions.title) && Intrinsics.m123810e(this.rightTitle, multiSelectOptions.rightTitle) && Intrinsics.m123810e(this.filterOptions, multiSelectOptions.filterOptions) && Intrinsics.m123810e(this.displayCountSetting, multiSelectOptions.displayCountSetting);
    }

    public final Integer getDisplayCountSetting() {
        return this.displayCountSetting;
    }

    @NotNull
    public final List<Option> getFilterOptions() {
        return this.filterOptions;
    }

    @NotNull
    public final FilterType getFilterType() {
        return this.filterType;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getRightTitle() {
        return this.rightTitle;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions
    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.filterType.hashCode() * 31) + this.id.hashCode()) * 31) + this.title.hashCode()) * 31) + this.rightTitle.hashCode()) * 31) + this.filterOptions.hashCode()) * 31;
        Integer num = this.displayCountSetting;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "MultiSelectOptions(filterType=" + this.filterType + ", id=" + this.id + ", title=" + this.title + ", rightTitle=" + this.rightTitle + ", filterOptions=" + this.filterOptions + ", displayCountSetting=" + this.displayCountSetting + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiSelectOptions(@NotNull FilterType filterType, @NotNull String id4, @NotNull String title, @NotNull String rightTitle, @NotNull List<Option> filterOptions, Integer num) {
        super(filterType, title, null, 4, null);
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(rightTitle, "rightTitle");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        this.filterType = filterType;
        this.id = id4;
        this.title = title;
        this.rightTitle = rightTitle;
        this.filterOptions = filterOptions;
        this.displayCountSetting = num;
    }
}
