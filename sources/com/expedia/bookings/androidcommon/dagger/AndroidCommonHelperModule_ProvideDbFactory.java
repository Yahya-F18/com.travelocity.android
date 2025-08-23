package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.androidcommon.data.C10185Db;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvideDbFactory implements InterfaceC86007c<C10185Db> {

    public static final class InstanceHolder {
        private static final AndroidCommonHelperModule_ProvideDbFactory INSTANCE = new AndroidCommonHelperModule_ProvideDbFactory();

        private InstanceHolder() {
        }
    }

    public static AndroidCommonHelperModule_ProvideDbFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C10185Db provideDb() {
        return (C10185Db) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.provideDb());
    }

    @Override // xt3.InterfaceC83974a
    public C10185Db get() {
        return provideDb();
    }
}
