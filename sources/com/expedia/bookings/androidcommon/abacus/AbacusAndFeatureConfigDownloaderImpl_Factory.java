package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.services.IAbacusServices;
import vt3.AbstractC78335e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AbacusAndFeatureConfigDownloaderImpl_Factory implements InterfaceC86007c<AbacusAndFeatureConfigDownloaderImpl> {
    private final InterfaceC83974a<AbacusCacher> abacusCacherProvider;
    private final InterfaceC83974a<AbstractC78335e<Integer>> abacusConfigDownloadedSubjectProvider;
    private final InterfaceC83974a<IAbacusServices> abacusServicesProvider;
    private final InterfaceC83974a<ConfigDownloadStatusLogger> downloadStatusLoggerProvider;
    private final InterfaceC83974a<FeatureConfigCacher> featureConfigCacherProvider;

    public AbacusAndFeatureConfigDownloaderImpl_Factory(InterfaceC83974a<IAbacusServices> interfaceC83974a, InterfaceC83974a<ConfigDownloadStatusLogger> interfaceC83974a2, InterfaceC83974a<FeatureConfigCacher> interfaceC83974a3, InterfaceC83974a<AbacusCacher> interfaceC83974a4, InterfaceC83974a<AbstractC78335e<Integer>> interfaceC83974a5) {
        this.abacusServicesProvider = interfaceC83974a;
        this.downloadStatusLoggerProvider = interfaceC83974a2;
        this.featureConfigCacherProvider = interfaceC83974a3;
        this.abacusCacherProvider = interfaceC83974a4;
        this.abacusConfigDownloadedSubjectProvider = interfaceC83974a5;
    }

    public static AbacusAndFeatureConfigDownloaderImpl_Factory create(InterfaceC83974a<IAbacusServices> interfaceC83974a, InterfaceC83974a<ConfigDownloadStatusLogger> interfaceC83974a2, InterfaceC83974a<FeatureConfigCacher> interfaceC83974a3, InterfaceC83974a<AbacusCacher> interfaceC83974a4, InterfaceC83974a<AbstractC78335e<Integer>> interfaceC83974a5) {
        return new AbacusAndFeatureConfigDownloaderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AbacusAndFeatureConfigDownloaderImpl newInstance(IAbacusServices iAbacusServices, ConfigDownloadStatusLogger configDownloadStatusLogger, FeatureConfigCacher featureConfigCacher, AbacusCacher abacusCacher, AbstractC78335e<Integer> abstractC78335e) {
        return new AbacusAndFeatureConfigDownloaderImpl(iAbacusServices, configDownloadStatusLogger, featureConfigCacher, abacusCacher, abstractC78335e);
    }

    @Override // xt3.InterfaceC83974a
    public AbacusAndFeatureConfigDownloaderImpl get() {
        return newInstance(this.abacusServicesProvider.get(), this.downloadStatusLoggerProvider.get(), this.featureConfigCacherProvider.get(), this.abacusCacherProvider.get(), this.abacusConfigDownloadedSubjectProvider.get());
    }
}
