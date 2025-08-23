package com.expedia.bookings.androidcommon.trips;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractTripsShareDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\t\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/AbstractTripsShareDialogFragmentViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Law3/i0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getError", "()Law3/i0;", "error", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "getLaunchShareIntent", "launchShareIntent", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class AbstractTripsShareDialogFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    public abstract InterfaceC5605i0<Exception> getError();

    @NotNull
    public abstract InterfaceC5605i0<ShareParams> getLaunchShareIntent();
}
