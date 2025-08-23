package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.CookieParser;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AutoSignOutInterceptor_Factory implements InterfaceC86007c<AutoSignOutInterceptor> {
    private final InterfaceC83974a<CookieParser> cookieParserProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public AutoSignOutInterceptor_Factory(InterfaceC83974a<CookieParser> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5) {
        this.cookieParserProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.systemEventLoggerProvider = interfaceC83974a5;
    }

    public static AutoSignOutInterceptor_Factory create(InterfaceC83974a<CookieParser> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5) {
        return new AutoSignOutInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AutoSignOutInterceptor newInstance(CookieParser cookieParser, InterfaceC53109a<IBaseUserStateManager> interfaceC53109a, PointOfSaleSource pointOfSaleSource, InterfaceC53109a<TnLEvaluator> interfaceC53109a2, InterfaceC53109a<SystemEventLogger> interfaceC53109a3) {
        return new AutoSignOutInterceptor(cookieParser, interfaceC53109a, pointOfSaleSource, interfaceC53109a2, interfaceC53109a3);
    }

    @Override // xt3.InterfaceC83974a
    public AutoSignOutInterceptor get() {
        return newInstance(this.cookieParserProvider.get(), C86006b.m270108a(this.userStateManagerProvider), this.pointOfSaleSourceProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider), C86006b.m270108a(this.systemEventLoggerProvider));
    }
}
