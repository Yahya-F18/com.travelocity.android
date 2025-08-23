package com.expedia.p125lx.checkout;

import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.utils.Strings;
import com.expedia.p125lx.dependency.LXDependencySource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: LXWebCheckoutViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "lxDependencySource", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxCreateTripViewModel", "Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/lx/checkout/LXCreateTripViewModel;)V", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "getLxCreateTripViewModel", "()Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "doCreateTrip", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class LXWebCheckoutViewViewModel extends WebCheckoutViewViewModel {
    public static final int $stable = 8;

    @NotNull
    private final LXCreateTripViewModel lxCreateTripViewModel;

    @NotNull
    private final LXDependencySource lxDependencySource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXWebCheckoutViewViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull LXCreateTripViewModel lxCreateTripViewModel) {
        super(lxDependencySource.getNoOpAccountRefresher(), lxDependencySource.getUserStateManager(), lxDependencySource.getStringSource(), lxDependencySource.getEndpointProvider(), lxDependencySource.getAppTestingStateSource(), lxDependencySource.getWebViewHeaderProvider(), lxDependencySource.getSystemEventLogger(), lxDependencySource.getWebViewConfirmationUtils(), lxDependencySource.getUserLoginStateChangeListener(), lxDependencySource.getRemoteLogger(), LineOfBusiness.f48938LX, lxDependencySource.getWebCheckoutCookieManager(), false, 4096, null);
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(lxCreateTripViewModel, "lxCreateTripViewModel");
        this.lxDependencySource = lxDependencySource;
        this.lxCreateTripViewModel = lxCreateTripViewModel;
        InterfaceC83962c interfaceC83962cSubscribe = lxCreateTripViewModel.getCreateTripIdStream().filter(new InterfaceC88527q() { // from class: com.expedia.lx.checkout.LXWebCheckoutViewViewModel.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(String str) {
                return Strings.isNotEmpty(str);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.checkout.LXWebCheckoutViewViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) throws JSONException {
                String e3EndpointUrlWithPath = LXWebCheckoutViewViewModel.this.getLxDependencySource().getEndpointProvider().getE3EndpointUrlWithPath("MultiItemCheckout?tripid=" + str);
                LXWebCheckoutViewViewModel lXWebCheckoutViewViewModel = LXWebCheckoutViewViewModel.this;
                lXWebCheckoutViewViewModel.log(Log.Level.INFO, new CheckoutLoggingEvent.CheckoutInitiated(false, true, "", lXWebCheckoutViewViewModel.getLOBString(), str, e3EndpointUrlWithPath, null, 0, 0, 0, 0, false, 4032, null));
                LXWebCheckoutViewViewModel.this.postUrl(e3EndpointUrlWithPath);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = getWebViewPageLoaded().filter(new InterfaceC88527q() { // from class: com.expedia.lx.checkout.LXWebCheckoutViewViewModel.3
            @Override // zs3.InterfaceC88527q
            public final boolean test(String str) {
                Intrinsics.m123812g(str);
                return StringsKt.m130301U(str, "MultiItemCheckout?", false, 2, null);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.checkout.LXWebCheckoutViewViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                LXWebCheckoutViewViewModel.this.getLxDependencySource().getLxInfositeTracking().trackLXCheckoutWebViewLoaded();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel
    public void doCreateTrip() {
        C78332b<Unit> showLoadingObservable = getShowLoadingObservable();
        Unit unit = Unit.f159932a;
        showLoadingObservable.onNext(unit);
        this.lxCreateTripViewModel.getPerformCreateTrip().onNext(unit);
        this.lxCreateTripViewModel.getPerformCreateTripV1().onNext(unit);
    }

    @NotNull
    public final LXCreateTripViewModel getLxCreateTripViewModel() {
        return this.lxCreateTripViewModel;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }
}
