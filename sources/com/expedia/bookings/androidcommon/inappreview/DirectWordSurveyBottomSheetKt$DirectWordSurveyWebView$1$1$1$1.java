package com.expedia.bookings.androidcommon.inappreview;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DirectWordSurveyBottomSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DirectWordSurveyBottomSheetKt$DirectWordSurveyWebView$1$1$1$1 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ String $url;

    public DirectWordSurveyBottomSheetKt$DirectWordSurveyWebView$1$1$1$1(String str) {
        this.$url = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView invoke$lambda$3$lambda$2(String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.setWebViewClient(new WebViewClient());
        WebSettings settings = webView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setAllowContentAccess(false);
        webView.loadUrl(str);
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(str);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC2082c, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2005882775, i14, -1, "com.expedia.bookings.androidcommon.inappreview.DirectWordSurveyWebView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DirectWordSurveyBottomSheet.kt:47)");
        }
        interfaceC3048a.mo12271u(366462149);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$url);
        final String str = this.$url;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.inappreview.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DirectWordSurveyBottomSheetKt$DirectWordSurveyWebView$1$1$1$1.invoke$lambda$3$lambda$2(str, (Context) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(366476844);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$url);
        final String str2 = this.$url;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.inappreview.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DirectWordSurveyBottomSheetKt$DirectWordSurveyWebView$1$1$1$1.invoke$lambda$5$lambda$4(str2, (WebView) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C3593e.m15452a(function1, null, (Function1) objMo12199O2, interfaceC3048a, 0, 2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
