package com.expedia.bookings.dagger;

import com.expedia.bookings.data.AppDatabase;
import com.expedia.bookings.template.TemplateDao;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_ProvideTemplateDaoFactory implements InterfaceC86007c<TemplateDao> {
    private final InterfaceC83974a<AppDatabase> dbProvider;

    public DbModule_ProvideTemplateDaoFactory(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        this.dbProvider = interfaceC83974a;
    }

    public static DbModule_ProvideTemplateDaoFactory create(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        return new DbModule_ProvideTemplateDaoFactory(interfaceC83974a);
    }

    public static TemplateDao provideTemplateDao(AppDatabase appDatabase) {
        return (TemplateDao) C86010f.m270122e(DbModule.INSTANCE.provideTemplateDao(appDatabase));
    }

    @Override // xt3.InterfaceC83974a
    public TemplateDao get() {
        return provideTemplateDao(this.dbProvider.get());
    }
}
