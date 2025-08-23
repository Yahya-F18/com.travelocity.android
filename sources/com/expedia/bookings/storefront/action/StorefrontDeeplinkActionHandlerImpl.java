package com.expedia.bookings.storefront.action;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.data.Codes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorefrontDeeplinkActionHandler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandlerImpl;", "Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandler;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "logger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "handleDeepLink", "", "action", "Lcom/expedia/bookings/androidcommon/action/DeepLinkAction;", "context", "Landroid/content/Context;", "skipSearchFormOnBack", "", "skipTripHomeOnBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StorefrontDeeplinkActionHandlerImpl implements StorefrontDeeplinkActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final AnalyticsLogger logger;

    @NotNull
    private final UriProvider uriProvider;

    public StorefrontDeeplinkActionHandlerImpl(@NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull UriProvider uriProvider, @NotNull AnalyticsLogger logger) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.uriProvider = uriProvider;
        this.logger = logger;
    }

    @Override // com.expedia.bookings.storefront.action.StorefrontDeeplinkActionHandler
    public void handleDeepLink(@NotNull DeepLinkAction action, @NotNull Context context, boolean skipSearchFormOnBack, boolean skipTripHomeOnBack) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        AnalyticsLogger.DefaultImpls.logEvent$default(this.logger, action.getAnalytics(), null, 2, null);
        Intent intentCreate$default = DeepLinkIntentFactory.DefaultImpls.create$default(this.deepLinkIntentFactory, context, this.uriProvider.parse(action.getUri()), false, false, false, false, 32, null);
        intentCreate$default.putExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, skipSearchFormOnBack);
        intentCreate$default.putExtra(Codes.TRIPS_DEEPLINK_SKIP_TO_HOME_ON_BACK, skipTripHomeOnBack);
        context.startActivity(intentCreate$default);
    }
}
