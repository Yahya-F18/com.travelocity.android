package com.expedia.bookings.navigation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;

/* compiled from: TripsNavigatorImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rH\u0016J,\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/navigation/TripsNavigatorImpl;", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "launcher", "Lcom/expedia/bookings/navigation/TripsIntentLauncher;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/navigation/TripsIntentLauncher;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "launchUrl", "", "context", "Landroid/content/Context;", "url", "", "openExternally", "", BottomSheetElement.JSON_PROPERTY_IS_MODAL, "launchEmail", "email", "launchTel", "phoneNumber", "launchCommunicationCenterScreen", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsNavigatorImpl implements TripsNavigator {
    public static final int $stable = 8;

    @NotNull
    private final TripsIntentLauncher launcher;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public TripsNavigatorImpl(@NotNull TripsIntentLauncher launcher, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.launcher = launcher;
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.trips.common.navigation.TripsNavigator
    public void launchCommunicationCenterScreen(@NotNull Context context, @NotNull String itineraryNumber, String orderNumber, String orderLineId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        NavUtils.navigateToConversationActivity(context, itineraryNumber, orderNumber, orderLineId);
    }

    @Override // com.expedia.trips.common.navigation.TripsNavigator
    public void launchEmail(@NotNull Context context, @NotNull String email) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(email, "email");
        this.launcher.launch(context, new Intent("android.intent.action.SENDTO", Uri.parse(email)));
    }

    @Override // com.expedia.trips.common.navigation.TripsNavigator
    public void launchTel(@NotNull Context context, @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.launcher.launch(context, new Intent("android.intent.action.DIAL", Uri.parse(phoneNumber)));
    }

    @Override // com.expedia.trips.common.navigation.TripsNavigator
    public void launchUrl(@NotNull Context context, @NotNull String url, boolean openExternally, boolean isModal) {
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (openExternally) {
            intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        } else {
            Intent intent2 = new Intent(context, (Class<?>) DeepLinkRouterActivity.class);
            if (isModal) {
                url = url + "/isModal";
            }
            intent2.setData(Uri.parse(url));
            Boolean bool = Boolean.FALSE;
            intent2.putExtras(C33545c.m99648b(TuplesKt.m122991a("buildNewTask", bool), TuplesKt.m122991a("isInternalDeepLink", Boolean.TRUE), TuplesKt.m122991a("shouldPlayAnimation", bool), TuplesKt.m122991a(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, bool)));
            intent = intent2;
        }
        if (!openExternally) {
            intent.putExtra(Constants.SHOW_CLOSE_BUTTON, true);
            intent.putExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, true);
        }
        this.launcher.launch(context, intent);
    }
}
