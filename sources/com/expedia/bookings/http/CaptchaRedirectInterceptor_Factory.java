package com.expedia.bookings.http;

import android.content.Context;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CaptchaRedirectInterceptor_Factory implements InterfaceC86007c<CaptchaRedirectInterceptor> {
    private final InterfaceC83974a<CaptchaWebViewActivityLauncher> captchaWebViewActivityLauncherProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CaptchaRedirectInterceptor_Factory(InterfaceC83974a<CaptchaWebViewActivityLauncher> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.captchaWebViewActivityLauncherProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.nonFatalLoggerProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static CaptchaRedirectInterceptor_Factory create(InterfaceC83974a<CaptchaWebViewActivityLauncher> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new CaptchaRedirectInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CaptchaRedirectInterceptor newInstance(CaptchaWebViewActivityLauncher captchaWebViewActivityLauncher, Context context, NonFatalLogger nonFatalLogger, InterfaceC53109a<TnLEvaluator> interfaceC53109a) {
        return new CaptchaRedirectInterceptor(captchaWebViewActivityLauncher, context, nonFatalLogger, interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public CaptchaRedirectInterceptor get() {
        return newInstance(this.captchaWebViewActivityLauncherProvider.get(), this.contextProvider.get(), this.nonFatalLoggerProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider));
    }
}
