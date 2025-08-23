package com.expedia.bookings.p082lx.deeplinkrouter;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.tracking.LXSearchTrackingSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXDeepLinkRouterImpl_Factory implements InterfaceC86007c<LXDeepLinkRouterImpl> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<LXNavigator> lxNavigatorProvider;
    private final InterfaceC83974a<LXSearchTrackingSource> lxSearchTrackingProvider;
    private final InterfaceC83974a<LXUtils> lxUtilsProvider;

    public LXDeepLinkRouterImpl_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<LXUtils> interfaceC83974a2, InterfaceC83974a<LXSearchTrackingSource> interfaceC83974a3, InterfaceC83974a<LXNavigator> interfaceC83974a4) {
        this.fetchResourcesProvider = interfaceC83974a;
        this.lxUtilsProvider = interfaceC83974a2;
        this.lxSearchTrackingProvider = interfaceC83974a3;
        this.lxNavigatorProvider = interfaceC83974a4;
    }

    public static LXDeepLinkRouterImpl_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<LXUtils> interfaceC83974a2, InterfaceC83974a<LXSearchTrackingSource> interfaceC83974a3, InterfaceC83974a<LXNavigator> interfaceC83974a4) {
        return new LXDeepLinkRouterImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LXDeepLinkRouterImpl newInstance(IFetchResources iFetchResources, LXUtils lXUtils, LXSearchTrackingSource lXSearchTrackingSource, LXNavigator lXNavigator) {
        return new LXDeepLinkRouterImpl(iFetchResources, lXUtils, lXSearchTrackingSource, lXNavigator);
    }

    @Override // xt3.InterfaceC83974a
    public LXDeepLinkRouterImpl get() {
        return newInstance(this.fetchResourcesProvider.get(), this.lxUtilsProvider.get(), this.lxSearchTrackingProvider.get(), this.lxNavigatorProvider.get());
    }
}
