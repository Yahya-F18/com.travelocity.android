package com.expedia.bookings.launch.referral.invite;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class InviteFriendViewModel_MembersInjector implements InterfaceC53110b<InviteFriendViewModel> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;

    public InviteFriendViewModel_MembersInjector(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a) {
        this.deviceUserAgentIdProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<InviteFriendViewModel> create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a) {
        return new InviteFriendViewModel_MembersInjector(interfaceC83974a);
    }

    public static void injectDeviceUserAgentIdProvider(InviteFriendViewModel inviteFriendViewModel, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        inviteFriendViewModel.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
    }

    public void injectMembers(InviteFriendViewModel inviteFriendViewModel) {
        injectDeviceUserAgentIdProvider(inviteFriendViewModel, this.deviceUserAgentIdProvider.get());
    }
}
