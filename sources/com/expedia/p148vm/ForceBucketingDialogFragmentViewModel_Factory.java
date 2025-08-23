package com.expedia.p148vm;

import com.expedia.util.ServerSideABTestBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ForceBucketingDialogFragmentViewModel_Factory implements InterfaceC86007c<ForceBucketingDialogFragmentViewModel> {
    private final InterfaceC83974a<ServerSideABTestBucketingUtil> serverSideABTestBucketingUtilProvider;

    public ForceBucketingDialogFragmentViewModel_Factory(InterfaceC83974a<ServerSideABTestBucketingUtil> interfaceC83974a) {
        this.serverSideABTestBucketingUtilProvider = interfaceC83974a;
    }

    public static ForceBucketingDialogFragmentViewModel_Factory create(InterfaceC83974a<ServerSideABTestBucketingUtil> interfaceC83974a) {
        return new ForceBucketingDialogFragmentViewModel_Factory(interfaceC83974a);
    }

    public static ForceBucketingDialogFragmentViewModel newInstance(ServerSideABTestBucketingUtil serverSideABTestBucketingUtil) {
        return new ForceBucketingDialogFragmentViewModel(serverSideABTestBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public ForceBucketingDialogFragmentViewModel get() {
        return newInstance(this.serverSideABTestBucketingUtilProvider.get());
    }
}
