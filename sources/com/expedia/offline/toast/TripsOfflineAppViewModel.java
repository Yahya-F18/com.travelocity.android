package com.expedia.offline.toast;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsOfflineAppViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/offline/toast/TripsOfflineAppViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "<init>", "()V", "", "timeStamp", "", "setDateTime", "(J)V", "checkNetworkAndShowError", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "componentReadyForInteraction", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)V", "", "isToastFirstCall", "()Z", "setToastFirstCall", "(Z)V", "Law3/i0;", "", "getDisplaySnackbarOfflineMessage", "()Law3/i0;", "displaySnackbarOfflineMessage", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class TripsOfflineAppViewModel extends AbstractC4086d1 implements EGNetworkStatusProvider {
    public static final int $stable = 0;

    public abstract void checkNetworkAndShowError();

    public abstract void componentReadyForInteraction(@NotNull TripsViewArgs tripsViewArgs);

    @NotNull
    public abstract InterfaceC5605i0<String> getDisplaySnackbarOfflineMessage();

    public abstract boolean isToastFirstCall();

    public abstract void setDateTime(long timeStamp);

    public abstract void setToastFirstCall(boolean z14);
}
