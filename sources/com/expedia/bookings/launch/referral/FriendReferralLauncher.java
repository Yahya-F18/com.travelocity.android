package com.expedia.bookings.launch.referral;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FriendReferralLauncher.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "", "goToInviteActivity", "", "context", "Landroid/content/Context;", "pageLocation", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FriendReferralLauncher {

    /* compiled from: FriendReferralLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToInviteActivity$default(FriendReferralLauncher friendReferralLauncher, Context context, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToInviteActivity");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            friendReferralLauncher.goToInviteActivity(context, str);
        }
    }

    void goToInviteActivity(@NotNull Context context, String pageLocation);
}
