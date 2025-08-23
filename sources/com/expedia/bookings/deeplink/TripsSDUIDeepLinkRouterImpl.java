package com.expedia.bookings.deeplink;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.sdui.deeplink.TripsDeepLink;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: TripsSDUIDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/TripsSDUIDeepLinkRouterImpl;", "Lcom/expedia/bookings/deeplink/TripsSDUIDeepLinkRouter;", "<init>", "()V", PlaceTypes.ROUTE, "", "context", "Landroid/content/Context;", "link", "Lcom/expedia/bookings/sdui/deeplink/TripsDeepLink;", FlightsConstants.SKIP_SEARCHFORM_BACK, "", "skipTripHomeOnBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsSDUIDeepLinkRouterImpl implements TripsSDUIDeepLinkRouter {
    public static final int $stable = 0;

    @NotNull
    public static final TripsSDUIDeepLinkRouterImpl INSTANCE = new TripsSDUIDeepLinkRouterImpl();

    private TripsSDUIDeepLinkRouterImpl() {
    }

    @Override // com.expedia.bookings.deeplink.TripsSDUIDeepLinkRouter
    public void route(@NotNull Context context, @NotNull TripsDeepLink link, boolean skipSearchFormBack, boolean skipTripHomeOnBack) {
        TripsViewArgs args;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        Intent intent = new Intent(context, (Class<?>) PhoneLaunchActivity.class);
        intent.setFlags(603979776);
        if (link.getAction().getArgs() instanceof TripsViewArgs.Overview) {
            TripsViewArgs args2 = link.getAction().getArgs();
            Intrinsics.m123813h(args2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.Overview");
            args = TripsViewArgs.Overview.copy$default((TripsViewArgs.Overview) args2, null, null, null, skipTripHomeOnBack, null, 23, null);
        } else {
            args = link.getAction().getArgs();
        }
        TripsAction.DeepLinkAction deepLinkActionCopy = link.getAction().copy(args);
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        intent.putExtra(PhoneLaunchActivity.ARG_TRIPS_DEEP_LINK_ACTION, companion.mo175549c(TripsAction.DeepLinkAction.INSTANCE.serializer(), deepLinkActionCopy));
        intent.putExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, skipSearchFormBack);
        context.startActivity(intent);
    }
}
