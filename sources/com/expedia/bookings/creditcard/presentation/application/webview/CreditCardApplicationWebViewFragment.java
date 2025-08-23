package com.expedia.bookings.creditcard.presentation.application.webview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C4030r0;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.creditcard.presentation.application.jsbridge.CreditCardNativeAppBridge;
import com.expedia.bookings.creditcard.presentation.application.jsbridge.CreditCardPrintJsBridge;
import com.expedia.bookings.creditcard.presentation.application.jsbridge.NativeJsBridgeConstants;
import com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.fragment.WebViewFragmentViewModel;
import com.expedia.bookings.utils.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p692w4.AbstractC78835a;

/* compiled from: CreditCardApplicationWebViewFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\u0016\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0016J(\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0014J\u0016\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00100 H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewFragment;", "Lcom/expedia/bookings/fragment/WebViewFragment;", "<init>", "()V", "okccViewModel", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewViewModel;", "getOkccViewModel", "()Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewViewModel;", "okccViewModel$delegate", "Lkotlin/Lazy;", "digitalWalletViewModel", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletViewModel;", "getDigitalWalletViewModel", "()Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletViewModel;", "digitalWalletViewModel$delegate", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initWallsFargoPrinterJavaScriptInterface", "initNativeAppJavaScriptInterface", "addHeaders", "", "", "handlePdfDownload", "url", "userAgent", "contentDisposition", "mimetype", "downloadStateReceivedCallback", "Lkotlin/Function1;", "Landroid/content/Intent;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CreditCardApplicationWebViewFragment extends WebViewFragment {

    /* renamed from: digitalWalletViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy digitalWalletViewModel;

    /* renamed from: okccViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy okccViewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CreditCardApplicationWebViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewFragment;", "url", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CreditCardApplicationWebViewFragment newInstance(String url) {
            CreditCardApplicationWebViewFragment creditCardApplicationWebViewFragment = new CreditCardApplicationWebViewFragment();
            creditCardApplicationWebViewFragment.setArguments(C33545c.m99648b(TuplesKt.m122991a(Constants.ARG_URL, url)));
            return creditCardApplicationWebViewFragment;
        }

        private Companion() {
        }
    }

    public CreditCardApplicationWebViewFragment() {
        final Function0 function0 = null;
        this.okccViewModel = C4030r0.m18440b(this, Reflection.m123839c(CreditCardApplicationWebViewViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.digitalWalletViewModel = C4030r0.m18440b(this, Reflection.m123839c(CreditCardDigitalWalletViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewFragment$special$$inlined$activityViewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
    }

    private final Function1<Intent, Unit> downloadStateReceivedCallback() {
        return new Function1() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardApplicationWebViewFragment.downloadStateReceivedCallback$lambda$5(this.f48222d, (Intent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadStateReceivedCallback$lambda$5(CreditCardApplicationWebViewFragment creditCardApplicationWebViewFragment, Intent intent) {
        if (intent != null) {
            creditCardApplicationWebViewFragment.mWebView.getContext().startActivity(intent);
        }
        return Unit.f159932a;
    }

    private final CreditCardDigitalWalletViewModel getDigitalWalletViewModel() {
        return (CreditCardDigitalWalletViewModel) this.digitalWalletViewModel.getValue();
    }

    private final CreditCardApplicationWebViewViewModel getOkccViewModel() {
        return (CreditCardApplicationWebViewViewModel) this.okccViewModel.getValue();
    }

    private final void initNativeAppJavaScriptInterface() {
        this.mWebView.addJavascriptInterface(new CreditCardNativeAppBridge(new Function4() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.i
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CreditCardApplicationWebViewFragment.initNativeAppJavaScriptInterface$lambda$1(this.f48220d, (String) obj, (String) obj2, (String) obj3, (String) obj4);
            }
        }, new Function1() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardApplicationWebViewFragment.initNativeAppJavaScriptInterface$lambda$2(this.f48221d, (String) obj);
            }
        }), NativeJsBridgeConstants.BRIDGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initNativeAppJavaScriptInterface$lambda$1(CreditCardApplicationWebViewFragment creditCardApplicationWebViewFragment, String firstName, String lastName, String last4CardNumber, String cardNickName) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(last4CardNumber, "last4CardNumber");
        Intrinsics.checkNotNullParameter(cardNickName, "cardNickName");
        creditCardApplicationWebViewFragment.getDigitalWalletViewModel().fetchCreditCardData(firstName, lastName, last4CardNumber, cardNickName);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initNativeAppJavaScriptInterface$lambda$2(CreditCardApplicationWebViewFragment creditCardApplicationWebViewFragment, String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        creditCardApplicationWebViewFragment.getOkccViewModel().updatePublishSignal(topic);
        return Unit.f159932a;
    }

    private final void initWallsFargoPrinterJavaScriptInterface() {
        this.mWebView.addJavascriptInterface(new CreditCardPrintJsBridge(new Function1() { // from class: com.expedia.bookings.creditcard.presentation.application.webview.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardApplicationWebViewFragment.initWallsFargoPrinterJavaScriptInterface$lambda$0(this.f48223d, (String) obj);
            }
        }), NativeJsBridgeConstants.WELLSFARGO_BRIDGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initWallsFargoPrinterJavaScriptInterface$lambda$0(CreditCardApplicationWebViewFragment creditCardApplicationWebViewFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        creditCardApplicationWebViewFragment.getOkccViewModel().onPrintButtonClick(it);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment
    @NotNull
    public Map<String, String> addHeaders() {
        Map<String, String> mapAddHeaders = super.addHeaders();
        Intrinsics.checkNotNullExpressionValue(mapAddHeaders, "addHeaders(...)");
        return C41077t.m123597q(mapAddHeaders, getOkccViewModel().getWebViewHeaders());
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment
    public void handlePdfDownload(@NotNull String url, @NotNull String userAgent, @NotNull String contentDisposition, @NotNull String mimetype) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(contentDisposition, "contentDisposition");
        Intrinsics.checkNotNullParameter(mimetype, "mimetype");
        WebViewFragmentViewModel webViewFragmentViewModel = this.viewModel;
        webViewFragmentViewModel.showPermissionDialog = showPermissionDialog();
        webViewFragmentViewModel.downloadStateReceived = downloadStateReceivedCallback();
        webViewFragmentViewModel.performPdfDownload(url, userAgent, contentDisposition, mimetype);
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initWallsFargoPrinterJavaScriptInterface();
        initNativeAppJavaScriptInterface();
    }
}
