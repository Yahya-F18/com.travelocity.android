package com.expedia.bookings.growth.utils;

import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.util.BranchShareUtil;
import com.expedia.util.BranchUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ShareLinkResolver_Factory implements InterfaceC86007c<ShareLinkResolver> {
    private final InterfaceC83974a<BranchShareUtil> branchShareUtilProvider;
    private final InterfaceC83974a<BranchUtil> branchUtilProvider;
    private final InterfaceC83974a<ShareLogHelper> shareLogHelperProvider;

    public ShareLinkResolver_Factory(InterfaceC83974a<BranchShareUtil> interfaceC83974a, InterfaceC83974a<BranchUtil> interfaceC83974a2, InterfaceC83974a<ShareLogHelper> interfaceC83974a3) {
        this.branchShareUtilProvider = interfaceC83974a;
        this.branchUtilProvider = interfaceC83974a2;
        this.shareLogHelperProvider = interfaceC83974a3;
    }

    public static ShareLinkResolver_Factory create(InterfaceC83974a<BranchShareUtil> interfaceC83974a, InterfaceC83974a<BranchUtil> interfaceC83974a2, InterfaceC83974a<ShareLogHelper> interfaceC83974a3) {
        return new ShareLinkResolver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ShareLinkResolver newInstance(BranchShareUtil branchShareUtil, BranchUtil branchUtil, ShareLogHelper shareLogHelper) {
        return new ShareLinkResolver(branchShareUtil, branchUtil, shareLogHelper);
    }

    @Override // xt3.InterfaceC83974a
    public ShareLinkResolver get() {
        return newInstance(this.branchShareUtilProvider.get(), this.branchUtilProvider.get(), this.shareLogHelperProvider.get());
    }
}
