package com.expedia.profile.fragment;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CommunicationPrefViewModel_Factory implements InterfaceC86007c<CommunicationPrefViewModel> {

    public static final class InstanceHolder {
        private static final CommunicationPrefViewModel_Factory INSTANCE = new CommunicationPrefViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static CommunicationPrefViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CommunicationPrefViewModel newInstance() {
        return new CommunicationPrefViewModel();
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationPrefViewModel get() {
        return newInstance();
    }
}
