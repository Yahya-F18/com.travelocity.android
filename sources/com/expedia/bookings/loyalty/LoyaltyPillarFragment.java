package com.expedia.bookings.loyalty;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.C1527v;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.cars.utils.CarsTestingTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyPillarFragment.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\b\u0010-\u001a\u00020+H\u0002J\b\u0010.\u001a\u00020+H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/LoyaltyPillarFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "loyaltyPillarUrlProvider", "Lcom/expedia/bookings/loyalty/LoyaltyPillarUrlProvider;", "getLoyaltyPillarUrlProvider", "()Lcom/expedia/bookings/loyalty/LoyaltyPillarUrlProvider;", "setLoyaltyPillarUrlProvider", "(Lcom/expedia/bookings/loyalty/LoyaltyPillarUrlProvider;)V", "viewModel", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;)V", "webViewCookieHandler", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "getWebViewCookieHandler", "()Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "setWebViewCookieHandler", "(Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;)V", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndpointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "setEndpointProvider", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", CarsTestingTags.WEB_VIEW, "Lcom/expedia/bookings/loyalty/LoyaltyWebView;", "getWebView", "()Lcom/expedia/bookings/loyalty/LoyaltyWebView;", "setWebView", "(Lcom/expedia/bookings/loyalty/LoyaltyWebView;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "handleOnBackPressed", "", "refreshWebViewIfNeeded", "reloadIfUnsuccessful", "onResume", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyPillarFragment extends Fragment {
    public static final int $stable = 8;
    public EndpointProviderInterface endpointProvider;
    public LoyaltyPillarUrlProvider loyaltyPillarUrlProvider;
    public WebViewViewModel viewModel;
    public LoyaltyWebView webView;
    public WebViewCookieHandler webViewCookieHandler;

    private final void handleOnBackPressed() {
        C1525t onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        C1527v.m4823b(onBackPressedDispatcher, getViewLifecycleOwner(), false, new Function1() { // from class: com.expedia.bookings.loyalty.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoyaltyPillarFragment.handleOnBackPressed$lambda$0(this.f48821d, (AbstractC1524s) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleOnBackPressed$lambda$0(LoyaltyPillarFragment loyaltyPillarFragment, AbstractC1524s addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (loyaltyPillarFragment.getWebView().hasPagesInStack()) {
            loyaltyPillarFragment.getWebView().goToPreviousPage();
        } else {
            addCallback.remove();
            loyaltyPillarFragment.requireActivity().onBackPressed();
        }
        return Unit.f159932a;
    }

    private final void refreshWebViewIfNeeded() {
        if (getLoyaltyPillarUrlProvider().shouldRefreshRewardsPage()) {
            getViewModel().postUrl(getLoyaltyPillarUrlProvider().rewardsUrl());
            getWebView().clearError();
        }
    }

    private final void reloadIfUnsuccessful() {
        if (getWebView().hasError()) {
            getWebView().reload();
            getWebView().clearError();
        }
    }

    @NotNull
    public final EndpointProviderInterface getEndpointProvider() {
        EndpointProviderInterface endpointProviderInterface = this.endpointProvider;
        if (endpointProviderInterface != null) {
            return endpointProviderInterface;
        }
        Intrinsics.m123828w("endpointProvider");
        return null;
    }

    @NotNull
    public final LoyaltyPillarUrlProvider getLoyaltyPillarUrlProvider() {
        LoyaltyPillarUrlProvider loyaltyPillarUrlProvider = this.loyaltyPillarUrlProvider;
        if (loyaltyPillarUrlProvider != null) {
            return loyaltyPillarUrlProvider;
        }
        Intrinsics.m123828w("loyaltyPillarUrlProvider");
        return null;
    }

    @NotNull
    public final WebViewViewModel getViewModel() {
        WebViewViewModel webViewViewModel = this.viewModel;
        if (webViewViewModel != null) {
            return webViewViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @NotNull
    public final LoyaltyWebView getWebView() {
        LoyaltyWebView loyaltyWebView = this.webView;
        if (loyaltyWebView != null) {
            return loyaltyWebView;
        }
        Intrinsics.m123828w(CarsTestingTags.WEB_VIEW);
        return null;
    }

    @NotNull
    public final WebViewCookieHandler getWebViewCookieHandler() {
        WebViewCookieHandler webViewCookieHandler = this.webViewCookieHandler;
        if (webViewCookieHandler != null) {
            return webViewCookieHandler;
        }
        Intrinsics.m123828w("webViewCookieHandler");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(C9869R.layout.loyalty_fragment, container, false);
        setWebView((LoyaltyWebView) viewInflate.findViewById(C9869R.id.loyalty_web_view));
        getWebView().setViewModel(getViewModel());
        WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
        getViewModel().postUrl(getLoyaltyPillarUrlProvider().rewardsUrl());
        getWebView().setEndpointProvider(getEndpointProvider());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        refreshWebViewIfNeeded();
        handleOnBackPressed();
        reloadIfUnsuccessful();
    }

    public final void setEndpointProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "<set-?>");
        this.endpointProvider = endpointProviderInterface;
    }

    public final void setLoyaltyPillarUrlProvider(@NotNull LoyaltyPillarUrlProvider loyaltyPillarUrlProvider) {
        Intrinsics.checkNotNullParameter(loyaltyPillarUrlProvider, "<set-?>");
        this.loyaltyPillarUrlProvider = loyaltyPillarUrlProvider;
    }

    public final void setViewModel(@NotNull WebViewViewModel webViewViewModel) {
        Intrinsics.checkNotNullParameter(webViewViewModel, "<set-?>");
        this.viewModel = webViewViewModel;
    }

    public final void setWebView(@NotNull LoyaltyWebView loyaltyWebView) {
        Intrinsics.checkNotNullParameter(loyaltyWebView, "<set-?>");
        this.webView = loyaltyWebView;
    }

    public final void setWebViewCookieHandler(@NotNull WebViewCookieHandler webViewCookieHandler) {
        Intrinsics.checkNotNullParameter(webViewCookieHandler, "<set-?>");
        this.webViewCookieHandler = webViewCookieHandler;
    }
}
