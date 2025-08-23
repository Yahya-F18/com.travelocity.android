package com.expedia.bookings.androidcommon.filters.adapter;

import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositeFilterAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "T", "", "adapt", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "filters", "(Ljava/lang/Object;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CompositeFilterAdapter<T> {
    @NotNull
    CompositeFilterOptions adapt(@NotNull T filters);
}
