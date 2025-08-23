package com.expedia.bookings.itin.confirmation.share;

import android.content.Context;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationShareButtonViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "", "", "tripIdReceived", "", "shouldShowShareItineraryButton", "(Ljava/lang/String;)Z", "", "getShareItineraryButtonText", "()I", "getShareItineraryButtonIcon", "Landroid/content/Context;", "context", "", "onClickShareItineraryButton", "(Landroid/content/Context;)V", "dismissError", "()V", "trackInviteToYourTripError", "Law3/s0;", "Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog;", "getUiStateUIDialog", "()Law3/s0;", "uiStateUIDialog", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationShareButtonViewModel {
    void dismissError();

    int getShareItineraryButtonIcon();

    int getShareItineraryButtonText();

    @NotNull
    InterfaceC5625s0<UIStateUIDialog> getUiStateUIDialog();

    void onClickShareItineraryButton(@NotNull Context context);

    boolean shouldShowShareItineraryButton(@NotNull String tripIdReceived);

    void trackInviteToYourTripError();
}
