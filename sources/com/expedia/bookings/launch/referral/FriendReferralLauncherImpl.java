package com.expedia.bookings.launch.referral;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.launch.referral.invite.InviteFriendActivity;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FriendReferralLauncher.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/FriendReferralLauncherImpl;", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "<init>", "(Lcom/expedia/bookings/utils/intent/EGIntentFactory;)V", "goToInviteActivity", "", "context", "Landroid/content/Context;", "pageLocation", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FriendReferralLauncherImpl implements FriendReferralLauncher {
    public static final int $stable = 8;

    @NotNull
    private final EGIntentFactory intentFactory;

    public FriendReferralLauncherImpl(@NotNull EGIntentFactory intentFactory) {
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        this.intentFactory = intentFactory;
    }

    @Override // com.expedia.bookings.launch.referral.FriendReferralLauncher
    public void goToInviteActivity(@NotNull Context context, String pageLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentCreate = this.intentFactory.create(context, InviteFriendActivity.class);
        intentCreate.putExtra("RAF_PAGE_LOCATION", pageLocation);
        context.startActivity(intentCreate);
    }
}
