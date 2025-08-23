package com.expedia.bookings.utils.navigation;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferFriendLauncher.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "", "goToReferFriendActivity", "", "context", "Landroid/content/Context;", "packageName", "", "pageLocation", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ReferFriendLauncher {

    /* compiled from: ReferFriendLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToReferFriendActivity$default(ReferFriendLauncher referFriendLauncher, Context context, String str, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToReferFriendActivity");
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            referFriendLauncher.goToReferFriendActivity(context, str, str2);
        }
    }

    void goToReferFriendActivity(@NotNull Context context, @NotNull String packageName, String pageLocation);
}
