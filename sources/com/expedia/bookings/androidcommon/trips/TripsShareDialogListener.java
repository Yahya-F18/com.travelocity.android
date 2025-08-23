package com.expedia.bookings.androidcommon.trips;

import android.content.DialogInterface;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsShareDialogListener.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/TripsShareDialogListener;", "", "onTripsInviteFetched", "", "dialog", "Landroid/content/DialogInterface;", "shareParams", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "onTripsError", "t", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsShareDialogListener {
    void onTripsError(DialogInterface dialog, @NotNull Throwable t14);

    void onTripsInviteFetched(DialogInterface dialog, @NotNull ShareParams shareParams);
}
