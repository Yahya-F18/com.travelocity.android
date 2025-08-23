package com.expedia.bookings.storefront.action;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorefrontDeeplinkActionHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandler;", "", "handleDeepLink", "", "action", "Lcom/expedia/bookings/androidcommon/action/DeepLinkAction;", "context", "Landroid/content/Context;", "skipSearchFormOnBack", "", "skipTripHomeOnBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface StorefrontDeeplinkActionHandler {

    /* compiled from: StorefrontDeeplinkActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void handleDeepLink$default(StorefrontDeeplinkActionHandler storefrontDeeplinkActionHandler, DeepLinkAction deepLinkAction, Context context, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleDeepLink");
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            if ((i14 & 8) != 0) {
                z15 = false;
            }
            storefrontDeeplinkActionHandler.handleDeepLink(deepLinkAction, context, z14, z15);
        }
    }

    void handleDeepLink(@NotNull DeepLinkAction action, @NotNull Context context, boolean skipSearchFormOnBack, boolean skipTripHomeOnBack);
}
