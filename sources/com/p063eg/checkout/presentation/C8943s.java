package com.p063eg.checkout.presentation;

import android.net.ConnectivityManager;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.p063eg.checkout.C8905a;
import mr3.InterfaceC53110b;
import qk0.C62525f;
import qk0.C62527h;
import tk0.C72889v;
import vj0.InterfaceC77835d;
import yk0.C85666f;

/* compiled from: CheckoutActivity_MembersInjector.java */
/* renamed from: com.eg.checkout.presentation.s */
/* loaded from: classes17.dex */
public final class C8943s implements InterfaceC53110b<CheckoutActivity> {
    /* renamed from: a */
    public static void m35655a(CheckoutActivity checkoutActivity, C62525f c62525f) {
        checkoutActivity.checkoutContextProvider = c62525f;
    }

    /* renamed from: b */
    public static void m35656b(CheckoutActivity checkoutActivity, C8905a c8905a) {
        checkoutActivity.checkoutNavigator = c8905a;
    }

    /* renamed from: c */
    public static void m35657c(CheckoutActivity checkoutActivity, C72889v c72889v) {
        checkoutActivity.checkoutTnlEvaluator = c72889v;
    }

    /* renamed from: d */
    public static void m35658d(CheckoutActivity checkoutActivity, ConnectivityManager connectivityManager) {
        checkoutActivity.connectivityManager = connectivityManager;
    }

    /* renamed from: e */
    public static void m35659e(CheckoutActivity checkoutActivity, ConnectivityManager.NetworkCallback networkCallback) {
        checkoutActivity.networkCallback = networkCallback;
    }

    /* renamed from: f */
    public static void m35660f(CheckoutActivity checkoutActivity, C62527h c62527h) {
        checkoutActivity.networkStatusProvider = c62527h;
    }

    /* renamed from: g */
    public static void m35661g(CheckoutActivity checkoutActivity, ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation) {
        checkoutActivity.screenshotSharingProviderConfirmation = screenshotSharingProviderConfirmation;
    }

    /* renamed from: h */
    public static void m35662h(CheckoutActivity checkoutActivity, InterfaceC77835d interfaceC77835d) {
        checkoutActivity.signalProvider = interfaceC77835d;
    }

    /* renamed from: i */
    public static void m35663i(CheckoutActivity checkoutActivity, C85666f c85666f) {
        checkoutActivity.telemetryProvider = c85666f;
    }
}
