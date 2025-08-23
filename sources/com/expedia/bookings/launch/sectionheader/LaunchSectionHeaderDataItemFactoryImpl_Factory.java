package com.expedia.bookings.launch.sectionheader;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchSectionHeaderDataItemFactoryImpl_Factory implements InterfaceC86007c<LaunchSectionHeaderDataItemFactoryImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LaunchSectionHeaderDataItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static LaunchSectionHeaderDataItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new LaunchSectionHeaderDataItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static LaunchSectionHeaderDataItemFactoryImpl newInstance(StringSource stringSource) {
        return new LaunchSectionHeaderDataItemFactoryImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchSectionHeaderDataItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
