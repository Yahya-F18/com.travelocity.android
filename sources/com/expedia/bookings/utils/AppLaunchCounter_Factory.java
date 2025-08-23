package com.expedia.bookings.utils;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AppLaunchCounter_Factory implements InterfaceC86007c<AppLaunchCounter> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public AppLaunchCounter_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.sharedPreferencesProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
    }

    public static AppLaunchCounter_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new AppLaunchCounter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AppLaunchCounter newInstance(SharedPreferences sharedPreferences, DateTimeSource dateTimeSource, StringSource stringSource) {
        return new AppLaunchCounter(sharedPreferences, dateTimeSource, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public AppLaunchCounter get() {
        return newInstance(this.sharedPreferencesProvider.get(), this.dateTimeSourceProvider.get(), this.stringProvider.get());
    }
}
