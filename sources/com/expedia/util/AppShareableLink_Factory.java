package com.expedia.util;

import android.content.Context;
import com.expedia.bookings.hotel.HotelInfositeSharePreviewHelper;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.util.LinkProperties;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AppShareableLink_Factory implements InterfaceC86007c<AppShareableLink> {
    private final InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider;
    private final InterfaceC83974a<BranchUtil> branchUtilProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<HotelInfositeSharePreviewHelper> hotelInfositeSharePreviewHelperProvider;
    private final InterfaceC83974a<LinkProperties> linkPropertiesProvider;

    public AppShareableLink_Factory(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<HotelInfositeSharePreviewHelper> interfaceC83974a5, InterfaceC83974a<BranchUtil> interfaceC83974a6) {
        this.linkPropertiesProvider = interfaceC83974a;
        this.branchUniversalObjectProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
        this.deviceUserAgentIdProvider = interfaceC83974a4;
        this.hotelInfositeSharePreviewHelperProvider = interfaceC83974a5;
        this.branchUtilProvider = interfaceC83974a6;
    }

    public static AppShareableLink_Factory create(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<HotelInfositeSharePreviewHelper> interfaceC83974a5, InterfaceC83974a<BranchUtil> interfaceC83974a6) {
        return new AppShareableLink_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static AppShareableLink newInstance(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, Context context, DeviceUserAgentIdProvider deviceUserAgentIdProvider, HotelInfositeSharePreviewHelper hotelInfositeSharePreviewHelper, BranchUtil branchUtil) {
        return new AppShareableLink(interfaceC83974a, interfaceC83974a2, context, deviceUserAgentIdProvider, hotelInfositeSharePreviewHelper, branchUtil);
    }

    @Override // xt3.InterfaceC83974a
    public AppShareableLink get() {
        return newInstance(this.linkPropertiesProvider, this.branchUniversalObjectProvider, this.contextProvider.get(), this.deviceUserAgentIdProvider.get(), this.hotelInfositeSharePreviewHelperProvider.get(), this.branchUtilProvider.get());
    }
}
