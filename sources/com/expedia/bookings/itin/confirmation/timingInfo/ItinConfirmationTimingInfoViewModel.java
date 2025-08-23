package com.expedia.bookings.itin.confirmation.timingInfo;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationTimingInfoViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&R$\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR$\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR$\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR$\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR$\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010\b\"\u0004\b)\u0010\n¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "", "bindView", "", "setStartDate", "Lkotlin/Function1;", "", "getSetStartDate", "()Lkotlin/jvm/functions/Function1;", "setSetStartDate", "(Lkotlin/jvm/functions/Function1;)V", "setEndDate", "getSetEndDate", "setSetEndDate", "setStartTime", "getSetStartTime", "setSetStartTime", "setEndTime", "getSetEndTime", "setSetEndTime", "setStartTitle", "getSetStartTitle", "setSetStartTitle", "setEndTitle", "getSetEndTitle", "setSetEndTitle", "setHeaderText", "getSetHeaderText", "setSetHeaderText", "setBookingInfoText", "getSetBookingInfoText", "setSetBookingInfoText", "setEndDateTextColor", "", "getSetEndDateTextColor", "setSetEndDateTextColor", "setEndTimeAuxillaryText", "getSetEndTimeAuxillaryText", "setSetEndTimeAuxillaryText", "setEndTimeAuxillaryTextContDesc", "getSetEndTimeAuxillaryTextContDesc", "setSetEndTimeAuxillaryTextContDesc", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationTimingInfoViewModel {
    void bindView();

    @NotNull
    Function1<String, Unit> getSetBookingInfoText();

    @NotNull
    Function1<String, Unit> getSetEndDate();

    @NotNull
    Function1<Integer, Unit> getSetEndDateTextColor();

    @NotNull
    Function1<String, Unit> getSetEndTime();

    @NotNull
    Function1<String, Unit> getSetEndTimeAuxillaryText();

    @NotNull
    Function1<String, Unit> getSetEndTimeAuxillaryTextContDesc();

    @NotNull
    Function1<String, Unit> getSetEndTitle();

    @NotNull
    Function1<String, Unit> getSetHeaderText();

    @NotNull
    Function1<String, Unit> getSetStartDate();

    @NotNull
    Function1<String, Unit> getSetStartTime();

    @NotNull
    Function1<String, Unit> getSetStartTitle();

    void setSetBookingInfoText(@NotNull Function1<? super String, Unit> function1);

    void setSetEndDate(@NotNull Function1<? super String, Unit> function1);

    void setSetEndDateTextColor(@NotNull Function1<? super Integer, Unit> function1);

    void setSetEndTime(@NotNull Function1<? super String, Unit> function1);

    void setSetEndTimeAuxillaryText(@NotNull Function1<? super String, Unit> function1);

    void setSetEndTimeAuxillaryTextContDesc(@NotNull Function1<? super String, Unit> function1);

    void setSetEndTitle(@NotNull Function1<? super String, Unit> function1);

    void setSetHeaderText(@NotNull Function1<? super String, Unit> function1);

    void setSetStartDate(@NotNull Function1<? super String, Unit> function1);

    void setSetStartTime(@NotNull Function1<? super String, Unit> function1);

    void setSetStartTitle(@NotNull Function1<? super String, Unit> function1);
}
