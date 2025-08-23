package com.expedia.analytics.legacy.omniture;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PageNameProviderImpl_Factory implements InterfaceC86007c<PageNameProviderImpl> {

    public static final class InstanceHolder {
        private static final PageNameProviderImpl_Factory INSTANCE = new PageNameProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PageNameProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PageNameProviderImpl newInstance() {
        return new PageNameProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PageNameProviderImpl get() {
        return newInstance();
    }
}
