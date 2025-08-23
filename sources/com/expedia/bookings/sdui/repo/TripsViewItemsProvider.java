package com.expedia.bookings.sdui.repo;

import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.TripsViewItems;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewItemsProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/sdui/repo/TripsViewItemsProvider;", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/sdui/TripsViewItems;", "loadTripsViewItems", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Landroidx/lifecycle/e0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsViewItemsProvider {
    @NotNull
    AbstractC4088e0<EGResult<TripsViewItems>> loadTripsViewItems(@NotNull TripsViewArgs args);
}
