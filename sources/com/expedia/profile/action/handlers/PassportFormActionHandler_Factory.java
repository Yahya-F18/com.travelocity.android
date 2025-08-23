package com.expedia.profile.action.handlers;

import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.repo.PassportSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportFormActionHandler_Factory implements InterfaceC86007c<PassportFormActionHandler> {
    private final InterfaceC83974a<GQLFragmentCollector> fragmentCollectorProvider;
    private final InterfaceC83974a<PassportSource> sourceProvider;

    public PassportFormActionHandler_Factory(InterfaceC83974a<GQLFragmentCollector> interfaceC83974a, InterfaceC83974a<PassportSource> interfaceC83974a2) {
        this.fragmentCollectorProvider = interfaceC83974a;
        this.sourceProvider = interfaceC83974a2;
    }

    public static PassportFormActionHandler_Factory create(InterfaceC83974a<GQLFragmentCollector> interfaceC83974a, InterfaceC83974a<PassportSource> interfaceC83974a2) {
        return new PassportFormActionHandler_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PassportFormActionHandler newInstance(GQLFragmentCollector gQLFragmentCollector, PassportSource passportSource) {
        return new PassportFormActionHandler(gQLFragmentCollector, passportSource);
    }

    @Override // xt3.InterfaceC83974a
    public PassportFormActionHandler get() {
        return newInstance(this.fragmentCollectorProvider.get(), this.sourceProvider.get());
    }
}
