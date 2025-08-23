package com.expedia.packages.udp;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import com.expedia.packages.udp.data.CheckoutButtonPrimerData;
import com.expedia.packages.udp.extensions.PackagesUdpExtensions;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PackagesUDPBottomPriceSummaryWidgetViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B_\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0001\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001f\u001a\u00020\u00162\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001c0\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R(\u0010+\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00160\u00160\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0003038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u00107\u001a\b\u0012\u0004\u0012\u00020\u0003068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020;8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModelImpl;", "Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "Lvt3/b;", "Lcom/expedia/packages/udp/data/BottomPriceSummaryData;", "bottomPriceSummarySubject", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "checkoutRepository", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/data/PrepareCheckoutData;", "communicateCheckoutStateSubject", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "pkgUDPTracking", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packagesErrorDetails", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lvt3/b;Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;Lcom/expedia/packages/shared/PackagesNavigationSource;Lvt3/b;Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;Lcom/expedia/packages/statemanagers/PackagesErrorDetails;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "showErrorScreen", "()V", "openWebCheckout", "openPriceSummaryDialog", "", "Lkotlin/Pair;", "", "analyticsList", "trackClickAnalytics", "(Ljava/util/List;)V", "Lvt3/b;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "getPkgUDPTracking", "()Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "kotlin.jvm.PlatformType", "flightsRateDetailsResponseReceived", "getFlightsRateDetailsResponseReceived", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Law3/e0;", "_data", "Law3/e0;", "Law3/s0;", "data", "Law3/s0;", "getData", "()Law3/s0;", "", "shouldUseSharedUI$delegate", "Lkotlin/Lazy;", "getShouldUseSharedUI", "()Z", "shouldUseSharedUI", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesUDPBottomPriceSummaryWidgetViewModelImpl implements PackagesUDPBottomPriceSummaryWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<BottomPriceSummaryData> _data;

    @NotNull
    private final C78332b<BottomPriceSummaryData> bottomPriceSummarySubject;

    @NotNull
    private final PackagesPrepareCheckoutRepository checkoutRepository;

    @NotNull
    private final C78332b<EGResult<PrepareCheckoutData>> communicateCheckoutStateSubject;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC5625s0<BottomPriceSummaryData> data;

    @NotNull
    private final C78332b<Unit> flightsRateDetailsResponseReceived;

    @NotNull
    private final PackagesNavigationSource navigationSource;

    @NotNull
    private final PackagesErrorDetails packagesErrorDetails;

    @NotNull
    private final PackagesUDPTracking pkgUDPTracking;

    /* renamed from: shouldUseSharedUI$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldUseSharedUI;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public PackagesUDPBottomPriceSummaryWidgetViewModelImpl(@NotNull C78332b<BottomPriceSummaryData> bottomPriceSummarySubject, @NotNull PackagesPrepareCheckoutRepository checkoutRepository, @NotNull PackagesNavigationSource navigationSource, @NotNull C78332b<EGResult<PrepareCheckoutData>> communicateCheckoutStateSubject, @NotNull PackagesUDPTracking pkgUDPTracking, @NotNull PackagesErrorDetails packagesErrorDetails, @NotNull StringSource stringSource, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(bottomPriceSummarySubject, "bottomPriceSummarySubject");
        Intrinsics.checkNotNullParameter(checkoutRepository, "checkoutRepository");
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(communicateCheckoutStateSubject, "communicateCheckoutStateSubject");
        Intrinsics.checkNotNullParameter(pkgUDPTracking, "pkgUDPTracking");
        Intrinsics.checkNotNullParameter(packagesErrorDetails, "packagesErrorDetails");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.bottomPriceSummarySubject = bottomPriceSummarySubject;
        this.checkoutRepository = checkoutRepository;
        this.navigationSource = navigationSource;
        this.communicateCheckoutStateSubject = communicateCheckoutStateSubject;
        this.pkgUDPTracking = pkgUDPTracking;
        this.packagesErrorDetails = packagesErrorDetails;
        this.stringSource = stringSource;
        this.tnLEvaluator = tnLEvaluator;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.flightsRateDetailsResponseReceived = c78332bM246056c;
        this.compositeDisposable = new C83961b();
        InterfaceC5597e0<BottomPriceSummaryData> interfaceC5597e0M25784a = C5629u0.m25784a(BottomPriceSummaryData.BottomPriceSummaryLoading.INSTANCE);
        this._data = interfaceC5597e0M25784a;
        this.data = interfaceC5597e0M25784a;
        this.shouldUseSharedUI = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPBottomPriceSummaryWidgetViewModelImpl.shouldUseSharedUI_delegate$lambda$0(this.f53991d));
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = bottomPriceSummarySubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(BottomPriceSummaryData bottomPriceSummaryData) {
                PackagesUDPBottomPriceSummaryWidgetViewModelImpl.this._data.setValue(bottomPriceSummaryData);
                PackagesUDPBottomPriceSummaryWidgetViewModelImpl.this.getFlightsRateDetailsResponseReceived().onNext(Unit.f159932a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUseSharedUI_delegate$lambda$0(PackagesUDPBottomPriceSummaryWidgetViewModelImpl packagesUDPBottomPriceSummaryWidgetViewModelImpl) {
        return packagesUDPBottomPriceSummaryWidgetViewModelImpl.tnLEvaluator.isVariantOne(TnLMVTValue.PACKAGES_UDP_APP_SHELL_SHARED_UI_PRICE_SUMMARY, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorScreen() {
        PackagesErrorDetails.DefaultImpls.setErrorData$default(this.packagesErrorDetails, PkgScreen.UDP, this.stringSource.fetch(C10001R.string.secure_checkout), null, null, 12, null);
        this.navigationSource.navigateToErrorScreenForPrepareCKoFailure();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel
    @NotNull
    public InterfaceC5625s0<BottomPriceSummaryData> getData() {
        return this.data;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C78332b<Unit> getFlightsRateDetailsResponseReceived() {
        return this.flightsRateDetailsResponseReceived;
    }

    @Override // com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel
    public boolean getShouldUseSharedUI() {
        return ((Boolean) this.shouldUseSharedUI.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel
    public void openPriceSummaryDialog() {
        PricePresentationDialogData priceSummaryDialogData;
        BottomPriceSummaryData value = getData().getValue();
        BottomPriceSummaryData.BottomPriceSummary bottomPriceSummary = value instanceof BottomPriceSummaryData.BottomPriceSummary ? (BottomPriceSummaryData.BottomPriceSummary) value : null;
        if (bottomPriceSummary == null || (priceSummaryDialogData = bottomPriceSummary.getPriceSummaryDialogData()) == null) {
            return;
        }
        this.navigationSource.navigateToPriceSummary(priceSummaryDialogData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel
    public void openWebCheckout() {
        final BottomPriceSummaryData value = getData().getValue();
        if (value instanceof CheckoutButtonPrimerData) {
            this.communicateCheckoutStateSubject.onNext(new EGResult.Loading(null));
            CheckoutButtonPrimerData checkoutButtonPrimerData = (CheckoutButtonPrimerData) value;
            InterfaceC83962c interfaceC83962cSubscribe = this.checkoutRepository.prepareCheckout(checkoutButtonPrimerData.getCheckoutDetails().getProducts(), checkoutButtonPrimerData.getCheckoutDetails().getTotalPrice(), checkoutButtonPrimerData.getCheckoutDetails().getCheckoutOptions()).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModelImpl.openWebCheckout.1
                @Override // zs3.InterfaceC88517g
                public final void accept(PrepareCheckoutData it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PackagesUDPBottomPriceSummaryWidgetViewModelImpl.this.communicateCheckoutStateSubject.onNext(new EGResult.Success(it));
                    if (it.getFailureReason() != null) {
                        PackagesUDPBottomPriceSummaryWidgetViewModelImpl.this.getPkgUDPTracking().trackClickEvent(PackagesUdpExtensions.INSTANCE.toAnalytics(((CheckoutButtonPrimerData) value).getCheckoutDetails().getErrorAnalytics()));
                        return;
                    }
                    if (it.getCheckoutUrl() == null) {
                        PackagesUDPBottomPriceSummaryWidgetViewModelImpl.this.showErrorScreen();
                        return;
                    }
                    PackagesNavigationSource packagesNavigationSource = PackagesUDPBottomPriceSummaryWidgetViewModelImpl.this.navigationSource;
                    String checkoutUrl = it.getCheckoutUrl();
                    if (checkoutUrl == null) {
                        checkoutUrl = "";
                    }
                    packagesNavigationSource.navigateToWebCKO(checkoutUrl);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel
    public void trackClickAnalytics(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        getPkgUDPTracking().trackClickEvent(analyticsList);
    }

    @Override // com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel
    @NotNull
    public PackagesUDPTracking getPkgUDPTracking() {
        return this.pkgUDPTracking;
    }
}
