package com.expedia.analytics.legacy.analyticsDebug;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.IToaster;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsDebuggerImpl_Factory implements InterfaceC86007c<AnalyticsDebuggerImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<PersistenceProvider> preferenceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<IToaster> toasterProvider;

    public AnalyticsDebuggerImpl_Factory(InterfaceC83974a<IToaster> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4) {
        this.toasterProvider = interfaceC83974a;
        this.preferenceProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.dateTimeSourceProvider = interfaceC83974a4;
    }

    public static AnalyticsDebuggerImpl_Factory create(InterfaceC83974a<IToaster> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4) {
        return new AnalyticsDebuggerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AnalyticsDebuggerImpl newInstance(IToaster iToaster, PersistenceProvider persistenceProvider, StringSource stringSource, DateTimeSource dateTimeSource) {
        return new AnalyticsDebuggerImpl(iToaster, persistenceProvider, stringSource, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsDebuggerImpl get() {
        return newInstance(this.toasterProvider.get(), this.preferenceProvider.get(), this.stringSourceProvider.get(), this.dateTimeSourceProvider.get());
    }
}
