package com.expedia.bookings.itin.tracking;

import com.expedia.analytics.legacy.carnival.PushProviderAttributeTracker;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.DateRangeUtils;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinCarnivalTracking_Factory implements InterfaceC86007c<ItinCarnivalTracking> {
    private final InterfaceC83974a<DateRangeUtils> dateRangeUtilsProvider;
    private final InterfaceC83974a<PushProviderAttributeTracker> pushProviderAttributeTrackerProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public ItinCarnivalTracking_Factory(InterfaceC83974a<PushProviderAttributeTracker> interfaceC83974a, InterfaceC83974a<DateRangeUtils> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.pushProviderAttributeTrackerProvider = interfaceC83974a;
        this.dateRangeUtilsProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
    }

    public static ItinCarnivalTracking_Factory create(InterfaceC83974a<PushProviderAttributeTracker> interfaceC83974a, InterfaceC83974a<DateRangeUtils> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new ItinCarnivalTracking_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ItinCarnivalTracking newInstance(PushProviderAttributeTracker pushProviderAttributeTracker, DateRangeUtils dateRangeUtils, StringSource stringSource) {
        return new ItinCarnivalTracking(pushProviderAttributeTracker, dateRangeUtils, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ItinCarnivalTracking get() {
        return newInstance(this.pushProviderAttributeTrackerProvider.get(), this.dateRangeUtilsProvider.get(), this.stringProvider.get());
    }
}
