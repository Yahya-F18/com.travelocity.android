package com.expedia.bookings.launch.referral.invite.receiver;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import com.expedia.bookings.utils.C12889Ui;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareReferralCodeBroadCastReceiver.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0017H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/invite/receiver/ShareReferralCodeBroadCastReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "friendReferralOmnitureTracking", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "getFriendReferralOmnitureTracking", "()Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "setFriendReferralOmnitureTracking", "(Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "getShareTargetPackageWithParcelable", "", "saveShareTargetPackage", "shareTargetPackage", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ShareReferralCodeBroadCastReceiver extends BaseReceiver {
    public static final int $stable = 8;
    public FriendReferralOmnitureTracking friendReferralOmnitureTracking;
    public SharedPreferences sharedPreferences;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getShareTargetPackageWithParcelable(android.content.Intent r4) {
        /*
            r3 = this;
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            java.lang.String r1 = "android.intent.extra.CHOSEN_COMPONENT"
            r2 = 0
            if (r3 < r0) goto L1a
            android.os.Bundle r3 = r4.getExtras()
            if (r3 == 0) goto L18
            java.lang.Class<android.content.ComponentName> r4 = android.content.ComponentName.class
            java.lang.Object r3 = com.p063eg.shareduicomponents.identity.common.C9320z0.m36586a(r3, r1, r4)
            android.content.ComponentName r3 = (android.content.ComponentName) r3
            goto L2a
        L18:
            r3 = r2
            goto L2a
        L1a:
            android.os.Bundle r3 = r4.getExtras()
            if (r3 == 0) goto L27
            android.os.Parcelable r3 = r3.getParcelable(r1)
            android.content.ComponentName r3 = (android.content.ComponentName) r3
            goto L28
        L27:
            r3 = r2
        L28:
            if (r3 == 0) goto L18
        L2a:
            if (r3 == 0) goto L30
            java.lang.String r2 = r3.getClassName()
        L30:
            if (r2 != 0) goto L35
            java.lang.String r3 = ""
            return r3
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.referral.invite.receiver.ShareReferralCodeBroadCastReceiver.getShareTargetPackageWithParcelable(android.content.Intent):java.lang.String");
    }

    private final void saveShareTargetPackage(String shareTargetPackage) {
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putString(Constants.RAF_INVITE_OPTION, shareTargetPackage);
        editorEdit.apply();
    }

    @NotNull
    public final FriendReferralOmnitureTracking getFriendReferralOmnitureTracking() {
        FriendReferralOmnitureTracking friendReferralOmnitureTracking = this.friendReferralOmnitureTracking;
        if (friendReferralOmnitureTracking != null) {
            return friendReferralOmnitureTracking;
        }
        Intrinsics.m123828w("friendReferralOmnitureTracking");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.m123828w("sharedPreferences");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onReceive(context, intent);
        C12889Ui.getApplication(context).appComponent().inject(this);
        Bundle extras = intent.getExtras();
        String strM1 = StringsKt.m130338m1(StringsKt.m130322e1(String.valueOf(extras != null ? extras.get("android.intent.extra.CHOSEN_COMPONENT") : null), "{", null, 2, null), AgentHeaderCreator.AGENT_DIVIDER, null, 2, null);
        String shareTargetPackageWithParcelable = Intrinsics.m123810e(strM1, "null") ? null : strM1;
        if (shareTargetPackageWithParcelable == null) {
            shareTargetPackageWithParcelable = getShareTargetPackageWithParcelable(intent);
        }
        saveShareTargetPackage(shareTargetPackageWithParcelable);
        getFriendReferralOmnitureTracking().trackShareReferralCode(shareTargetPackageWithParcelable);
    }

    public final void setFriendReferralOmnitureTracking(@NotNull FriendReferralOmnitureTracking friendReferralOmnitureTracking) {
        Intrinsics.checkNotNullParameter(friendReferralOmnitureTracking, "<set-?>");
        this.friendReferralOmnitureTracking = friendReferralOmnitureTracking;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }
}
