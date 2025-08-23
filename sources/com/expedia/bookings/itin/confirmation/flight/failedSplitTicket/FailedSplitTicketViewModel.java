package com.expedia.bookings.itin.confirmation.flight.failedSplitTicket;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FailedSplitTicketViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&R$\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;", "", "onRebookLinkClicked", "", "setBannerText", "Lkotlin/Function1;", "", "getSetBannerText", "()Lkotlin/jvm/functions/Function1;", "setSetBannerText", "(Lkotlin/jvm/functions/Function1;)V", "showRebookLink", "Lkotlin/Function0;", "getShowRebookLink", "()Lkotlin/jvm/functions/Function0;", "setShowRebookLink", "(Lkotlin/jvm/functions/Function0;)V", "bindView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FailedSplitTicketViewModel {
    void bindView();

    @NotNull
    Function1<CharSequence, Unit> getSetBannerText();

    @NotNull
    Function0<Unit> getShowRebookLink();

    void onRebookLinkClicked();

    void setSetBannerText(@NotNull Function1<? super CharSequence, Unit> function1);

    void setShowRebookLink(@NotNull Function0<Unit> function0);
}
