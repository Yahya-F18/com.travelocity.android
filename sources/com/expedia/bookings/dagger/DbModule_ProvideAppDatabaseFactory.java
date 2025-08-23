package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.data.AppDatabase;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_ProvideAppDatabaseFactory implements InterfaceC86007c<AppDatabase> {
    private final InterfaceC83974a<Context> contextProvider;

    public DbModule_ProvideAppDatabaseFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static DbModule_ProvideAppDatabaseFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new DbModule_ProvideAppDatabaseFactory(interfaceC83974a);
    }

    public static AppDatabase provideAppDatabase(Context context) {
        return (AppDatabase) C86010f.m270122e(DbModule.INSTANCE.provideAppDatabase(context));
    }

    @Override // xt3.InterfaceC83974a
    public AppDatabase get() {
        return provideAppDatabase(this.contextProvider.get());
    }
}
