package com.expedia.bookings.sdui.dialog;

import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;", "", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "action", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "handleObserved", "(Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;)Law3/i;", "", "handleDismiss", "(Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsDialogActionHandler {
    void handleDismiss(@NotNull TripsDialogButtonAction action);

    @NotNull
    InterfaceC5604i<EGResult<?>> handleObserved(@NotNull TripsDialogButtonAction action);
}
