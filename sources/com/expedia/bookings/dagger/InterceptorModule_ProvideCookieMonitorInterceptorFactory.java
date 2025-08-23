package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.utils.SessionCookieController;
import com.expedia.bookings.utils.AppEvent;
import com.expedia.bookings.utils.CookieParser;
import com.expedia.bookings.utils.DateTimeSource;
import okhttp3.Interceptor;
import vt3.AbstractC78335e;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideCookieMonitorInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<CookieParser> cookieParserProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<AbstractC78335e<AppEvent>> loggerSubjectProvider;
    private final InterfaceC83974a<SessionCookieController> sessionCookieControllerProvider;

    public InterceptorModule_ProvideCookieMonitorInterceptorFactory(InterfaceC83974a<AbstractC78335e<AppEvent>> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<CookieParser> interfaceC83974a3, InterfaceC83974a<SessionCookieController> interfaceC83974a4) {
        this.loggerSubjectProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
        this.cookieParserProvider = interfaceC83974a3;
        this.sessionCookieControllerProvider = interfaceC83974a4;
    }

    public static InterceptorModule_ProvideCookieMonitorInterceptorFactory create(InterfaceC83974a<AbstractC78335e<AppEvent>> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<CookieParser> interfaceC83974a3, InterfaceC83974a<SessionCookieController> interfaceC83974a4) {
        return new InterceptorModule_ProvideCookieMonitorInterceptorFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static Interceptor provideCookieMonitorInterceptor(AbstractC78335e<AppEvent> abstractC78335e, DateTimeSource dateTimeSource, CookieParser cookieParser, SessionCookieController sessionCookieController) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideCookieMonitorInterceptor(abstractC78335e, dateTimeSource, cookieParser, sessionCookieController));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideCookieMonitorInterceptor(this.loggerSubjectProvider.get(), this.dateTimeSourceProvider.get(), this.cookieParserProvider.get(), this.sessionCookieControllerProvider.get());
    }
}
