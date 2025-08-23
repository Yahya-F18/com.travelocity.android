package com.expedia.bookings.utils.navigation;

import android.content.Context;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "", "handleDeepLink", "", "target", "", "context", "Landroid/content/Context;", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DeepLinkActionHandler {

    /* compiled from: DeepLinkActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void handleDeepLink$default(DeepLinkActionHandler deepLinkActionHandler, String str, Context context, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleDeepLink");
            }
            if ((i14 & 4) != 0) {
                z14 = true;
            }
            deepLinkActionHandler.handleDeepLink(str, context, z14);
        }
    }

    void handleDeepLink(String target, @NotNull Context context, boolean openLaunchScreenOnBack);
}
