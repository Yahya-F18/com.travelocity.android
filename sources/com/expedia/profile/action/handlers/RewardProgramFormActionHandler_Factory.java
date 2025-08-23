package com.expedia.profile.action.handlers;

import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.repo.FFMSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RewardProgramFormActionHandler_Factory implements InterfaceC86007c<RewardProgramFormActionHandler> {
    private final InterfaceC83974a<GQLFragmentCollector> fragmentCollectorProvider;
    private final InterfaceC83974a<FFMSource> sourceProvider;

    public RewardProgramFormActionHandler_Factory(InterfaceC83974a<GQLFragmentCollector> interfaceC83974a, InterfaceC83974a<FFMSource> interfaceC83974a2) {
        this.fragmentCollectorProvider = interfaceC83974a;
        this.sourceProvider = interfaceC83974a2;
    }

    public static RewardProgramFormActionHandler_Factory create(InterfaceC83974a<GQLFragmentCollector> interfaceC83974a, InterfaceC83974a<FFMSource> interfaceC83974a2) {
        return new RewardProgramFormActionHandler_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RewardProgramFormActionHandler newInstance(GQLFragmentCollector gQLFragmentCollector, FFMSource fFMSource) {
        return new RewardProgramFormActionHandler(gQLFragmentCollector, fFMSource);
    }

    @Override // xt3.InterfaceC83974a
    public RewardProgramFormActionHandler get() {
        return newInstance(this.fragmentCollectorProvider.get(), this.sourceProvider.get());
    }
}
