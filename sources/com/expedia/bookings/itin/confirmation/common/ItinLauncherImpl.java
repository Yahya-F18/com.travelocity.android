package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.utils.navigation.BaseNavUtils;
import com.expedia.bookings.utils.navigation.ItinLauncher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinLauncherImpl;", "Lcom/expedia/bookings/utils/navigation/ItinLauncher;", "<init>", "()V", "goToLXConfirmation", "", "context", "Landroid/content/Context;", "bookedTripID", "", "animOptions", "Landroid/os/Bundle;", "expediaFlags", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinLauncherImpl implements ItinLauncher {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.utils.navigation.ItinLauncher
    public void goToLXConfirmation(@NotNull Context context, @NotNull String bookedTripID, Bundle animOptions, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bookedTripID, "bookedTripID");
        Intent intent = new Intent(context, (Class<?>) ItinConfirmationRouterActivity.class);
        intent.putExtra("ITIN_CONFIRMATION_TYPE", ItinConfirmationType.f48941LX);
        intent.putExtra("tripId", bookedTripID);
        BaseNavUtils.startActivity(context, intent, animOptions);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }
}
