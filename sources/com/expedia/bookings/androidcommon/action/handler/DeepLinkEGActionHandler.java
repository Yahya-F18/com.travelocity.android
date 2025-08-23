package com.expedia.bookings.androidcommon.action.handler;

import android.content.Context;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.action.AbstractEGActionHandler;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkEGActionHandler.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/handler/DeepLinkEGActionHandler;", "Lcom/expedia/bookings/androidcommon/action/AbstractEGActionHandler;", "Lcom/expedia/bookings/androidcommon/action/DeepLinkAction;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "logger", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "action", "Landroid/content/Context;", "context", "Li7/p;", "navController", "", "actionContext", "", "onAction$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/action/DeepLinkAction;Landroid/content/Context;Li7/p;Ljava/lang/Object;)Z", "onAction", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DeepLinkEGActionHandler extends AbstractEGActionHandler<DeepLinkAction> {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final AnalyticsLogger logger;

    @NotNull
    private final UriProvider uriProvider;

    public DeepLinkEGActionHandler(@NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull UriProvider uriProvider, @NotNull AnalyticsLogger logger) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.uriProvider = uriProvider;
        this.logger = logger;
    }

    @Override // com.expedia.bookings.androidcommon.action.AbstractEGActionHandler
    public boolean onAction$AndroidCommon_release(@NotNull DeepLinkAction action, Context context, C33747p navController, Object actionContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (context == null) {
            return false;
        }
        AnalyticsLogger.DefaultImpls.logEvent$default(this.logger, action.getAnalytics(), null, 2, null);
        context.startActivity(this.deepLinkIntentFactory.create(context, this.uriProvider.parse(action.getUri()), false, false, false, false));
        return true;
    }
}
