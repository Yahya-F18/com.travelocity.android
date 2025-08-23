package com.expedia.bookings.androidcommon.trips;

import android.view.View;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.data.sdui.SDUIToast;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSnackbarViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "", "create", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "sduiToast", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "anchorView", "Landroid/view/View;", "onToastActionPerformed", "Lkotlin/Function0;", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsSnackbarViewModelFactory {
    @NotNull
    SnackbarViewModel create(@NotNull SDUIToast sduiToast, View anchorView, Function0<Unit> onToastActionPerformed);
}
