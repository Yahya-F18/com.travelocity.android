package com.expedia.p148vm;

import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class WebViewConfirmationUtils_Factory implements InterfaceC86007c<WebViewConfirmationUtils> {
    private final InterfaceC83974a<InAppReviewFactory> inAppReviewFactoryProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public WebViewConfirmationUtils_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<InAppReviewFactory> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.stringSourceProvider = interfaceC83974a;
        this.navUtilsProvider = interfaceC83974a2;
        this.inAppReviewFactoryProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static WebViewConfirmationUtils_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<InAppReviewFactory> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new WebViewConfirmationUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static WebViewConfirmationUtils newInstance(StringSource stringSource, NavUtilsWrapper navUtilsWrapper, InAppReviewFactory inAppReviewFactory, TnLEvaluator tnLEvaluator) {
        return new WebViewConfirmationUtils(stringSource, navUtilsWrapper, inAppReviewFactory, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public WebViewConfirmationUtils get() {
        return newInstance(this.stringSourceProvider.get(), this.navUtilsProvider.get(), this.inAppReviewFactoryProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
