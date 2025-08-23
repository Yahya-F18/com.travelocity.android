package com.expedia.bookings.deeplink;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ActivityDeepLinkParser_Factory implements InterfaceC86007c<ActivityDeepLinkParser> {
    private final InterfaceC83974a<PointOfSaleDateFormatSource> dateFormatterProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ActivityDeepLinkParser_Factory(InterfaceC83974a<PointOfSaleDateFormatSource> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.dateFormatterProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static ActivityDeepLinkParser_Factory create(InterfaceC83974a<PointOfSaleDateFormatSource> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new ActivityDeepLinkParser_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ActivityDeepLinkParser newInstance(PointOfSaleDateFormatSource pointOfSaleDateFormatSource, StringSource stringSource) {
        return new ActivityDeepLinkParser(pointOfSaleDateFormatSource, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ActivityDeepLinkParser get() {
        return newInstance(this.dateFormatterProvider.get(), this.stringSourceProvider.get());
    }
}
