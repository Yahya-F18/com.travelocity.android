package com.expedia.bookings.tnl;

import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.util.ForceBucketPreferencesHelper;
import com.expedia.bookings.shaketoreport.FeatureEnabledController;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ForceBucketingDeeplinkHandler_Factory implements InterfaceC86007c<ForceBucketingDeeplinkHandler> {
    private final InterfaceC83974a<AbacusAndFeatureConfigDownloader> abacusAndFeatureConfigDownloaderProvider;
    private final InterfaceC83974a<C10185Db> dbProvider;
    private final InterfaceC83974a<ExperimentOverridesCacher> experimentOverridesCacherProvider;
    private final InterfaceC83974a<FeatureEnabledController> featureEnabledControllerProvider;
    private final InterfaceC83974a<ForceBucketPreferencesHelper> forceBucketPreferencesHelperProvider;
    private final InterfaceC83974a<TnLSdkAdapter> tnLSdkAdapterProvider;

    public ForceBucketingDeeplinkHandler_Factory(InterfaceC83974a<ExperimentOverridesCacher> interfaceC83974a, InterfaceC83974a<TnLSdkAdapter> interfaceC83974a2, InterfaceC83974a<ForceBucketPreferencesHelper> interfaceC83974a3, InterfaceC83974a<AbacusAndFeatureConfigDownloader> interfaceC83974a4, InterfaceC83974a<C10185Db> interfaceC83974a5, InterfaceC83974a<FeatureEnabledController> interfaceC83974a6) {
        this.experimentOverridesCacherProvider = interfaceC83974a;
        this.tnLSdkAdapterProvider = interfaceC83974a2;
        this.forceBucketPreferencesHelperProvider = interfaceC83974a3;
        this.abacusAndFeatureConfigDownloaderProvider = interfaceC83974a4;
        this.dbProvider = interfaceC83974a5;
        this.featureEnabledControllerProvider = interfaceC83974a6;
    }

    public static ForceBucketingDeeplinkHandler_Factory create(InterfaceC83974a<ExperimentOverridesCacher> interfaceC83974a, InterfaceC83974a<TnLSdkAdapter> interfaceC83974a2, InterfaceC83974a<ForceBucketPreferencesHelper> interfaceC83974a3, InterfaceC83974a<AbacusAndFeatureConfigDownloader> interfaceC83974a4, InterfaceC83974a<C10185Db> interfaceC83974a5, InterfaceC83974a<FeatureEnabledController> interfaceC83974a6) {
        return new ForceBucketingDeeplinkHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ForceBucketingDeeplinkHandler newInstance(ExperimentOverridesCacher experimentOverridesCacher, TnLSdkAdapter tnLSdkAdapter, ForceBucketPreferencesHelper forceBucketPreferencesHelper, AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloader, C10185Db c10185Db, FeatureEnabledController featureEnabledController) {
        return new ForceBucketingDeeplinkHandler(experimentOverridesCacher, tnLSdkAdapter, forceBucketPreferencesHelper, abacusAndFeatureConfigDownloader, c10185Db, featureEnabledController);
    }

    @Override // xt3.InterfaceC83974a
    public ForceBucketingDeeplinkHandler get() {
        return newInstance(this.experimentOverridesCacherProvider.get(), this.tnLSdkAdapterProvider.get(), this.forceBucketPreferencesHelperProvider.get(), this.abacusAndFeatureConfigDownloaderProvider.get(), this.dbProvider.get(), this.featureEnabledControllerProvider.get());
    }
}
