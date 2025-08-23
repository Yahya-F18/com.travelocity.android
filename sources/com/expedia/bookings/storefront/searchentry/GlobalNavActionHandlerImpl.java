package com.expedia.bookings.storefront.searchentry;

import android.content.Context;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.androidcommon.action.NavigateToURLAction;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.utils.LobNavigationHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalNavActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/searchentry/GlobalNavActionHandlerImpl;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "lobNavigationHelper", "Lcom/expedia/bookings/utils/LobNavigationHelper;", "<init>", "(Lcom/expedia/bookings/utils/LobNavigationHelper;)V", "handleGlobalNavAction", "", "action", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GlobalNavActionHandlerImpl implements GlobalNavActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final LobNavigationHelper lobNavigationHelper;

    public GlobalNavActionHandlerImpl(@NotNull LobNavigationHelper lobNavigationHelper) {
        Intrinsics.checkNotNullParameter(lobNavigationHelper, "lobNavigationHelper");
        this.lobNavigationHelper = lobNavigationHelper;
    }

    @Override // com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler
    public void handleGlobalNavAction(@NotNull LobAction action, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        LobNavigationHelper.goToLineOfBusiness$default(this.lobNavigationHelper, action.getLob(), context, null, action instanceof NavigateToURLAction ? ((NavigateToURLAction) action).getUrl() : null, 4, null);
        OmnitureTracking.trackNewLaunchScreenLobNavigation(action.getLob());
    }
}
