package com.expedia.bookings.interfaces;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ButtonMerchantProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J&\u0010\u0006\u001a\u00020\u00032\u001c\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/interfaces/ButtonMerchantProvider;", "", "trackIncomingIntent", "", CancelUrlParams.intent, "Landroid/content/Intent;", "handlePostIntent", "handleIntent", "Lkotlin/Function2;", "Landroid/content/Context;", "Ljava/lang/Void;", "setAdTrackingEnabled", "enabled", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ButtonMerchantProvider {
    void handlePostIntent(@NotNull Function2<? super Intent, ? super Context, Void> handleIntent);

    void setAdTrackingEnabled(boolean enabled);

    void trackIncomingIntent(@NotNull Intent intent);
}
