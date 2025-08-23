package com.expedia.bookings.template;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TemplateOfflineDataSourceImpl_Factory implements InterfaceC86007c<TemplateOfflineDataSourceImpl> {
    private final InterfaceC83974a<TemplateDao> daoProvider;

    public TemplateOfflineDataSourceImpl_Factory(InterfaceC83974a<TemplateDao> interfaceC83974a) {
        this.daoProvider = interfaceC83974a;
    }

    public static TemplateOfflineDataSourceImpl_Factory create(InterfaceC83974a<TemplateDao> interfaceC83974a) {
        return new TemplateOfflineDataSourceImpl_Factory(interfaceC83974a);
    }

    public static TemplateOfflineDataSourceImpl newInstance(TemplateDao templateDao) {
        return new TemplateOfflineDataSourceImpl(templateDao);
    }

    @Override // xt3.InterfaceC83974a
    public TemplateOfflineDataSourceImpl get() {
        return newInstance(this.daoProvider.get());
    }
}
