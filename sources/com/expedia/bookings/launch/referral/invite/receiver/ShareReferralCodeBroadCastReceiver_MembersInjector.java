package com.expedia.bookings.launch.referral.invite.receiver;

import android.content.SharedPreferences;
import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class ShareReferralCodeBroadCastReceiver_MembersInjector implements InterfaceC53110b<ShareReferralCodeBroadCastReceiver> {
    private final InterfaceC83974a<FriendReferralOmnitureTracking> friendReferralOmnitureTrackingProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public ShareReferralCodeBroadCastReceiver_MembersInjector(InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        this.friendReferralOmnitureTrackingProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<ShareReferralCodeBroadCastReceiver> create(InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        return new ShareReferralCodeBroadCastReceiver_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectFriendReferralOmnitureTracking(ShareReferralCodeBroadCastReceiver shareReferralCodeBroadCastReceiver, FriendReferralOmnitureTracking friendReferralOmnitureTracking) {
        shareReferralCodeBroadCastReceiver.friendReferralOmnitureTracking = friendReferralOmnitureTracking;
    }

    public static void injectSharedPreferences(ShareReferralCodeBroadCastReceiver shareReferralCodeBroadCastReceiver, SharedPreferences sharedPreferences) {
        shareReferralCodeBroadCastReceiver.sharedPreferences = sharedPreferences;
    }

    public void injectMembers(ShareReferralCodeBroadCastReceiver shareReferralCodeBroadCastReceiver) {
        injectFriendReferralOmnitureTracking(shareReferralCodeBroadCastReceiver, this.friendReferralOmnitureTrackingProvider.get());
        injectSharedPreferences(shareReferralCodeBroadCastReceiver, this.sharedPreferencesProvider.get());
    }
}
