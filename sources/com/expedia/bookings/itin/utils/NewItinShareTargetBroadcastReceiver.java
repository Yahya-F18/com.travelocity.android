package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookings.dagger.TripsDependencyInjector;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModelImpl;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewItinShareTargetBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/NewItinShareTargetBroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NewItinShareTargetBroadcastReceiver extends BaseReceiver {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onReceive(context, intent);
        Bundle extras = intent.getExtras();
        String strValueOf = String.valueOf(extras != null ? extras.get("android.intent.extra.KEY_EVENT") : null);
        Bundle extras2 = intent.getExtras();
        boolean z14 = extras2 != null ? extras2.getBoolean(ItinConfirmationShareButtonViewModelImpl.IS_SHARE_ITIN_BUTTON, false) : false;
        Bundle extras3 = intent.getExtras();
        String strM1 = StringsKt.m130338m1(StringsKt.m130322e1(String.valueOf(extras3 != null ? extras3.get("android.intent.extra.CHOSEN_COMPONENT") : null), "{", null, 2, null), AgentHeaderCreator.AGENT_DIVIDER, null, 2, null);
        if (z14) {
            TripsDependencyInjector.INSTANCE.getTripsDependencies().tripsTracking().trackShareItinConfirmationSuccessButton(strValueOf, strM1);
        } else {
            TripsDependencyInjector.INSTANCE.getTripsDependencies().tripsTracking().trackShareItinFromApp(strValueOf, strM1);
        }
    }
}
