package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SettingUtilsWrapper_Factory implements InterfaceC86007c<SettingUtilsWrapper> {
    private final InterfaceC83974a<Context> contextProvider;

    public SettingUtilsWrapper_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SettingUtilsWrapper_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SettingUtilsWrapper_Factory(interfaceC83974a);
    }

    public static SettingUtilsWrapper newInstance(Context context) {
        return new SettingUtilsWrapper(context);
    }

    @Override // xt3.InterfaceC83974a
    public SettingUtilsWrapper get() {
        return newInstance(this.contextProvider.get());
    }
}
