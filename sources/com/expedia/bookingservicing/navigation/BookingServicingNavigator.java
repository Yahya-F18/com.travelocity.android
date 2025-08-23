package com.expedia.bookingservicing.navigation;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookingservicing.BookingServicingActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingNavigator.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\t¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookingservicing/navigation/BookingServicingNavigator;", "", "<init>", "()V", "navigateToChangeFlight", "", "context", "Landroid/content/Context;", "changeUrl", "", "navigateToFlightCancel", "url", "navigateToFlightAccept", "navigateToBookingServicingHeadsUp", "Companion", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingNavigator {
    public static final int $stable = 0;

    @NotNull
    public static final String NAVIGATION_DESTINATION = "navigation_destination";

    @NotNull
    public static final String SERVICING_URL = "servicing_url";

    public final void navigateToBookingServicingHeadsUp(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent(context, (Class<?>) BookingServicingActivity.class);
        intent.putExtra("servicing_url", url);
        intent.putExtra("navigation_destination", "SHARED_SERVICING");
        context.startActivity(intent);
    }

    public final void navigateToChangeFlight(@NotNull Context context, @NotNull String changeUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(changeUrl, "changeUrl");
        Intent intent = new Intent(context, (Class<?>) BookingServicingActivity.class);
        intent.putExtra("servicing_url", changeUrl);
        intent.putExtra("navigation_destination", "FLIGHT_CHANGE");
        context.startActivity(intent);
    }

    public final void navigateToFlightAccept(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent(context, (Class<?>) BookingServicingActivity.class);
        intent.putExtra("servicing_url", url);
        intent.putExtra("navigation_destination", "FLIGHT_ACCEPT");
        context.startActivity(intent);
    }

    public final void navigateToFlightCancel(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent(context, (Class<?>) BookingServicingActivity.class);
        intent.putExtra("servicing_url", url);
        intent.putExtra("navigation_destination", "FLIGHT_CANCEL");
        context.startActivity(intent);
    }
}
