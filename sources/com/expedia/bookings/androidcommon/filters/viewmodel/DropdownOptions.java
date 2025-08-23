package com.expedia.bookings.androidcommon.filters.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropdownFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownOptions;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "id", "", "title", "filterOptions", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getFilterOptions", "()Ljava/util/List;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DropdownOptions extends FilterOptions {
    public static final int $stable = 8;

    @NotNull
    private final List<Option> filterOptions;

    @NotNull
    private final String id;

    @NotNull
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropdownOptions(@NotNull String id4, @NotNull String title, @NotNull List<Option> filterOptions) {
        super(FilterType.DROPDOWN, title, null, 4, null);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        this.id = id4;
        this.title = title;
        this.filterOptions = filterOptions;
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
}
