package com.expedia.bookings.androidcommon.filters.pill;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterPillViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/pill/FilterPillViewModel;", "", "getFilterCount", "", "getFilterTitle", "", "getFilterAccessibilityMessage", "getIconDrawable", "Landroid/graphics/drawable/Drawable;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface FilterPillViewModel {
    @NotNull
    String getFilterAccessibilityMessage();

    int getFilterCount();

    @NotNull
    String getFilterTitle();

    Drawable getIconDrawable();
}
