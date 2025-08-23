package com.expedia.bookings.itin.confirmation.utils;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRouterActivity;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationLauncher.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncherImpl;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;", "<init>", "()V", "launchConfirmation", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "tripId", "", "errorId", "itinConfirmationType", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationLauncherImpl implements ItinConfirmationLauncher {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinConfirmationLauncher
    public void launchConfirmation(@NotNull AppCompatActivity activity, @NotNull String tripId, String errorId, @NotNull ItinConfirmationType itinConfirmationType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itinConfirmationType, "itinConfirmationType");
        Intent intent = new Intent(activity, (Class<?>) ItinConfirmationRouterActivity.class);
        intent.putExtra("ITIN_CONFIRMATION_TYPE", itinConfirmationType);
        intent.putExtra("ITIN_ERROR_ID", errorId);
        intent.putExtra("tripId", tripId);
        activity.startActivity(intent);
        activity.finish();
    }
}
