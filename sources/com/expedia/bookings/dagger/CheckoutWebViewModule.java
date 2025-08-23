package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xk0.C83133g;

/* compiled from: CheckoutWebViewModule.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/CheckoutWebViewModule;", "", "<init>", "()V", "Lxk0/g;", "impl", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "providesCheckoutWebViewViewModel$project_travelocityRelease", "(Lxk0/g;)Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "providesCheckoutWebViewViewModel", "Lcom/expedia/vm/WebViewConfirmationUtils;", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "provideWebViewConfirmationUtils", "(Lcom/expedia/vm/WebViewConfirmationUtils;)Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CheckoutWebViewModule {
    public static final int $stable = 0;

    @NotNull
    public final WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(@NotNull WebViewConfirmationUtils impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final WebCheckoutViewViewModel providesCheckoutWebViewViewModel$project_travelocityRelease(@NotNull C83133g impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
