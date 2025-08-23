package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositeFilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterSectionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSectionViewModel;", UrlParamsAndKeys.optionsParam, "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;)V", "getOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CompositeFilterSectionViewModel extends FilterSectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CompositeFilterOptions options;

    public CompositeFilterSectionViewModel(@NotNull CompositeFilterOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
    }

    @NotNull
    public final CompositeFilterOptions getOptions() {
        return this.options;
    }
}
