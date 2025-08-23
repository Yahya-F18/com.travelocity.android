package com.expedia.flights.results.trackPricesWidget;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.search.params.FlightSearchResponse;
import com.expedia.flights.search.params.FlightsSearch;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.legacy.p124vm.FlightsListAdapterViewHolderManager;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: TrackPricesManager.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00130\u00130\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010&\u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00130\u00130%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R%\u0010*\u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u000f0\u000f0\u001a8\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001fR$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;", "Lcom/expedia/legacy/vm/FlightsListAdapterViewHolderManager;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "sharedViewModel", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "priceAlertTracking", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "<init>", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)V", "", "setupSubscriptionForCurrentPrice", "()V", "Lcom/expedia/flights/search/params/FlightsSearch;", "flightsSearch", "", "getMinimumListedPrice", "(Lcom/expedia/flights/search/params/FlightsSearch;)Ljava/lang/Integer;", "setupSubscriptions", "", "optIn", "subscribeToTrackPrices", "(Z)V", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lvt3/b;", "kotlin.jvm.PlatformType", "trackPricesSubscriptionSubject", "Lvt3/b;", "getTrackPricesSubscriptionSubject", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/a;", "trackPriceSwitchState", "Lvt3/a;", "getTrackPriceSwitchState", "()Lvt3/a;", "createToast", "getCreateToast", "", "", "", "currentPriceMap", "Ljava/util/Map;", "lastKnownSwitchState", "Ljava/lang/Boolean;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TrackPricesManager implements FlightsListAdapterViewHolderManager {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Integer> createToast;
    private Map<String, ? extends Object> currentPriceMap;

    @NotNull
    private final ExtensionProvider extensionProvider;
    private Boolean lastKnownSwitchState;

    @NotNull
    private final FlightsPriceAlertTracking priceAlertTracking;

    @NotNull
    private final FlightsSharedViewModel sharedViewModel;

    @NotNull
    private final C78331a<Boolean> trackPriceSwitchState;

    @NotNull
    private final C78332b<Boolean> trackPricesSubscriptionSubject;

    public TrackPricesManager(@NotNull FlightsSharedViewModel sharedViewModel, @NotNull FlightsPriceAlertTracking priceAlertTracking, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(priceAlertTracking, "priceAlertTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        this.sharedViewModel = sharedViewModel;
        this.priceAlertTracking = priceAlertTracking;
        this.extensionProvider = extensionProvider;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.trackPricesSubscriptionSubject = c78332bM246056c;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.trackPriceSwitchState = c78331aM246046c;
        C78332b<Integer> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.createToast = c78332bM246056c2;
        c83961b.mo25118a(sharedViewModel.getSearchHandler().getTrackPriceStatusSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.trackPricesWidget.TrackPricesManager.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Boolean, Boolean> pair) {
                TrackPricesManager.this.lastKnownSwitchState = pair.m122971f();
                TrackPricesManager.this.getTrackPriceSwitchState().onNext(pair.m122971f());
                TrackPricesManager.this.priceAlertTracking.trackPriceAlertWidgetImpression(pair.m122971f().booleanValue());
            }
        }));
        setupSubscriptionForCurrentPrice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer getMinimumListedPrice(FlightsSearch flightsSearch) throws IOException {
        String price;
        String strNullIfBlank;
        AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cheapestListingInfo = flightsSearch.getCheapestListingInfo();
        if (cheapestListingInfo == null || (price = cheapestListingInfo.getPrice()) == null) {
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        int length = price.length();
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt = price.charAt(i14);
            if (Character.isDigit(cCharAt)) {
                sb4.append(cCharAt);
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string == null || (strNullIfBlank = StringExtKt.nullIfBlank(string)) == null) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(strNullIfBlank));
    }

    private final void setupSubscriptionForCurrentPrice() {
        InterfaceC83962c interfaceC83962cSubscribe = this.sharedViewModel.getFlightSearchResultSubscription().map(new InterfaceC88525o() { // from class: com.expedia.flights.results.trackPricesWidget.TrackPricesManager.setupSubscriptionForCurrentPrice.1
            @Override // zs3.InterfaceC88525o
            public final Result<FlightSearchResponse> apply(Pair<Integer, ? extends Result<FlightSearchResponse>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.m122971f();
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.flights.results.trackPricesWidget.TrackPricesManager.setupSubscriptionForCurrentPrice.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Result<FlightSearchResponse> searchData) throws IOException {
                Intrinsics.checkNotNullParameter(searchData, "searchData");
                if (searchData instanceof Result.Success) {
                    Map<String, Object> extension = TrackPricesManager.this.extensionProvider.getExtension(Component.Results.INSTANCE);
                    if (extension != null) {
                        Map map = (Map) extension.get("adobeMappedData");
                        objValueOf = String.valueOf(map != null ? map.get("currencyCode") : null);
                    }
                    FlightsSearch data = ((FlightSearchResponse) ((Result.Success) searchData).getData()).getData();
                    if (data != null) {
                        TrackPricesManager trackPricesManager = TrackPricesManager.this;
                        Map mapM123581c = C41076s.m123581c();
                        Integer minimumListedPrice = trackPricesManager.getMinimumListedPrice(data);
                        if (minimumListedPrice != null) {
                            mapM123581c.put("priceUnit", Integer.valueOf(minimumListedPrice.intValue()));
                        }
                        if (objValueOf == null) {
                            objValueOf = "";
                        }
                        mapM123581c.put("currencyCode", objValueOf);
                        trackPricesManager.currentPriceMap = C41076s.m123580b(mapM123581c);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<Integer> getCreateToast() {
        return this.createToast;
    }

    @NotNull
    public final C78331a<Boolean> getTrackPriceSwitchState() {
        return this.trackPriceSwitchState;
    }

    @NotNull
    public final C78332b<Boolean> getTrackPricesSubscriptionSubject() {
        return this.trackPricesSubscriptionSubject;
    }

    public final void setupSubscriptions() {
        this.compositeDisposable.m264282e();
        this.compositeDisposable.mo25118a(this.trackPricesSubscriptionSubject.filter(new InterfaceC88527q() { // from class: com.expedia.flights.results.trackPricesWidget.TrackPricesManager.setupSubscriptions.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean bool) {
                return TrackPricesManager.this.lastKnownSwitchState != null;
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.trackPricesWidget.TrackPricesManager.setupSubscriptions.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    Boolean bool2 = TrackPricesManager.this.lastKnownSwitchState;
                    Boolean bool3 = Boolean.TRUE;
                    if (Intrinsics.m123810e(bool2, bool3)) {
                        TrackPricesManager.this.getCreateToast().onNext(Integer.valueOf(C14424R.string.track_price_subscription_success));
                        TrackPricesManager.this.getTrackPriceSwitchState().onNext(bool3);
                        TrackPricesManager.this.priceAlertTracking.trackPriceWidgetStateChange(true);
                    } else {
                        TrackPricesManager.this.getCreateToast().onNext(Integer.valueOf(C14424R.string.track_price_subscription_fail));
                        TrackPricesManager.this.getTrackPriceSwitchState().onNext(Boolean.FALSE);
                        TrackPricesManager.this.priceAlertTracking.trackPriceWidgetStateChange(false);
                    }
                }
            }
        }));
    }

    public final void subscribeToTrackPrices(boolean optIn) {
        Boolean bool = this.lastKnownSwitchState;
        if (bool == null || Intrinsics.m123810e(bool, Boolean.valueOf(optIn))) {
            return;
        }
        this.lastKnownSwitchState = Boolean.valueOf(optIn);
    }
}
